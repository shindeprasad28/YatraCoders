package com.yatracoders.dao;

import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Partner;

import java.util.HashMap;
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
            return false;
        }
    }

    public Partner getByUid(String uid) {

    try {

        var document =
                db.collection(COLLECTION)
                        .document(uid)
                        .get()
                        .get();

        if (!document.exists()) {
            return null;
        }

        Partner partner =
                new Partner();

        partner.setUid(
                document.getString("uid")
        );

        partner.setBusinessName(
                document.getString("businessName")
        );

        partner.setContactName(
                document.getString("contactName")
        );

        partner.setEmail(
                document.getString("email")
        );

        partner.setPhone(
                document.getString("phone")
        );

        partner.setLocation(
                document.getString("location")
        );

        partner.setDescription(
                document.getString("description")
        );

        partner.setServiceCategory(
                document.getString("serviceCategory")
        );

        partner.setWebsite(
                document.getString("website")
        );

        partner.setProfileImageUrl(
                document.getString("profileImageUrl")
        );

        String role =
                document.getString("role");

        if (role != null) {

            partner.setRole(
                    com.yatracoders.model.UserRole
                            .valueOf(role)
            );
        }

        String status =
                document.getString("status");

        if (status != null) {

            partner.setStatus(
                    AccountStatus.valueOf(status)
            );
        }

        Boolean verified =
                document.getBoolean(
                        "verifiedByAdmin"
                );

        partner.setVerifiedByAdmin(
                verified != null && verified
        );

        Long createdAt =
                document.getLong("createdAt");

        if (createdAt != null) {

            partner.setCreatedAt(
                    createdAt
            );
        }

        Long updatedAt =
                document.getLong("updatedAt");

        if (updatedAt != null) {

            partner.setUpdatedAt(
                    updatedAt
            );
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

        data.put("role", p.getRole().name());
        data.put("status", p.getStatus().name());
        data.put("verifiedByAdmin", p.isVerifiedByAdmin());

        data.put("createdAt", p.getCreatedAt());
        data.put("updatedAt", p.getUpdatedAt());

        return data;
    }
}