package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Partner;
import com.yatracoders.model.UserRole;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PartnerDao {

    private static final String COLLECTION = "partners";

    private final Firestore db;

    public PartnerDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    public boolean save(Partner partner) {
        try {
            db.collection(COLLECTION)
                    .document(partner.getUid())
                    .set(toMap(partner))
                    .get();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Partner partner) {
        return save(partner);
    }

    public boolean delete(String uid) {
        try {
            db.collection(COLLECTION)
                    .document(uid)
                    .delete()
                    .get();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Partner getByUid(String uid) {
        try {
            DocumentSnapshot document = db.collection(COLLECTION)
                    .document(uid)
                    .get()
                    .get();

            if (!document.exists()) {
                return null;
            }

            return mapPartner(document);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Returns every partner profile stored in Firestore.
     *
     * This method intentionally does not filter by status or
     * verifiedByAdmin, so Organizer and Brand users can see
     * all partner profiles, including older profiles that do
     * not contain a status field.
     */
    public List<Partner> getAllAvailable() {
        List<Partner> result = new ArrayList<>();

        try {
            var snapshot = db.collection(COLLECTION)
                    .get()
                    .get();

            for (DocumentSnapshot document : snapshot.getDocuments()) {
                if (!document.exists()) {
                    continue;
                }

                Partner partner = mapPartner(document);

                if (partner != null) {
                    result.add(partner);
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Maps Firestore data manually so profileImageUrl and uid
     * are always available even when older documents are missing
     * one of those fields.
     */
    private Partner mapPartner(DocumentSnapshot document) {
        try {
            Partner partner = new Partner();

            String uid = document.getString("uid");
            partner.setUid(
                    uid == null || uid.trim().isEmpty()
                            ? document.getId()
                            : uid
            );

            partner.setBusinessName(document.getString("businessName"));
            partner.setContactName(document.getString("contactName"));
            partner.setEmail(document.getString("email"));
            partner.setPhone(document.getString("phone"));
            partner.setLocation(document.getString("location"));
            partner.setDescription(document.getString("description"));
            partner.setServiceCategory(document.getString("serviceCategory"));
            partner.setWebsite(document.getString("website"));
            partner.setProfileImageUrl(document.getString("profileImageUrl"));

            String role = document.getString("role");
            if (role != null && !role.trim().isEmpty()) {
                try {
                    partner.setRole(UserRole.valueOf(role.trim().toUpperCase()));
                } catch (IllegalArgumentException ignored) {
                    // Keep the default role when old data contains an unknown value.
                }
            }

            String status = document.getString("status");
            if (status != null && !status.trim().isEmpty()) {
                try {
                    partner.setStatus(AccountStatus.valueOf(status.trim().toUpperCase()));
                } catch (IllegalArgumentException ignored) {
                    // Keep the default status when old data contains an unknown value.
                }
            }

            Boolean verified = document.getBoolean("verifiedByAdmin");
            partner.setVerifiedByAdmin(Boolean.TRUE.equals(verified));

            Long createdAt = document.getLong("createdAt");
            if (createdAt != null) {
                partner.setCreatedAt(createdAt);
            }

            Long updatedAt = document.getLong("updatedAt");
            if (updatedAt != null) {
                partner.setUpdatedAt(updatedAt);
            }

            return partner;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private Map<String, Object> toMap(Partner p) {
        Map<String, Object> data = new HashMap<>();

        data.put("uid", p.getUid());
        data.put("businessName", p.getBusinessName());
        data.put("contactName", p.getContactName());
        data.put("email", p.getEmail());
        data.put("phone", p.getPhone());
        data.put("location", p.getLocation());
        data.put("description", p.getDescription());
        data.put("serviceCategory", p.getServiceCategory());
        data.put("website", p.getWebsite());
        data.put("profileImageUrl", p.getProfileImageUrl());

        if (p.getRole() != null) {
            data.put("role", p.getRole().name());
        }

        if (p.getStatus() != null) {
            data.put("status", p.getStatus().name());
        }

        data.put("verifiedByAdmin", p.isVerifiedByAdmin());
        data.put("createdAt", p.getCreatedAt());
        data.put("updatedAt", p.getUpdatedAt());

        return data;
    }
}
