package com.yatracoders.dao.travelerDao;

import com.yatracoders.model.Booking;
import com.yatracoders.model.Traveler;
import com.yatracoders.model.Trip;

import java.util.ArrayList;
import java.util.List;

public class TravelerDao {

    public Traveler getCurrentTraveler() {

        return new Traveler(
                "Aniket Birajdar",
                "aniket@example.com",
                "Adventure lover • Trekker • Explorer",
                12,
                486,
                214
        );
    }

    public Booking getUpcomingBooking() {

        return new Booking(
                "Rajgad Sunrise Trek",
                "24 August 2026",
                "CONFIRMED",
                "Yatra Adventures"
        );
    }

    public List<Trip> getRecommendedTrips() {

        List<Trip> trips = new ArrayList<>();

        trips.add(
                new Trip(
                        "Kedarkantha Winter Trek",
                        "Uttarakhand",
                        "12 Dec 2026",
                        "Mountain Souls",
                        "assets/images/trek1.jpg",
                        8999
                )
        );

        trips.add(
                new Trip(
                        "Valley of Flowers",
                        "Uttarakhand",
                        "18 Sep 2026",
                        "Himalayan Trails",
                        "assets/images/trek2.jpg",
                        7499
                )
        );

        trips.add(
                new Trip(
                        "Harishchandragad Night Trek",
                        "Maharashtra",
                        "05 Sep 2026",
                        "Trail Hunters",
                        "assets/images/trek3.jpg",
                        1899
                )
        );

        return trips;
    }
}