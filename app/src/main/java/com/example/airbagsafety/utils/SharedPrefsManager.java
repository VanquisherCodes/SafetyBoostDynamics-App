package com.example.airbagsafety.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefsManager {

    public static final String PREF_NAME = "UserPrefs";

    // SharedPref Keys
    public static final String KEY_USER_LOGIN = "userLogin";
    public static final String KEY_USER_EMAIL = "userEmail";
    public static final String KEY_USER_ID = "userId";
    public static final String PREF_DARK_MODE = "dark_mode";

    public static final String KEY_FIRST_NAME = "first_name";
    public static final String KEY_LAST_NAME = "last_name";
    public static final String KEY_PHONE_NUMBER = "phone_number";
    public static final String KEY_MEDICAL_ILLNESSES = "medical_illnesses";
    public static final String KEY_BLOOD_TYPE = "blood_type";
    public static final String KEY_HEIGHT = "height";
    public static final String KEY_WEIGHT = "weight";
    public static final String KEY_BIRTH_DATE = "birth_date";
    public static final String KEY_HOME_ADDRESS = "home_address";

    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.Editor editor;

    public SharedPrefsManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    // Save user login (username/email/id)
    public void saveUserLogin(String username) {
        editor.putString(KEY_USER_LOGIN, username).apply();
    }

    public String getUserLogin() {
        return sharedPreferences.getString(KEY_USER_LOGIN, null);
    }

    public void saveUserEmail(String email) {
        editor.putString(KEY_USER_EMAIL, email).apply();
    }

    public String getUserEmail() {
        return sharedPreferences.getString(KEY_USER_EMAIL, null);
    }

    public void saveUserId(int userId) {
        editor.putInt(KEY_USER_ID, userId).apply();
    }

    public int getUserId() {
        return sharedPreferences.getInt(KEY_USER_ID, -1); // -1 means not found
    }

    // Combine first + last name for display
    public String getUserName() {
        String firstName = getFirstName();
        String lastName = getLastName();

        if (!firstName.isEmpty() && !lastName.isEmpty()) {
            return firstName + " " + lastName;
        } else if (!firstName.isEmpty()) {
            return firstName;
        } else if (!lastName.isEmpty()) {
            return lastName;
        } else {
            return "User"; // fallback
        }
    }

    // Dark mode toggle
    public boolean getDarkMode() {
        return sharedPreferences.getBoolean(PREF_DARK_MODE, false);
    }

    public void setDarkMode(boolean isDarkMode) {
        editor.putBoolean(PREF_DARK_MODE, isDarkMode).apply();
    }

    // Store full user details
    public void saveFullUserDetails(String firstName, String lastName, String phoneNumber,
                                    String medicalIllnesses, String bloodType,
                                    String height, String weight,
                                    String birthDate, String homeAddress) {
        editor.putString(KEY_FIRST_NAME, firstName);
        editor.putString(KEY_LAST_NAME, lastName);
        editor.putString(KEY_PHONE_NUMBER, phoneNumber);
        editor.putString(KEY_MEDICAL_ILLNESSES, medicalIllnesses);
        editor.putString(KEY_BLOOD_TYPE, bloodType);
        editor.putString(KEY_HEIGHT, height);
        editor.putString(KEY_WEIGHT, weight);
        editor.putString(KEY_BIRTH_DATE, birthDate);
        editor.putString(KEY_HOME_ADDRESS, homeAddress);
        editor.apply();
    }



    // Individual getters
    public String getFirstName() {
        return sharedPreferences.getString(KEY_FIRST_NAME, "");
    }

    public String getLastName() {
        return sharedPreferences.getString(KEY_LAST_NAME, "");
    }

    public String getPhoneNumber() {
        return sharedPreferences.getString(KEY_PHONE_NUMBER, "");
    }

    public String getMedicalIllnesses() {
        return sharedPreferences.getString(KEY_MEDICAL_ILLNESSES, "");
    }

    public String getBloodType() {
        return sharedPreferences.getString(KEY_BLOOD_TYPE, "");
    }

    public String getHeight() {
        return sharedPreferences.getString(KEY_HEIGHT, "");
    }

    public String getWeight() {
        return sharedPreferences.getString(KEY_WEIGHT, "");
    }

    public String getBirthDate() {
        return sharedPreferences.getString(KEY_BIRTH_DATE, "");
    }

    public String getHomeAddress() {
        return sharedPreferences.getString(KEY_HOME_ADDRESS, "");
    }

    // Clear all preferences
    public void clear() {
        editor.clear();
        editor.apply();
    }
}
