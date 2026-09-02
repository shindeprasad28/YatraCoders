package com.yatracoders.dao;

import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.Brand;

import java.util.HashMap;
import java.util.Map;

public class BrandDao {

    private static final String COLLECTION = "brands";

    private final Firestore db;

    public BrandDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    public boolean save(Brand brand) {

        try {
            db.collection(COLLECTION)
                    .document(brand.getUid())
                    .set(toMap(brand))
                    .get();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Brand brand) {
        return save(brand);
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

    private Map<String, Object> toMap(Brand b) {

        Map<String, Object> data = new HashMap<>();

        data.put("uid", b.getUid());
        data.put("businessName", b.getBusinessName());
        data.put("contactName", b.getContactName());
        data.put("email", b.getEmail());
        data.put("phone", b.getPhone());
        data.put("location", b.getLocation());
        data.put("description", b.getDescription());

        data.put("industry", b.getIndustry());
        data.put("website", b.getWebsite());
        data.put("profileImageUrl", b.getProfileImageUrl());

        data.put("role", b.getRole().name());
        data.put("status", b.getStatus().name());
        data.put("verifiedByAdmin", b.isVerifiedByAdmin());

        data.put("createdAt", b.getCreatedAt());
        data.put("updatedAt", b.getUpdatedAt());

        return data;
    }
}