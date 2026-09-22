package com.yatracoders.dao;

import com.yatracoders.model.Subscription;
import java.util.*;

/** Analytics calculated from the real subscriptions collection. */
public class SubscriptionAnalyticsDao {
    private final SubscriptionDao subscriptionDao = new SubscriptionDao();
    private static final List<String> ROLES = Arrays.asList("Brand", "Partner", "Organizer", "Traveler");

    public Map<String, Long> totalPlanCounts() {
        Map<String, Long> result = new LinkedHashMap<>();
        result.put("Free", 0L);
        result.put("Premium", 0L);
        for (Subscription s : subscriptionDao.all()) {
            String plan = normalizePlan(s.getPlanName());
            result.put(plan, result.get(plan) + 1);
        }
        return result;
    }

    public Map<String, Long> premiumUsersByRole() {
        Map<String, Long> result = emptyRoleMap();
        Set<String> counted = new HashSet<>();
        for (Subscription s : subscriptionDao.all()) {
            if (!"Premium".equals(normalizePlan(s.getPlanName()))) continue;
            String role = normalizeRole(s.getRole());
            String uid = s.getUid();
            String key = (uid == null || uid.trim().isEmpty()) ? role + "|" + s.getEmail() : uid;
            if (ROLES.contains(role) && counted.add(key)) result.put(role, result.get(role) + 1);
        }
        return result;
    }

    public Map<String, Long> premiumRevenueByRole() {
        Map<String, Long> result = emptyRoleMap();
        for (Subscription s : subscriptionDao.all()) {
            if (!"Premium".equals(normalizePlan(s.getPlanName()))) continue;
            if (!isPaid(s.getPaymentStatus())) continue;
            String role = normalizeRole(s.getRole());
            if (ROLES.contains(role)) result.put(role, result.get(role) + Math.max(0L, s.getPlanPrice()));
        }
        return result;
    }

    private Map<String, Long> emptyRoleMap() {
        Map<String, Long> map = new LinkedHashMap<>();
        for (String role : ROLES) map.put(role, 0L);
        return map;
    }

    private String normalizePlan(String value) {
        if (value == null) return "Free";
        String v = value.trim().toLowerCase(Locale.ROOT);
        return v.contains("premium") || v.contains("paid") || v.contains("pro") ? "Premium" : "Free";
    }

    private String normalizeRole(String value) {
        if (value == null) return "";
        String v = value.trim().toLowerCase(Locale.ROOT);
        if (v.contains("brand")) return "Brand";
        if (v.contains("partner")) return "Partner";
        if (v.contains("organizer") || v.contains("organisation") || v.contains("organization")) return "Organizer";
        if (v.contains("traveler") || v.contains("traveller")) return "Traveler";
        return "";
    }

    private boolean isPaid(String value) {
        if (value == null) return false;
        String v = value.trim().toLowerCase(Locale.ROOT);
        return v.equals("paid") || v.equals("success") || v.equals("successful") || v.equals("completed") || v.equals("approved");
    }
}
