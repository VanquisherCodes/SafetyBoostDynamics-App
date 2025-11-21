// HelpSOSFragment.java
package com.example.airbagsafety.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.airbagsafety.BuildConfig;
import com.example.airbagsafety.R;
import com.example.airbagsafety.models.User;
import com.example.airbagsafety.utils.GmailSender;
import com.example.airbagsafety.utils.UserSession;
import com.example.airbagsafety.activities.ChatbotActivity;

import javax.mail.MessagingException;

public class HelpSOSFragment extends Fragment {

    private Button sosButton, chatbotButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_help_sos, container, false);

        sosButton = view.findViewById(R.id.sosButton);
        chatbotButton = view.findViewById(R.id.chatbotButton);

        sosButton.setOnClickListener(v -> sendSosEmail());
        chatbotButton.setOnClickListener(v -> openChatbot());

        return view;
    }

    private void sendSosEmail() {
        User user = UserSession.getUser();

        if (user == null) {
            Toast.makeText(getContext(), "No user logged in!", Toast.LENGTH_LONG).show();
            return;
        }

        String subject = "HELP SOS";

        String message = "🚨 EMERGENCY ALERT 🚨\n\n"
                + "The following user has triggered an SOS alert from the SafetyBoost Dynamics App:\n\n"
                + "👤 User ID: " + user.getUserId() + "\n"
                + "📛 Name: " + user.getFirstName() + " " + user.getLastName() + "\n"
                + "📧 Email: " + user.getUserEmail() + "\n"
                + "📱 Phone: " + user.getPhoneNumber() + "\n"
                + "🏠 Address: " + user.getHomeAddress() + "\n"
                + "❤️ Blood Type: " + user.getBloodType() + "\n"
                + "💊 Medical Illnesses: " + user.getMedicalIllnesses() + "\n"
                + "📏 Height: " + user.getHeight() + " cm\n"
                + "⚖️ Weight: " + user.getWeight() + " kg\n"
                + "🎂 Birthdate: " + user.getBirthDate() + "\n\n"
                + "Please respond immediately!";

        String fromEmail = BuildConfig.GMAIL_EMAIL;
        String fromPassword = BuildConfig.GMAIL_APP_PASSWORD;
        String toEmail = "safetyboostdynamicshelion@gmail.com";

        new Thread(() -> {
            try {
                GmailSender.sendEmail(fromEmail, fromPassword, toEmail, subject, message);
                requireActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "🚨 SOS Email Sent!", Toast.LENGTH_SHORT).show());
            } catch (MessagingException e) {
                requireActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "Email failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    private void openChatbot() {
        Intent intent = new Intent(requireContext(), ChatbotActivity.class);
        startActivity(intent);
    }
}
