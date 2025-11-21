package com.example.airbagsafety.models;

import com.google.gson.annotations.SerializedName;

import java.util.Date;

public class PastTrip {
    @SerializedName("id")
    private String id;

    @SerializedName("start_time")
    private Date startTime;

    @SerializedName("end_time")
    private Date endTime;

    @SerializedName("distance")
    private double distance;

    @SerializedName("duration")
    private long duration;

    public PastTrip(String id, Date startTime, Date endTime, double distance) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.distance = distance;
        this.duration = endTime.getTime() - startTime.getTime();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
        if (endTime != null) {
            this.duration = endTime.getTime() - startTime.getTime();
        }
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
        if (startTime != null) {
            this.duration = endTime.getTime() - startTime.getTime();
        }
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }
} 