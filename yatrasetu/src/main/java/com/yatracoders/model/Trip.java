package com.yatracoders.model;

public class Trip {

    private String title;
    private String location;
    private String date;
    private String organizer;
    private String image;
    private double price;

    public Trip(
            String title,
            String location,
            String date,
            String organizer,
            String image,
            double price
    ) {
        this.title = title;
        this.location = location;
        this.date = date;
        this.organizer = organizer;
        this.image = image;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getOrganizer() {
        return organizer;
    }

    public String getImage() {
        return image;
    }

    public double getPrice() {
        return price;
    }
}