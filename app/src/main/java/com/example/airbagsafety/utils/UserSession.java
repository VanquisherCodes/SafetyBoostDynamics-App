package com.example.airbagsafety.utils;

import com.example.airbagsafety.models.User;

public class UserSession {

    private static User currentUser;

    public static void setUser(User user) {
        currentUser = user;
    }

    public static void init(SharedPrefsManager prefs) {
        if (prefs != null && prefs.getUserId() != -1) {
            double height = 0;
            double weight = 0;

            try {
                String heightStr = prefs.getHeight();
                String weightStr = prefs.getWeight();

                if (!heightStr.isEmpty()) {
                    height = Double.parseDouble(heightStr.trim());
                }
                if (!weightStr.isEmpty()) {
                    weight = Double.parseDouble(weightStr.trim());
                }

            } catch (Exception e) {
                e.printStackTrace(); // fallback to 0
            }

            currentUser = new User(
                    prefs.getUserId(),
                    prefs.getFirstName(),
                    prefs.getLastName(),
                    prefs.getUserEmail(),
                    prefs.getPhoneNumber(),
                    prefs.getMedicalIllnesses(),
                    prefs.getBloodType(),
                    height,
                    weight,
                    prefs.getBirthDate(),
                    prefs.getHomeAddress()
            );
        }
    }

    public static User getUser() {
        return currentUser;
    }

    public static void clear() {
        currentUser = null;
    }
}
