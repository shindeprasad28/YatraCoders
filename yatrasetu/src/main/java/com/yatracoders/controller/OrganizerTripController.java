package com.yatracoders.controller;

import com.yatracoders.dao.TripDao;
import com.yatracoders.dao.RealtimeChatDao;
import com.yatracoders.model.Trip;
import com.yatracoders.model.TripStatus;
import com.yatracoders.model.ChatConversation;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class OrganizerTripController {

    private final TripDao tripDao;
    private final ImageUploadController imageUploadController;
    private final RealtimeChatDao chatDao;

    public OrganizerTripController() {
        this.tripDao = new TripDao();
        this.imageUploadController = new ImageUploadController();
        this.chatDao = new RealtimeChatDao();
    }

    public boolean createTrip(
            String organizerUid,
            String organizerName,
            String tripName,
            String tripType,
            String location,
            String tripDate,
            String duration,
            double price,
            int totalSeats,
            String pickupPoint,
            String guide,
            String difficulty,
            String description,
            String itinerary) {
        return createTrip(organizerUid, organizerName, tripName, tripType, location,
                tripDate, duration, price, totalSeats, pickupPoint, guide, difficulty,
                description, itinerary, null);
    }

    public boolean createTrip(
            String organizerUid,
            String organizerName,
            String tripName,
            String tripType,
            String location,
            String tripDate,
            String duration,
            double price,
            int totalSeats,
            String pickupPoint,
            String guide,
            String difficulty,
            String description,
            String itinerary,
            List<File> imageFiles) {

        if (isEmpty(organizerUid) || isEmpty(tripName) || isEmpty(location)
                || price < 0 || totalSeats <= 0) {
            return false;
        }

        Trip trip = new Trip();
        trip.setOrganizerUid(organizerUid.trim());
        trip.setOrganizerName(trim(organizerName));
        trip.setTripName(tripName.trim());
        trip.setTripType(trim(tripType));
        trip.setLocation(location.trim());
        trip.setTripDate(trim(tripDate));
        trip.setDuration(trim(duration));
        trip.setPrice(price);
        trip.setTotalSeats(totalSeats);
        trip.setBookedSeats(0);
        trip.setPickupPoint(trim(pickupPoint));
        trip.setGuide(trim(guide));
        trip.setDifficulty(trim(difficulty));
        trip.setDescription(trim(description));
        trip.setItinerary(trim(itinerary));
        trip.setStatus(TripStatus.DRAFT);

        long now = System.currentTimeMillis();
        trip.setCreatedAt(now);
        trip.setUpdatedAt(now);

        if (!uploadImagesIntoTrip(trip, imageFiles, false)) {
            return false;
        }

        // The Trip must be saved first because TripDao generates the permanent tripId.
        boolean saved = tripDao.save(trip);
        if (!saved) {
            return false;
        }

        // Automatically create the private Trip Group immediately after successful
        // Trip creation. The organizer is the first member.
        ChatConversation group = chatDao.createTripGroup(trip);
        if (group == null) {
            // Do not pretend the Trip failed: the Trip already exists. The booking
            // flow also ensures this group exists before adding the first traveler.
            System.err.println("Automatic Trip Group creation failed for Trip: " + trip.getTripId());
        }

        return true;
    }

    public Trip getTrip(String tripId) {
        if (isEmpty(tripId)) return null;
        return tripDao.getById(tripId.trim());
    }

    public List<Trip> getOrganizerTrips(String organizerUid) {
        if (isEmpty(organizerUid)) return new ArrayList<>();
        return tripDao.getByOrganizerUid(organizerUid.trim());
    }

    public List<Trip> getPublishedTrips() {
        return tripDao.getPublishedTrips();
    }

    public boolean updateTrip(Trip trip) {
        if (!isValidTrip(trip)) return false;
        trip.setUpdatedAt(System.currentTimeMillis());
        boolean updated = tripDao.update(trip);
        if (updated) {
            // Keeps the automatic group's name/location metadata synchronized and
            // also repairs groups for Trips created before this feature existed.
            chatDao.createTripGroup(trip);
        }
        return updated;
    }

    public boolean addImages(Trip trip, List<File> imageFiles) {
        if (trip == null || isEmpty(trip.getTripId())) return false;
        if (!uploadImagesIntoTrip(trip, imageFiles, false)) return false;
        return tripDao.update(trip);
    }

    public boolean publishTrip(String tripId) {
        if (isEmpty(tripId)) return false;
        String id = tripId.trim();
        boolean published = tripDao.updateStatus(id, TripStatus.PUBLISHED);
        if (published) {
            Trip trip = tripDao.getById(id);
            if (trip != null) chatDao.createTripGroup(trip);
        }
        return published;
    }

    public boolean unpublishTrip(String tripId) {
        if (isEmpty(tripId)) return false;
        return tripDao.updateStatus(tripId.trim(), TripStatus.UNPUBLISHED);
    }

    public boolean deleteTrip(String tripId) {
        if (isEmpty(tripId)) return false;

        String id = tripId.trim();
        boolean deleted = tripDao.delete(id);
        if (deleted) {
            // Remove the automatic primary Trip Group with the Trip.
            chatDao.deleteConversation(RealtimeChatDao.buildTripGroupId(id));
        }
        return deleted;
    }

    private boolean uploadImagesIntoTrip(Trip trip, List<File> imageFiles, boolean replaceExisting) {
        if (imageFiles == null || imageFiles.isEmpty()) return true;

        List<String> urls = replaceExisting || trip.getImageUrls() == null
                ? new ArrayList<>()
                : new ArrayList<>(trip.getImageUrls());

        for (File file : imageFiles) {
            String url = imageUploadController.imageUpload(file);
            if (url == null || url.trim().isEmpty()) return false;
            urls.add(url);
        }
        trip.setImageUrls(urls);
        return true;
    }

    private boolean isValidTrip(Trip trip) {
        return trip != null
                && !isEmpty(trip.getTripId())
                && !isEmpty(trip.getOrganizerUid())
                && !isEmpty(trip.getTripName())
                && !isEmpty(trip.getLocation())
                && trip.getPrice() >= 0
                && trip.getTotalSeats() > 0
                && trip.getBookedSeats() >= 0
                && trip.getBookedSeats() <= trip.getTotalSeats();
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
