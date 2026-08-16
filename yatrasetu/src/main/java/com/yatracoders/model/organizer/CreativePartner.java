package com.yatracoders.model.organizer;

/**
 * Freelancer or creative agency available
 * through the Marketing & Brands workspace.
 */
public class CreativePartner {

    private String name;
    private String specialization;
    private double rating;
    private String experience;
    private String pricing;
    private boolean verified;

    public CreativePartner(
            String name,
            String specialization,
            double rating,
            String experience,
            String pricing,
            boolean verified
    ) {
        this.name = name;
        this.specialization = specialization;
        this.rating = rating;
        this.experience = experience;
        this.pricing = pricing;
        this.verified = verified;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getRating() {
        return rating;
    }

    public String getExperience() {
        return experience;
    }

    public String getPricing() {
        return pricing;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public void setPricing(String pricing) {
        this.pricing = pricing;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}
