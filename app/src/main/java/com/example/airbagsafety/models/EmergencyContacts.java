package com.example.airbagsafety.models;

import com.google.gson.annotations.SerializedName;

public class EmergencyContacts {

    @SerializedName("belonging_to_user")
    private int belongingToUser;

    @SerializedName("first_name")
    private String firstName;

    @SerializedName("last_name")
    private String lastName;

    @SerializedName("phone_nr")
    private String phoneNumber;

    @SerializedName("relationship_to_user")
    private String relationship;

    public EmergencyContacts(int belongingToUser, String firstName, String lastName, String phoneNumber, String relationship) {
        this.belongingToUser = belongingToUser;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.relationship = relationship;
    }

    public int getBelongingToUser() {
        return belongingToUser;
    }

    public void setBelongingToUser(int belongingToUser) {
        this.belongingToUser = belongingToUser;
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getRelationship() {
        return relationship;
    }
}
