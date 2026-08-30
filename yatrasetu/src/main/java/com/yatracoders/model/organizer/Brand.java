package com.yatracoders.model.organizer;

/**
 * Brand available for sponsorship, campaign
 * or travel partnership opportunities.
 */
public class Brand {

    private String name;
    private String category;
    private double rating;
    private String followers;
    private String status;
    private String description;

    public Brand(
            String name,
            String category,
            double rating,
            String followers,
            String status,
            String description
    ) {
        this.name = name;
        this.category = category;
        this.rating = rating;
        this.followers = followers;
        this.status = status;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getRating() {
        return rating;
    }

    public String getFollowers() {
        return followers;
    }

    public String getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setFollowers(String followers) {
        this.followers = followers;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
