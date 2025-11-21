package com.example.airbagsafety.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airbagsafety.R;
import com.example.airbagsafety.adapters.PreviousTripAdapter;
import com.example.airbagsafety.models.Trip;
import com.example.airbagsafety.network.ApiClient;
import com.example.airbagsafety.network.ApiService;
import com.example.airbagsafety.utils.SharedPrefsManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PreviousTripsFragment extends Fragment {

    private RecyclerView recyclerView;
    private PreviousTripAdapter adapter;
    private ApiService apiService;
    private SharedPrefsManager prefs;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_previous_trips, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.tripRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        prefs = new SharedPrefsManager(requireContext());
        apiService = ApiClient.getClient().create(ApiService.class);

        // Load trips automatically
        loadUserTrips();
    }

    private void loadUserTrips() {
        int userId = prefs.getUserId();

        if (userId == -1) {
            Toast.makeText(requireContext(), "Please log in to view your trips", Toast.LENGTH_SHORT).show();
            return;
        }

        apiService.getPreviousTrips(userId).enqueue(new Callback<List<Trip>>() {
            @Override
            public void onResponse(@NonNull Call<List<Trip>> call, @NonNull Response<List<Trip>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isEmpty()) {
                        Toast.makeText(requireContext(), "No trips found", Toast.LENGTH_SHORT).show();
                    }
                    adapter = new PreviousTripAdapter(response.body());
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(requireContext(), "Failed to load trips", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Trip>> call, @NonNull Throwable t) {
                Toast.makeText(requireContext(), "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
