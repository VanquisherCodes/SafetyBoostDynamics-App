package com.example.airbagsafety.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.airbagsafety.R;
import com.example.airbagsafety.models.User;
import com.example.airbagsafety.network.ApiClient;
import com.example.airbagsafety.network.ApiService;
import com.example.airbagsafety.utils.SharedPrefsManager;
import com.example.airbagsafety.utils.UserSession;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText userEmail, password;
    private Button loginButton, registerButton;
    private SharedPrefsManager prefs;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        userEmail = findViewById(R.id.userEmail);
        password = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.registerButton);

        prefs = new SharedPrefsManager(this);
        apiService = ApiClient.getClient().create(ApiService.class);

        // Check if user is already logged in
        if (prefs.getUserId() != -1 && !prefs.getFirstName().isEmpty()) {
            // Initialize UserSession with stored data
            UserSession.init(prefs);
            User user = UserSession.getUser();

            if (user != null && user.getFirstName() != null) {
                // User is already logged in, redirect to MainActivity
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                return;
            }
        }

        loginButton.setOnClickListener(v -> loginUser());
        registerButton.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void loginUser() {
        String email = userEmail.getText().toString().trim();
        String pass = password.getText().toString().trim();

        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        apiService.loginWithUrl(email, pass).enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    User user = response.body().get(0);

                    UserSession.setUser(user);
                    prefs.saveUserId(user.getUserId());
                    prefs.saveUserEmail(user.getUserEmail());
                    prefs.saveFullUserDetails(
                            user.getFirstName(),
                            user.getLastName(),
                            user.getPhoneNumber(),
                            user.getMedicalIllnesses(),
                            user.getBloodType(),
                            String.valueOf(user.getHeight()),
                            String.valueOf(user.getWeight()),
                            user.getBirthDate(),
                            user.getHomeAddress()
                    );

                    Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                Toast.makeText(LoginActivity.this, "Network Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

