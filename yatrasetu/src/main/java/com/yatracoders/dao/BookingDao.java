package com.yatracoders.dao;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import com.yatracoders.config.FirebaseConfig;
import com.yatracoders.model.Booking;
import com.yatracoders.model.Trip;

import java.util.ArrayList;
import java.util.List;

public class BookingDao {

    private static final String COLLECTION = "bookings";
    private final Firestore db;

    public BookingDao() {
        db = FirebaseConfig.getFirebaseStore();
    }

    public boolean save(Booking booking) {
        try {
            if (booking == null) return false;
            DocumentReference ref = db.collection(COLLECTION).document();
            booking.setBookingId(ref.getId());
            if (booking.getBookedAt() == 0) booking.setBookedAt(System.currentTimeMillis());
            booking.setUpdatedAt(System.currentTimeMillis());
            ref.set(booking).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Booking> getByTripId(String tripId) {
        List<Booking> bookings = new ArrayList<>();
        try {
            if (tripId == null || tripId.trim().isEmpty()) return bookings;
            QuerySnapshot result = db.collection(COLLECTION)
                    .whereEqualTo("tripId", tripId.trim())
                    .get().get();
            for (DocumentSnapshot document : result.getDocuments()) {
                Booking booking = document.toObject(Booking.class);
                if (booking != null) bookings.add(booking);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bookings.sort((a, b) -> Long.compare(b.getBookedAt(), a.getBookedAt()));
        return bookings;
    }

    public List<Booking> getByTravelerUid(String travelerUid) {
        List<Booking> bookings = new ArrayList<>();
        try {
            if (travelerUid == null || travelerUid.trim().isEmpty()) return bookings;
            QuerySnapshot result = db.collection(COLLECTION)
                    .whereEqualTo("travelerUid", travelerUid.trim())
                    .get().get();
            for (DocumentSnapshot document : result.getDocuments()) {
                Booking booking = document.toObject(Booking.class);
                if (booking != null) bookings.add(booking);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookings;
    }

    /**
     * Atomically reserves seats and creates the booking.
     * This prevents two users from exceeding the trip capacity.
     */
    public boolean createBooking(Booking booking) {
        if (booking == null || booking.getTripId() == null || booking.getTravelerCount() <= 0) return false;

        try {
            final DocumentReference tripRef = db.collection("trips").document(booking.getTripId());
            final DocumentReference bookingRef = db.collection(COLLECTION).document();

            db.runTransaction(transaction -> {
                DocumentSnapshot tripSnapshot = transaction.get(tripRef).get();
                if (!tripSnapshot.exists()) {
                    throw new IllegalStateException("Trip not found.");
                }

                Trip trip = tripSnapshot.toObject(Trip.class);
                if (trip == null) throw new IllegalStateException("Trip data could not be read.");

                int booked = trip.getBookedSeats();
                int total = trip.getTotalSeats();
                if (booked + booking.getTravelerCount() > total) {
                    throw new IllegalStateException("Not enough seats available.");
                }

                long now = System.currentTimeMillis();
                booking.setBookingId(bookingRef.getId());
                booking.setBookedAt(now);
                booking.setUpdatedAt(now);
                booking.setStatus("CONFIRMED");

                transaction.update(tripRef,
                        "bookedSeats", booked + booking.getTravelerCount(),
                        "updatedAt", now);
                transaction.set(bookingRef, booking);
                return null;
            }).get();

            return true;
        } catch (Exception e) {
            System.err.println("Booking creation failed: " + e.getMessage());
            return false;
        }
    }
}
