package com.yatracoders.dao;

import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.Admin;

import java.util.HashMap;
import java.util.Map;

public class AdminDao {

    private static final String COLLECTION = "admins";

    private final Firestore db;

    public AdminDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    public boolean save(Admin admin) {

        try {
            db.collection(COLLECTION)
                    .document(admin.getUid())
                    .set(toMap(admin))
                    .get();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Admin admin) {
        return save(admin);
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

    private Map<String, Object> toMap(Admin a) {

        Map<String, Object> data = new HashMap<>();

        data.put("uid", a.getUid());
        data.put("fullName", a.getFullName());
        data.put("email", a.getEmail());
        data.put("phone", a.getPhone());

        data.put("adminLevel", a.getAdminLevel());
        data.put("profileImageUrl", a.getProfileImageUrl());

        data.put("role", a.getRole().name());
        data.put("status", a.getStatus().name());

        data.put("createdAt", a.getCreatedAt());
        data.put("updatedAt", a.getUpdatedAt());

        return data;
    }
}