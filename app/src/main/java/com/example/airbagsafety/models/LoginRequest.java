package com.example.airbagsafety.models;

import com.google.gson.annotations.SerializedName;

public class LoginRequest {
    @SerializedName("useremail")  // This must match the SQL variable name
    private String userEmail;

    @SerializedName("password")
    private String password;

    public LoginRequest(String userEmail, String password) {
        this.userEmail = userEmail;
        this.password = password;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getPassword() {
        return password;
    }
}
