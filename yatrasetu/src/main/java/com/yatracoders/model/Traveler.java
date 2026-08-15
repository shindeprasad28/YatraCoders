package com.yatracoders.model;

public class Traveler {

    private String name;
    private String email;
    private String bio;
    private int completedTrips;
    private int followers;
    private int following;

    public Traveler(
            String name,
            String email,
            String bio,
            int completedTrips,
            int followers,
            int following
    ) {
        this.name = name;
        this.email = email;
        this.bio = bio;
        this.completedTrips = completedTrips;
        this.followers = followers;
        this.following = following;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getBio() {
        return bio;
    }

    public int getCompletedTrips() {
        return completedTrips;
    }

    public int getFollowers() {
        return followers;
    }

    public int getFollowing() {
        return following;
    }
}