package com.yatracoders.controller.traveler;

import com.yatracoders.dao.travelerDao.TravelerDao;
import com.yatracoders.model.Booking;
import com.yatracoders.model.Traveler;
import com.yatracoders.model.Trip;

import java.util.List;

public class TravelerController {

    private final TravelerDao travelerDao;

    public TravelerController() {
        this.travelerDao = new TravelerDao();
    }

    public Traveler getTraveler() {
        return travelerDao.getCurrentTraveler();
    }

    public Booking getUpcomingBooking() {
        return travelerDao.getUpcomingBooking();
    }

    public List<Trip> getRecommendedTrips() {
        return travelerDao.getRecommendedTrips();
    }
}