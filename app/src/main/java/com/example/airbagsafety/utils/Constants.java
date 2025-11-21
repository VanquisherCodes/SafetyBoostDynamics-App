package com.example.airbagsafety.utils;

public class Constants {

    // API Endpoints
    public static final String BASE_URL = "https://studev.groept.be/api/a24ib2team104/";  // Replace with your actual API base URL
    public static final String LOGIN_ENDPOINT = "auth/login";          // Login endpoint
    public static final String REGISTER_ENDPOINT = "auth/register";    // Register endpoint

    // Shared Preferences Keys
    public static final String PREF_NAME = "AirbagSafetyPrefs";          // SharedPreferences file name
    public static final String USER_LOGGED_IN = "userLoggedIn";         // Key for user login status

    // Error Messages
    public static final String ERROR_NETWORK = "Network error. Please try again later.";  // Network error
    public static final String ERROR_INVALID_CREDENTIALS = "Invalid username or password.";  // Invalid credentials error

    // Success Messages
    public static final String SUCCESS_REGISTRATION = "Registration successful!";  // Registration success
    public static final String SUCCESS_LOGIN = "Login successful!";  // Login success

    // Feature Flags (For enabling/disabling features)
    public static final boolean FEATURE_X_ENABLED = true;  // Example feature flag
    public static final boolean FEATURE_Y_ENABLED = false;  // Example feature flag

    // Intent Request Codes (For handling activity results)
    public static final int REQUEST_CODE_LOGIN = 100;  // Request code for login
    public static final int REQUEST_CODE_REGISTER = 101;  // Request code for registration
}
