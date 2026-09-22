package com.yatracoders.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.PartnerService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class PartnerServiceDao {
    private static final String COLLECTION = "partnerServices";
    private final Firestore db;

    public PartnerServiceDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    public List<PartnerService> getByPartnerUid(String partnerUid) {
        List<PartnerService> result = new ArrayList<>();
        if (partnerUid == null || partnerUid.trim().isEmpty()) return result;
        try {
            ApiFuture<QuerySnapshot> future = collection()
                    .whereEqualTo("partnerUid", partnerUid.trim())
                    .get();
            for (DocumentSnapshot doc : future.get(20, TimeUnit.SECONDS).getDocuments()) {
                PartnerService service = fromDocument(doc);
                if (service != null) result.add(service);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        result.sort((a, b) -> Long.compare(b.getUpdatedAt(), a.getUpdatedAt()));
        return result;
    }

    /**
     * Returns every Partner service that is currently published.
     * Used by Organizer Explore so organizers can discover services
     * created by all Partners.
     */
    public List<PartnerService> getAllPublished() {
        List<PartnerService> result = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = collection()
                    .whereEqualTo("status", "Published")
                    .get();

            for (DocumentSnapshot doc :
                    future.get(20, TimeUnit.SECONDS).getDocuments()) {

                PartnerService service = fromDocument(doc);

                if (service != null) {
                    result.add(service);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        result.sort((a, b) ->
                Long.compare(b.getUpdatedAt(), a.getUpdatedAt()));

        return result;
    }

    public PartnerService getById(String serviceId) {
        if (serviceId == null || serviceId.trim().isEmpty()) return null;
        try {
            DocumentSnapshot doc = collection().document(serviceId.trim()).get().get(20, TimeUnit.SECONDS);
            return doc.exists() ? fromDocument(doc) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String create(PartnerService service) {
        if (service == null || service.getPartnerUid() == null || service.getPartnerUid().trim().isEmpty()) return null;
        try {
            String id = UUID.randomUUID().toString();
            long now = System.currentTimeMillis();
            service.setServiceId(id);
            service.setCreatedAt(now);
            service.setUpdatedAt(now);
            collection().document(id).set(toMap(service)).get(20, TimeUnit.SECONDS);
            return id;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean update(PartnerService service) {
        if (service == null || service.getServiceId() == null || service.getServiceId().trim().isEmpty()) return false;
        try {
            service.setUpdatedAt(System.currentTimeMillis());
            collection().document(service.getServiceId().trim()).set(toMap(service)).get(20, TimeUnit.SECONDS);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String serviceId) {
        if (serviceId == null || serviceId.trim().isEmpty()) return false;
        try {
            collection().document(serviceId.trim()).delete().get(20, TimeUnit.SECONDS);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private CollectionReference collection() {
        return db.collection(COLLECTION);
    }

    private Map<String, Object> toMap(PartnerService s) {
        Map<String, Object> map = new HashMap<>();
        map.put("serviceId", s.getServiceId());
        map.put("partnerUid", s.getPartnerUid());
        map.put("partnerName", s.getPartnerName());
        map.put("name", s.getName());
        map.put("category", s.getCategory());
        map.put("location", s.getLocation());
        map.put("availability", s.getAvailability());
        map.put("duration", s.getDuration());
        map.put("price", s.getPrice());
        map.put("pricingUnit", s.getPricingUnit());
        map.put("capacity", s.getCapacity());
        map.put("currentBookings", s.getCurrentBookings());
        map.put("status", s.getStatus());
        map.put("serviceArea", s.getServiceArea());
        map.put("provider", s.getProvider());
        map.put("serviceType", s.getServiceType());
        map.put("description", s.getDescription());
        map.put("inclusions", s.getInclusions());
        map.put("imageUrls", s.getImageUrls() == null ? new ArrayList<>() : s.getImageUrls());
        map.put("createdAt", s.getCreatedAt());
        map.put("updatedAt", s.getUpdatedAt());
        return map;
    }

    private PartnerService fromDocument(DocumentSnapshot d) {
        try {
            PartnerService s = new PartnerService();
            s.setServiceId(d.getString("serviceId") != null ? d.getString("serviceId") : d.getId());
            s.setPartnerUid(d.getString("partnerUid"));
            s.setPartnerName(d.getString("partnerName"));
            s.setName(d.getString("name"));
            s.setCategory(d.getString("category"));
            s.setLocation(d.getString("location"));
            s.setAvailability(d.getString("availability"));
            s.setDuration(d.getString("duration"));
            s.setPrice(intValue(d.get("price")));
            s.setPricingUnit(d.getString("pricingUnit"));
            s.setCapacity(intValue(d.get("capacity")));
            s.setCurrentBookings(intValue(d.get("currentBookings")));
            s.setStatus(d.getString("status"));
            s.setServiceArea(d.getString("serviceArea"));
            s.setProvider(d.getString("provider"));
            s.setServiceType(d.getString("serviceType"));
            s.setDescription(d.getString("description"));
            s.setInclusions(d.getString("inclusions"));
            Object images = d.get("imageUrls");
            if (images instanceof List<?>) {
                List<String> urls = new ArrayList<>();
                for (Object value : (List<?>) images) if (value != null) urls.add(String.valueOf(value));
                s.setImageUrls(urls);
            }
            s.setCreatedAt(longValue(d.get("createdAt")));
            s.setUpdatedAt(longValue(d.get("updatedAt")));
            return s;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private int intValue(Object value) {
        if (value instanceof Number) return ((Number) value).intValue();
        try { return value == null ? 0 : Integer.parseInt(String.valueOf(value)); }
        catch (Exception e) { return 0; }
    }

    private long longValue(Object value) {
        if (value instanceof Number) return ((Number) value).longValue();
        try { return value == null ? 0L : Long.parseLong(String.valueOf(value)); }
        catch (Exception e) { return 0L; }
    }
}
