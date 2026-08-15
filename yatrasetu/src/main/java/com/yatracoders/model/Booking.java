package com.yatracoders.model;

public class Booking {

    private String tripName;
    private String date;
    private String status;
    private String organizer;

    public Booking(
            String tripName,
            String date,
            String status,
            String organizer
    ) {
        this.tripName = tripName;
        this.date = date;
        this.status = status;
        this.organizer = organizer;
    }

    public String getTripName() {
        return tripName;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public String getOrganizer() {
        return organizer;
    }
}