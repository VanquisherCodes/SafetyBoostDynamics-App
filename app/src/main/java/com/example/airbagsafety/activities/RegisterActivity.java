package com.example.airbagsafety.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.airbagsafety.R;
import com.example.airbagsafety.network.ApiClient;
import com.example.airbagsafety.network.ApiService;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    private EditText firstName, lastName, birthDate, bloodType, height, weight, homeAddress,
            phoneNumber, medicalIllnesses, password, userEmail;
    private TextView warningText;
    private Button registerButton;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize views
        firstName = findViewById(R.id.firstName);
        lastName = findViewById(R.id.lastName);
        birthDate = findViewById(R.id.birthDate);
        bloodType = findViewById(R.id.bloodType);
        height = findViewById(R.id.height);
        weight = findViewById(R.id.weight);
        homeAddress = findViewById(R.id.homeAddress);
        phoneNumber = findViewById(R.id.phoneNumber);
        medicalIllnesses = findViewById(R.id.medicalIllnesses);
        password = findViewById(R.id.password);
        userEmail = findViewById(R.id.userEmail);
        registerButton = findViewById(R.id.registerButton);
        warningText = findViewById(R.id.warningText);

        warningText.setText("⚠️ Please do NOT use spaces in any field");
        warningText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null)
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        apiService = ApiClient.getClient().create(ApiService.class);

        registerButton.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String fName = firstName.getText().toString().trim();
        String lName = lastName.getText().toString().trim();
        String bDate = birthDate.getText().toString().trim();
        String bType = bloodType.getText().toString().trim();
        String h = height.getText().toString().trim();
        String w = weight.getText().toString().trim();
        String address = homeAddress.getText().toString().trim();
        String phone = phoneNumber.getText().toString().trim();
        String illness = medicalIllnesses.getText().toString().trim();
        String pass = password.getText().toString().trim();
        String email = userEmail.getText().toString().trim();

        if (fName.isEmpty() || lName.isEmpty() || bDate.isEmpty() || bType.isEmpty() || pass.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (containsSpace(fName, lName, bDate, bType, h, w, address, phone, illness, pass, email)) {
            Toast.makeText(this, "Fields must not contain spaces!", Toast.LENGTH_LONG).show();
            return;
        }

        String heightVal = h.isEmpty() ? "0" : h;
        String weightVal = w.isEmpty() ? "0" : w;

        apiService.registerWithUrl(
                fName, lName, phone, address, illness, bType, weightVal, heightVal, bDate, pass, email
        ).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterActivity.this, "🎉 Registration Successful!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "Registration Failed!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toast.makeText(RegisterActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
                t.printStackTrace();
            }
        });
    }

    private boolean containsSpace(String... fields) {
        for (String field : fields) {
            if (field.contains(" ")) return true;
        }
        return false;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
