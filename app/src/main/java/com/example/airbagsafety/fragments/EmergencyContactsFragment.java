package com.example.airbagsafety.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airbagsafety.R;
import com.example.airbagsafety.adapters.EmergencyContactsAdapter;
import com.example.airbagsafety.models.EmergencyContacts;
import com.example.airbagsafety.network.ApiClient;
import com.example.airbagsafety.network.ApiService;
import com.example.airbagsafety.utils.SharedPrefsManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EmergencyContactsFragment extends Fragment {

    private RecyclerView recyclerView;
    private Button addContactButton;
    private EmergencyContactsAdapter adapter;
    private ApiService apiService;
    private SharedPrefsManager sharedPrefs;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_emergency_contacts, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        addContactButton = view.findViewById(R.id.addContactButton);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new EmergencyContactsAdapter();
        recyclerView.setAdapter(adapter);

        apiService = ApiClient.getClient().create(ApiService.class);
        sharedPrefs = new SharedPrefsManager(requireContext());

        loadContacts();
        addContactButton.setOnClickListener(v -> showAddContactDialog());

        return view;
    }

    // Fetch the emergency contacts for the logged-in user
    private void loadContacts() {
        int userId = sharedPrefs.getUserId();
        if (userId == -1) {
            Toast.makeText(getContext(), "User not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        apiService.getEmergencyContacts(userId).enqueue(new Callback<List<EmergencyContacts>>() {
            @Override
            public void onResponse(Call<List<EmergencyContacts>> call, Response<List<EmergencyContacts>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setContacts(response.body());
                } else {
                    Toast.makeText(getContext(), "No emergency contacts found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<EmergencyContacts>> call, Throwable t) {
                Toast.makeText(getContext(), "Failed to load contacts", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Show a dialog for adding a new contact
    private void showAddContactDialog() {
        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final EditText firstNameInput = new EditText(getContext());
        firstNameInput.setHint("First Name");
        layout.addView(firstNameInput);

        final EditText lastNameInput = new EditText(getContext());
        lastNameInput.setHint("Last Name");
        layout.addView(lastNameInput);

        final EditText phoneInput = new EditText(getContext());
        phoneInput.setHint("Phone Number");
        phoneInput.setInputType(InputType.TYPE_CLASS_PHONE);
        layout.addView(phoneInput);

        final EditText relationshipInput = new EditText(getContext());
        relationshipInput.setHint("Relationship");
        layout.addView(relationshipInput);

        new AlertDialog.Builder(getContext())
                .setTitle("Add Emergency Contact")
                .setView(layout)
                .setPositiveButton("Add", (dialog, which) -> {
                    String firstName = firstNameInput.getText().toString().trim();
                    String lastName = lastNameInput.getText().toString().trim();
                    String phone = phoneInput.getText().toString().trim();
                    String relation = relationshipInput.getText().toString().trim();

                    int userId = sharedPrefs.getUserId(); // Get logged-in user ID

                    if (!firstName.isEmpty() && !lastName.isEmpty() && !phone.isEmpty() && !relation.isEmpty() && userId != -1) {
                        apiService.addEmergencyContact(phone, userId, firstName, lastName, relation)
                                .enqueue(new Callback<Void>() {
                                    @Override
                                    public void onResponse(Call<Void> call, Response<Void> response) {
                                        if (response.isSuccessful()) {
                                            Toast.makeText(getContext(), "Contact added successfully", Toast.LENGTH_SHORT).show();
                                            loadContacts(); // reload list after adding
                                        } else {
                                            Toast.makeText(getContext(), "Failed to add contact", Toast.LENGTH_SHORT).show();
                                        }
                                    }

                                    @Override
                                    public void onFailure(Call<Void> call, Throwable t) {
                                        Toast.makeText(getContext(), "Network error", Toast.LENGTH_SHORT).show();
                                    }
                                });
                    } else {
                        Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
