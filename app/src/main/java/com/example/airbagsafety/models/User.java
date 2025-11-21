package com.example.airbagsafety.models;

import com.google.gson.annotations.SerializedName;

public class User {

    @SerializedName("first_name")
    private String firstName;

    @SerializedName("last_name")
    private String lastName;

    @SerializedName("birthdate")
    private String birthDate;

    @SerializedName("Blood_type")
    private String bloodType;

    @SerializedName("height")
    private double height;

    @SerializedName("weight")
    private double weight;

    @SerializedName("home_adres")
    private String homeAddress;

    @SerializedName("phone_nr")
    private String phoneNumber;

    @SerializedName("medical_ilnesses")
    private String medicalIllnesses;

    @SerializedName("password")
    private String password;

    @SerializedName("user_email")
    private String userEmail;

    @SerializedName("user_id")
    private int userId;

    // ✅ FIXED: Now height and weight are double (no more String)
    public User(int userId, String firstName, String lastName, String userEmail,
                String phoneNumber, String medicalIllnesses, String bloodType,
                double height, double weight, String birthDate, String homeAddress) {

        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.userEmail = userEmail;
        this.phoneNumber = phoneNumber;
        this.medicalIllnesses = medicalIllnesses;
        this.bloodType = bloodType;
        this.height = height;
        this.weight = weight;
        this.birthDate = birthDate;
        this.homeAddress = homeAddress;
    }

    // Getters and setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getHomeAddress() { return homeAddress; }
    public void setHomeAddress(String homeAddress) { this.homeAddress = homeAddress; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getMedicalIllnesses() { return medicalIllnesses; }
    public void setMedicalIllnesses(String medicalIllnesses) { this.medicalIllnesses = medicalIllnesses; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
}
