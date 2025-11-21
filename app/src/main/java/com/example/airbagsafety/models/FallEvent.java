package com.example.airbagsafety.models;

import com.google.gson.annotations.SerializedName;

public class FallEvent {

    @SerializedName("id")
    private int id;

    @SerializedName("trip_id")
    private int tripId;

    @SerializedName("timestamp")
    private String timestamp;

    @SerializedName("location")
    private String location;

    @SerializedName("sos_sent")
    private int sosSent;

    // Optional field if needed in the future
    private String status;

    public FallEvent(int id, int tripId, String timestamp, String location) {
        this.id = id;
        this.tripId = tripId;
        this.timestamp = timestamp;
        this.location = location;
        this.sosSent = 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int isSosSent() { return sosSent; }
    public void setSosSent(int sosSent) { this.sosSent = sosSent; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
