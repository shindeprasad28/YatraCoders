package com.yatracoders.controller;

import com.yatracoders.dao.PartnerServiceDao;
import com.yatracoders.dao.SubscriptionDao;
import com.yatracoders.dao.BrandProductDao;
import com.yatracoders.model.BrandProduct;
import com.yatracoders.model.PartnerService;
import com.yatracoders.model.Subscription;
import com.yatracoders.model.SubscriptionHistory;

import java.util.List;
import java.util.UUID;

public class SubscriptionController {

    private static final long PREMIUM_PRICE = 499L;
    private static final long PREMIUM_DAYS = 30L;

    private final SubscriptionDao dao = new SubscriptionDao();
    private final PartnerServiceDao partnerServiceDao = new PartnerServiceDao();
    private final BrandProductDao brandProductDao = new BrandProductDao();

    public Subscription getOrCreate(String uid, String name, String email, String role) {
        if (uid == null || uid.trim().isEmpty()) return null;

        Subscription s = dao.get(uid.trim());
        if (s == null) {
            long now = System.currentTimeMillis();
            s = new Subscription();
            s.setUid(uid.trim());
            s.setUserName(name);
            s.setEmail(email);
            s.setRole(role);
            s.setPlanName("FREE");
            s.setPlanPrice(0);
            s.setStatus("ACTIVE");
            s.setPaymentStatus("NOT_REQUIRED");
            s.setStartDate(now);
            s.setExpiryDate(0);
            s.setTripLimit(isOrganizer(role) ? 1 : 0);
            s.setServiceLimit(isPartner(role) ? 1 : 0);
            s.setTripsUsed(0);
            s.setServicesUsed(0);
            s.setCreatedAt(now);
            s.setUpdatedAt(now);
            dao.save(s);
        } else if (isPartner(role)) {
            // Keep older Partner records compatible with the new Free/Premium rules.
            if (!"PREMIUM".equalsIgnoreCase(s.getPlanName())) {
                s.setPlanName("FREE");
                s.setPlanPrice(0);
                s.setServiceLimit(1);
                if (s.getPaymentStatus() == null || s.getPaymentStatus().isBlank()) {
                    s.setPaymentStatus("NOT_REQUIRED");
                }
                if (s.getStatus() == null || s.getStatus().isBlank()) {
                    s.setStatus("ACTIVE");
                }
                s.setUpdatedAt(System.currentTimeMillis());
                dao.save(s);
            } else {
                s.setServiceLimit(3);
            }
        }

        if (isPartner(role)) {
            syncPartnerServiceUsage(uid.trim());
            s = dao.get(uid.trim());
        }
        return s;
    }

    public boolean canCreateTrip(Subscription s) {
        if (s == null || isExpired(s)) return false;
        return "PREMIUM".equalsIgnoreCase(s.getPlanName())
                ? s.getTripsUsed() < 3
                : s.getTripsUsed() < 1;
    }

    public boolean isExpired(Subscription s) {
        return s != null
                && s.getExpiryDate() > 0
                && s.getExpiryDate() < System.currentTimeMillis();
    }

    public void incrementTripsUsed(String uid) {
        Subscription s = dao.get(uid);
        if (s != null) {
            s.setTripsUsed(s.getTripsUsed() + 1);
            s.setUpdatedAt(System.currentTimeMillis());
            dao.save(s);
        }
    }

    /**
     * Partner service limit is based on the actual services in Firestore.
     * Free = 1 service, Premium = 3 services.
     */
    public boolean canCreateBrandProduct(Subscription s, long currentProductCount) {
        if (s == null || isExpired(s)) return false;
        long limit = "PREMIUM".equalsIgnoreCase(s.getPlanName()) ? 3 : 1;
        return currentProductCount < limit;
    }

    public int getBrandProductLimit(Subscription s) {
        return s != null && "PREMIUM".equalsIgnoreCase(s.getPlanName()) ? 3 : 1;
    }

    public boolean canCreateService(Subscription s) {
        if (s == null || isExpired(s)) return false;
        long actualCount = countPartnerServices(s.getUid());
        return canCreateService(s, actualCount);
    }

    public boolean canCreateService(Subscription s, long currentServiceCount) {
        if (s == null || isExpired(s)) return false;
        long limit = "PREMIUM".equalsIgnoreCase(s.getPlanName()) ? 3 : 1;
        return currentServiceCount < limit;
    }

    public long getServiceLimit(Subscription s) {
        if (s == null) return 0;
        return "PREMIUM".equalsIgnoreCase(s.getPlanName()) ? 3 : 1;
    }

    public long countPartnerServices(String uid) {
        if (uid == null || uid.isBlank()) return 0;
        List<PartnerService> services = partnerServiceDao.getByPartnerUid(uid.trim());
        return services == null ? 0 : services.size();
    }

    /** Keeps subscriptions.servicesUsed synchronized with the real Partner services collection. */
    public void syncPartnerServiceUsage(String uid) {
        if (uid == null || uid.isBlank()) return;
        Subscription s = dao.get(uid.trim());
        if (s == null || !isPartner(s.getRole())) return;
        long count = countPartnerServices(uid);
        s.setServicesUsed(count);
        s.setServiceLimit("PREMIUM".equalsIgnoreCase(s.getPlanName()) ? 3 : 1);
        s.setUpdatedAt(System.currentTimeMillis());
        dao.save(s);
    }

    public long countBrandProducts(String uid) {
        if (uid == null || uid.isBlank()) return 0;
        List<BrandProduct> products = brandProductDao.getBrandProducts(uid.trim());
        return products == null ? 0 : products.size();
    }

    public void syncBrandProductUsage(String uid) {
        if (uid == null || uid.isBlank()) return;
        Subscription s = dao.get(uid.trim());
        if (s == null || !"BRAND".equalsIgnoreCase(s.getRole())) return;
        long count = countBrandProducts(uid);
        s.setServicesUsed(count);
        s.setServiceLimit("PREMIUM".equalsIgnoreCase(s.getPlanName()) ? 3 : 1);
        s.setUpdatedAt(System.currentTimeMillis());
        dao.save(s);
    }

    public boolean upgrade(String uid) {
        Subscription s = dao.get(uid);
        if (s == null) return false;

        long now = System.currentTimeMillis();
        long expiry = now + PREMIUM_DAYS * 24L * 60L * 60L * 1000L;

        s.setPlanName("PREMIUM");
        s.setPlanPrice(PREMIUM_PRICE);
        s.setStatus("ACTIVE");
        s.setPaymentStatus("PAID");
        s.setStartDate(now);
        s.setExpiryDate(expiry);
        s.setServiceLimit(3);
        if (isOrganizer(s.getRole())) s.setTripLimit(3);
        s.setUpdatedAt(now);

        if (!dao.save(s)) return false;

        SubscriptionHistory h = new SubscriptionHistory();
        h.setId(UUID.randomUUID().toString());
        h.setUid(uid);
        h.setRole(s.getRole());
        h.setPlanName("PREMIUM");
        h.setAmount(PREMIUM_PRICE);
        h.setPaymentStatus("PAID");
        h.setStartDate(now);
        h.setExpiryDate(expiry);
        h.setCreatedAt(now);

        return dao.saveHistory(h);
    }

    public List<Subscription> getAll() {
        return dao.all();
    }

    private boolean isPartner(String role) {
        return role != null && role.equalsIgnoreCase("Partner");
    }

    private boolean isOrganizer(String role) {
        return role != null && role.equalsIgnoreCase("Organizer");
    }
}
