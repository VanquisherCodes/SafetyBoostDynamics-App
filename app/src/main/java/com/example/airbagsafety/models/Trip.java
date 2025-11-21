package com.example.airbagsafety.models;

public class Trip {
    private int tripId;
    private String date;
    private double distance;
    private double duration;

    // Constructor
    public Trip(int tripId, String date, double distance, double duration) {
        this.tripId = tripId;
        this.date = date;
        this.distance = distance;
        this.duration = duration;
    }

    // Getters and Setters
    public int getTripId() {
        return tripId;
    }

    public void setTripId(int tripId) {
        this.tripId = tripId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
}
