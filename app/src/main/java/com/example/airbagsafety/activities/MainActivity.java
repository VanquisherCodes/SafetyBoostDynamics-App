package com.example.airbagsafety.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.viewpager2.widget.ViewPager2;

import com.example.airbagsafety.BuildConfig;
import com.example.airbagsafety.R;
import com.example.airbagsafety.adapters.ViewPagerAdapter;
import com.example.airbagsafety.models.FallEvent;
import com.example.airbagsafety.models.User;
import com.example.airbagsafety.network.ApiClient;
import com.example.airbagsafety.network.ApiService;
import com.example.airbagsafety.utils.GmailSender;
import com.example.airbagsafety.utils.SharedPrefsManager;
import com.example.airbagsafety.utils.UserSession;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.List;

import javax.mail.MessagingException;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private SharedPrefsManager prefs;
    private Switch darkModeSwitch;
    private ApiService apiService;
    private Handler fallCheckHandler;
    private Runnable fallCheckRunnable;
    private static final int FALL_CHECK_INTERVAL = 15000; // 15 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        prefs = new SharedPrefsManager(this);

        // Apply dark mode based on saved preferences before UI loads
        if (prefs.getDarkMode()) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Check if the user is logged in; if not, redirect to login
        if (prefs.getUserId() == -1 || prefs.getFirstName().isEmpty()) {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
            return;
        }

        UserSession.init(prefs);
        User user = UserSession.getUser();
        if (user == null || user.getFirstName() == null) {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
            return;
        }

        // Setup UI elements
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        TextView appTitle = findViewById(R.id.appTitle);
        darkModeSwitch = findViewById(R.id.darkModeSwitch);

        String fullName = user.getFirstName() + " " + user.getLastName();
        appTitle.setText("Welcome, " + fullName + "!");
        setupDarkModeSwitch();

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("Features"); break;
                case 1: tab.setText("Profile"); break;
                default: tab.setText("Tab " + position); break;
            }
        }).attach();

        // Initialize API service and start monitoring for fall events
        apiService = ApiClient.getClient().create(ApiService.class);
        checkUnsentFalls(user.getUserId());  // Check for any unsent falls first
        startFallMonitoring(user.getUserId());
    }

    private void setupDarkModeSwitch() {
        boolean isDarkMode = prefs.getDarkMode();
        darkModeSwitch.setChecked(isDarkMode);
        AppCompatDelegate.setDefaultNightMode(
                isDarkMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );
        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.setDarkMode(isChecked);
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );
        });
    }

    private void checkUnsentFalls(int userId) {
        apiService.getUnsentFalls(userId).enqueue(new Callback<List<FallEvent>>() {
            @Override
            public void onResponse(Call<List<FallEvent>> call, Response<List<FallEvent>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<FallEvent> unsentFalls = response.body();
                    for (FallEvent fall : unsentFalls) {
                        sendSosFromFall(fall);
                        updateFallSosSent(fall.getId());
                    }
                }
            }

            @Override
            public void onFailure(Call<List<FallEvent>> call, Throwable t) {
                Log.e("FallMonitor", "Error fetching unsent falls: " + t.getMessage());
            }
        });
    }

    private void updateFallSosSent(int fallId) {
        Log.d("FallMonitor", "🔄 Updating sos_sent status for fall " + fallId);
        apiService.updateFallSosSent(fallId).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    Log.d("FallMonitor", "✅ Successfully updated sos_sent for fall " + fallId);
                } else {
                    Log.e("FallMonitor", "❌ Failed to update sos_sent for fall " + fallId + ". Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.e("FallMonitor", "❌ Error updating sos_sent for fall " + fallId + ": " + t.getMessage());
            }
        });
    }

    private void startFallMonitoring(int userId) {
        // Create a new handler on the main looper
        fallCheckHandler = new Handler(Looper.getMainLooper());
        
        // Create the runnable for checking falls
        fallCheckRunnable = new Runnable() {
            @Override
            public void run() {
                Log.d("FallMonitor", "🔍 Checking for unsent fall events...");
                // Call the API endpoint using the user ID to get only unsent falls
                apiService.getUnsentFalls(userId).enqueue(new Callback<List<FallEvent>>() {
                    @Override
                    public void onResponse(Call<List<FallEvent>> call, Response<List<FallEvent>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            List<FallEvent> unsentFalls = response.body();
                            Log.d("FallMonitor", "📥 Received " + unsentFalls.size() + " unsent fall events");
                            
                            // Process all unsent falls
                            for (FallEvent fall : unsentFalls) {
                                Log.d("FallMonitor", "📋 Processing Fall Event:" +
                                    "\n   ID: " + fall.getId() +
                                    "\n   Trip ID: " + fall.getTripId() +
                                    "\n   Location: " + fall.getLocation() +
                                    "\n   Timestamp: " + fall.getTimestamp());
                                
                                Log.d("FallMonitor", "🚨 Sending SOS for fall event: " + fall.getId());
                                sendSosFromFall(fall);
                                updateFallSosSent(fall.getId());
                            }
                        } else {
                            Log.d("FallMonitor", "📭 No unsent fall events found");
                            if (!response.isSuccessful()) {
                                Log.e("FallMonitor", "❌ Response not successful. Code: " + response.code());
                            }
                        }
                        Log.d("FallMonitor", "⏰ Scheduling next check in " + (FALL_CHECK_INTERVAL/1000) + " seconds");
                        // Schedule the next check
                        fallCheckHandler.postDelayed(fallCheckRunnable, FALL_CHECK_INTERVAL);
                    }

                    @Override
                    public void onFailure(Call<List<FallEvent>> call, Throwable t) {
                        Log.e("FallMonitor", "❌ Error fetching unsent fall events: " + t.getMessage());
                        Log.d("FallMonitor", "⏰ Scheduling next check in " + (FALL_CHECK_INTERVAL/1000) + " seconds despite error");
                        // Even if there's an error, schedule the next check
                        fallCheckHandler.postDelayed(fallCheckRunnable, FALL_CHECK_INTERVAL);
                    }
                });
            }
        };

        Log.d("FallMonitor", "🚀 Starting fall monitoring for user " + userId);
        // Start the periodic checks
        fallCheckHandler.post(fallCheckRunnable);
    }

    private void sendSosFromFall(FallEvent fall) {
        User user = UserSession.getUser();
        if (user == null) {
            Log.e("FallMonitor", "❌ Cannot send SOS: User is null");
            return;
        }

        Log.d("FallMonitor", "📧 Preparing to send SOS email for fall " + fall.getId());
        String subject = "🚨 New Fall Detected!";
        String message = "🛑 A fall has just been detected!\n\n"
                + "📍 Location: " + fall.getLocation() + "\n"
                + "🕒 Time: " + fall.getTimestamp() + "\n"
                + "🚲 Trip ID: " + fall.getTripId() + "\n"
                + "👤 User: " + user.getFirstName() + " " + user.getLastName();

        Log.d("FallMonitor", "📧 SOS Email Content:\n" + message);

        new Thread(() -> {
            try {
                Log.d("FallMonitor", "📧 Attempting to send SOS email...");
                GmailSender.sendEmail(
                        BuildConfig.GMAIL_EMAIL,
                        BuildConfig.GMAIL_APP_PASSWORD,
                        "safetyboostdynamicshelion@gmail.com",
                        subject,
                        message
                );
                Log.d("FallMonitor", "✅ SOS email sent successfully");
                runOnUiThread(() -> Toast.makeText(MainActivity.this, "🚨 Fall Detected & SOS Email Sent", Toast.LENGTH_LONG).show());
            } catch (MessagingException e) {
                Log.e("FallMonitor", "❌ Failed to send SOS email: " + e.getMessage());
                runOnUiThread(() -> Toast.makeText(MainActivity.this, "Error sending SOS: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (fallCheckHandler != null && fallCheckRunnable != null) {
            fallCheckHandler.removeCallbacks(fallCheckRunnable);
        }
    }
}

