package com.example.airbagsafety.utils;

public class ChatbotHelper {

    public static String getResponse(String input) {
        input = input.toLowerCase();

        if (input.contains("helmet") || input.contains("head")) {
            return "Always wear a licensed helmet approved by the EU commission while riding.";
        } else if (input.contains("emergency")) {
            return "In an emergency, press the SOS button in the app.";
        } else if (input.contains("blood") || input.contains("type")) {
            return "Your blood type is stored in your profile. Make sure it's correct!";
        } else if (input.contains("airbag")) {
            return "The airbag inflates when a fall is detected using the sensor.";
        } else if (input.contains("safety")) {
            return "Ensure your equipment is calibrated and check your battery level.";
        } else if (input.contains("contact")) {
            return "Go to Emergency Contacts to add or test an alert.";
        } else {
            return "Sorry, I didn’t understand that. Please ask about helmet, airbag, blood type, etc.";
        }
    }
}
