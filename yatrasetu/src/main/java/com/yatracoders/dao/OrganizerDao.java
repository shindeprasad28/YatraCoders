package com.yatracoders.dao;

import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.AccountStatus;
import com.yatracoders.model.Organizer;

import java.util.HashMap;
import java.util.Map;

public class OrganizerDao {

    private static final String COLLECTION = "organizers";

    private final Firestore db;

    public OrganizerDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    public boolean save(Organizer organizer) {

        try {
            db.collection(COLLECTION)
                    .document(organizer.getUid())
                    .set(toMap(organizer))
                    .get();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Organizer organizer) {
        return save(organizer);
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

    public Organizer getByUid(String uid) {

    try {

        var document =
                db.collection(COLLECTION)
                        .document(uid)
                        .get()
                        .get();

        if (!document.exists()) {
            return null;
        }

        Organizer organizer =
                new Organizer();

        organizer.setUid(
                document.getString("uid")
        );

        organizer.setOrganizationName(
                document.getString("organizationName")
        );

        organizer.setOwnerName(
                document.getString("ownerName")
        );

        organizer.setEmail(
                document.getString("email")
        );

        organizer.setPhone(
                document.getString("phone")
        );

        organizer.setLocation(
                document.getString("location")
        );

        organizer.setOrganizationType(
                document.getString("organizationType")
        );

        organizer.setSpecialization(
                document.getString("specialization")
        );

        organizer.setExperience(
                document.getString("experience")
        );

        organizer.setRegistrationNumber(
                document.getString("registrationNumber")
        );

        organizer.setBio(
                document.getString("bio")
        );

        organizer.setProfileImageUrl(
                document.getString("profileImageUrl")
        );

        String role =
                document.getString("role");

        if (role != null) {
            organizer.setRole(
                    com.yatracoders.model.UserRole
                            .valueOf(role)
            );
        }

        String status =
                document.getString("status");

        if (status != null) {
            organizer.setStatus(
                    AccountStatus.valueOf(status)
            );
        }

        Boolean verified =
                document.getBoolean("verifiedByAdmin");

        organizer.setVerifiedByAdmin(
                verified != null && verified
        );

        Long createdAt =
                document.getLong("createdAt");

        if (createdAt != null) {
            organizer.setCreatedAt(createdAt);
        }

        Long updatedAt =
                document.getLong("updatedAt");

        if (updatedAt != null) {
            organizer.setUpdatedAt(updatedAt);
        }

        return organizer;

    } catch (Exception e) {

        e.printStackTrace();

        return null;
    }
}

    private Map<String, Object> toMap(Organizer obj) {

        Map<String, Object> data = new HashMap<>();

        data.put("uid", obj.getUid());
        data.put("organizationName", obj.getOrganizationName());
        data.put("ownerName", obj.getOwnerName());
        data.put("email", obj.getEmail());
        data.put("phone", obj.getPhone());
        data.put("location", obj.getLocation());

        data.put("organizationType", obj.getOrganizationType());
        data.put("specialization", obj.getSpecialization());
        data.put("experience", obj.getExperience());
        data.put("registrationNumber", obj.getRegistrationNumber());
        data.put("bio", obj.getBio());

        data.put("profileImageUrl", obj.getProfileImageUrl());
        data.put("role", obj.getRole().name());
        data.put("status", obj.getStatus().name());
        data.put("verifiedByAdmin", obj.isVerifiedByAdmin());

        data.put("createdAt", obj.getCreatedAt());
        data.put("updatedAt", obj.getUpdatedAt());

        return data;
    }
}