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
    private final RealtimeChatDao chatDao;

    public BookingDao() {
        db = FirebaseConfig.getFirebaseStore();
        chatDao = new RealtimeChatDao();
    }

    public boolean save(Booking booking) {
        try {
            if (booking == null) return false;
            DocumentReference ref = db.collection(COLLECTION).document();
            booking.setBookingId(ref.getId());
            if (booking.getBookedAt() == 0) booking.setBookedAt(System.currentTimeMillis());
            booking.setUpdatedAt(System.currentTimeMillis());
            ref.set(booking).get();
            joinTripGroup(booking);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Booking> getByTripId(String tripId) {
        List<Booking> bookings = new ArrayList<>();
        try {
            if (blank(tripId)) return bookings;
            QuerySnapshot result = db.collection(COLLECTION).whereEqualTo("tripId", tripId.trim()).get().get();
            for (DocumentSnapshot document : result.getDocuments()) {
                Booking booking = document.toObject(Booking.class);
                if (booking != null) bookings.add(booking);
            }
        } catch (Exception e) { e.printStackTrace(); }
        bookings.sort((a, b) -> Long.compare(b.getBookedAt(), a.getBookedAt()));
        return bookings;
    }

    public List<Booking> getByTravelerUid(String travelerUid) {
        List<Booking> bookings = new ArrayList<>();
        try {
            if (blank(travelerUid)) return bookings;
            QuerySnapshot result = db.collection(COLLECTION).whereEqualTo("travelerUid", travelerUid.trim()).get().get();
            for (DocumentSnapshot document : result.getDocuments()) {
                Booking booking = document.toObject(Booking.class);
                if (booking != null) bookings.add(booking);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return bookings;
    }

  

public boolean createBooking(Booking booking) {

    if (booking == null) {
        return false;
    }

    String bookingId = booking.getBookingId();

    if (blank(bookingId)) {
        return createBookingWithId(
                booking,
                db.collection(COLLECTION).document().getId()
        );
    }

    return createBookingWithId(
            booking,
            bookingId
    );
}


public boolean updateStatus(
        String bookingId,
        String status
) {

    try {

        if (bookingId == null
                || bookingId.trim().isEmpty()
                || status == null
                || status.trim().isEmpty()) {

            return false;
        }

        db.collection(COLLECTION)
                .document(
                        bookingId.trim()
                )
                .update(
                        "status",
                        status.trim().toUpperCase(),
                        "updatedAt",
                        System.currentTimeMillis()
                )
                .get();

        return true;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}


// CREATE BOOKING WITH FIXED BOOKING ID

public boolean createBookingWithId(
        Booking booking,
        String bookingId
) {

    if (booking == null
            || blank(bookingId)
            || blank(booking.getTripId())
            || blank(booking.getTravelerUid())
            || booking.getTravelerCount() <= 0) {

        return false;
    }

    try {

        final DocumentReference tripRef =
                db.collection("trips")
                        .document(
                                booking.getTripId()
                        );

        final DocumentReference bookingRef =
                db.collection(COLLECTION)
                        .document(
                                bookingId
                        );

        db.runTransaction(transaction -> {

            DocumentSnapshot tripSnapshot =
                    transaction
                            .get(tripRef)
                            .get();

            if (!tripSnapshot.exists()) {
                throw new IllegalStateException(
                        "Trip not found."
                );
            }

            Trip trip =
                    tripSnapshot.toObject(
                            Trip.class
                    );

            if (trip == null) {
                throw new IllegalStateException(
                        "Trip data could not be read."
                );
            }

            int booked =
                    trip.getBookedSeats();

            int total =
                    trip.getTotalSeats();

            if (booked
                    + booking.getTravelerCount()
                    > total) {

                throw new IllegalStateException(
                        "Not enough seats available."
                );
            }

            long now =
                    System.currentTimeMillis();

            booking.setBookingId(
                    bookingId
            );

            booking.setBookedAt(
                    now
            );

            booking.setUpdatedAt(
                    now
            );

            booking.setStatus(
                    "CONFIRMED"
            );

            transaction.update(
                    tripRef,
                    "bookedSeats",
                    booked
                            + booking.getTravelerCount(),
                    "updatedAt",
                    now
            );

            transaction.set(
                    bookingRef,
                    booking
            );

            return null;

        }).get();

        // Add traveler to trip chat group
        joinTripGroup(
                booking
        );

        return true;

    } catch (Exception e) {

        System.err.println(
                "Booking creation failed: "
                        + e.getMessage()
        );

        return false;
    }
}
    private void joinTripGroup(Booking booking) {
        if (booking == null) return;

        // Backward compatible: if the trip was created before automatic groups
        // were enabled, create its primary group now and then add the traveler.
        if (chatDao.getTripGroup(booking.getTripId()) == null) {
            Trip trip = null;
            try {
                DocumentSnapshot snapshot = db.collection("trips")
                        .document(booking.getTripId()).get().get();
                if (snapshot.exists()) trip = snapshot.toObject(Trip.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (trip != null) chatDao.createTripGroup(trip);
        }

        if (!chatDao.addTravelerToTripGroup(booking.getTripId(), booking.getTravelerUid())) {
            System.err.println("Traveler could not be added to primary trip group: " + booking.getTripId());
        }
        chatDao.addTravelerToCustomTripGroups(booking.getTripId(), booking.getTravelerUid());
    }

    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
