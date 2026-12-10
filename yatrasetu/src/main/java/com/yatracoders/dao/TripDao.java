package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.Trip;
import com.yatracoders.model.TripStatus;

import java.util.ArrayList;
import java.util.List;

public class TripDao {

    private final Firestore db;

    public TripDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    public boolean save(Trip trip) {
        try {
            if (trip == null) return false;
            DocumentReference document = db.collection("trips").document();
            trip.setTripId(document.getId());
            document.set(trip).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Trip getById(String tripId) {
        try {
            if (tripId == null || tripId.trim().isEmpty()) return null;
            DocumentSnapshot document = db.collection("trips")
                    .document(tripId.trim()).get().get();
            return document.exists() ? document.toObject(Trip.class) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Trip> getByOrganizerUid(String organizerUid) {
        List<Trip> trips = new ArrayList<>();
        try {
            if (organizerUid == null || organizerUid.trim().isEmpty()) return trips;
            QuerySnapshot result = db.collection("trips")
                    .whereEqualTo("organizerUid", organizerUid.trim())
                    .get().get();
            for (DocumentSnapshot document : result.getDocuments()) {
                Trip trip = document.toObject(Trip.class);
                if (trip != null) trips.add(trip);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return trips;
    }

    public List<Trip> getPublishedTrips() {
        List<Trip> trips = new ArrayList<>();
        try {
            QuerySnapshot result = db.collection("trips")
                    .whereEqualTo("status", TripStatus.PUBLISHED)
                    .get().get();
            for (DocumentSnapshot document : result.getDocuments()) {
                Trip trip = document.toObject(Trip.class);
                if (trip != null) trips.add(trip);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return trips;
    }

    /**
     * Returns the latest 10 published trips.
     *
     * This method is specifically for the AI Assistant.
     * Existing TripDao methods are not changed.
     */
    public List<Trip> getLatestPublishedTripsForAI() {
        List<Trip> trips = new ArrayList<>();

        try {
            QuerySnapshot result = db.collection("trips")
                    .whereEqualTo("status", TripStatus.PUBLISHED)
                    .orderBy("createdAt", Query.Direction.DESCENDING)
                    .limit(10)
                    .get()
                    .get();

            for (DocumentSnapshot document : result.getDocuments()) {
                Trip trip = document.toObject(Trip.class);

                if (trip != null) {
                    trips.add(trip);
                }
            }

        } catch (Exception e) {
            System.err.println("Error loading latest published trips for AI:");
            e.printStackTrace();
        }

        return trips;
    }

    public boolean update(Trip trip) {
        try {
            if (trip == null || trip.getTripId() == null || trip.getTripId().trim().isEmpty()) return false;
            trip.setUpdatedAt(System.currentTimeMillis());
            db.collection("trips").document(trip.getTripId()).set(trip).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateStatus(String tripId, TripStatus status) {
        try {
            if (tripId == null || tripId.trim().isEmpty() || status == null) return false;
            db.collection("trips").document(tripId.trim())
                    .update("status", status, "updatedAt", System.currentTimeMillis())
                    .get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String tripId) {
        try {
            if (tripId == null || tripId.trim().isEmpty()) return false;
            db.collection("trips").document(tripId.trim()).delete().get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}