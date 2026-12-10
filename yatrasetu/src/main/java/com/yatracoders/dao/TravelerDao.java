package com.yatracoders.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.Traveler;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class TravelerDao {

    private static final String COLLECTION = "travelers";

    private final Firestore db;

    public TravelerDao() {
        this.db = FirebaseConfig.getFirebaseStore();
    }
public boolean save(Traveler traveler) {

    try {
        System.out.println("Saving Traveler to Firestore...");
        System.out.println("UID: " + traveler.getUid());
        System.out.println("Email: " + traveler.getEmail());

        db.collection(COLLECTION)
                .document(traveler.getUid())
                .set(toMap(traveler))
                .get();

        System.out.println("Traveler saved successfully!");

        return true;

    } catch (InterruptedException e) {

        Thread.currentThread().interrupt();
        e.printStackTrace();
        return false;

    } catch (ExecutionException e) {

        System.out.println("Firestore save failed!");
        e.printStackTrace();

        if (e.getCause() != null) {
            System.out.println("CAUSE: " + e.getCause().getMessage());
            e.getCause().printStackTrace();
        }

        return false;

    } catch (Exception e) {

        System.out.println("Unexpected error while saving Traveler!");
        e.printStackTrace();
        return false;
    }
}

    public Traveler findByUid(String uid) {

        try {
            ApiFuture<DocumentSnapshot> future =
                    db.collection(COLLECTION)
                            .document(uid)
                            .get();

            DocumentSnapshot document = future.get();

            if (!document.exists()) {
                return null;
            }

            return document.toObject(Traveler.class);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;

        } catch (ExecutionException e) {
            return null;
        }
    }

    public boolean existsByEmail(String email) {

        try {
            return !db.collection(COLLECTION)
                    .whereEqualTo("email", email)
                    .limit(1)
                    .get()
                    .get()
                    .isEmpty();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;

        } catch (ExecutionException e) {
            return false;
        }
    }

    public boolean update(Traveler traveler) {
        return save(traveler);
    }

    public boolean delete(String uid) {

        try {
            db.collection(COLLECTION)
                    .document(uid)
                    .delete()
                    .get();

            return true;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;

        } catch (ExecutionException e) {
            return false;
        }
    }

    private Map<String, Object> toMap(Traveler traveler) {

        Map<String, Object> data = new HashMap<>();

        data.put("uid", traveler.getUid());
        data.put("fullName", traveler.getFullName());
        data.put("email", traveler.getEmail());
        data.put("phone", traveler.getPhone());
        data.put("location", traveler.getLocation());
        data.put("bio", traveler.getBio());
        data.put("profileImageUrl", traveler.getProfileImageUrl());

        data.put("role", traveler.getRole().name());
        data.put("status", traveler.getStatus().name());

        data.put("emailVerified", traveler.isEmailVerified());
        data.put("phoneVerified", traveler.isPhoneVerified());

        data.put("createdAt", traveler.getCreatedAt());
        data.put("updatedAt", traveler.getUpdatedAt());

        return data;
    }
    /** Fetch all approved profiles with Cloudinary profileImageUrl. */
    public java.util.List<Traveler> getAllAvailable() {
        java.util.List<Traveler> result = new java.util.ArrayList<>();
        try {
            var snapshot = db.collection("travelers")
                    .whereEqualTo("status", "APPROVED")
                    .get().get();
            for (DocumentSnapshot document : snapshot.getDocuments()) {
                Traveler item = document.toObject(Traveler.class);
                if (item != null) {
                    if (item.getUid() == null || item.getUid().trim().isEmpty()) item.setUid(document.getId());
                    result.add(item);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

}
