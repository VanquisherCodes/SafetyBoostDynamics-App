package com.example.airbagsafety.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airbagsafety.R;
import com.example.airbagsafety.adapters.PastTripsAdapter;
import com.example.airbagsafety.models.PastTrip;
import com.example.airbagsafety.utils.SharedPrefsManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Path;

public class PastTripsFragment extends Fragment implements PastTripsAdapter.OnTripClickListener {

    private RecyclerView recyclerView;
    private Button showPastTripsButton;
    private PastTripsAdapter adapter;
    private SharedPrefsManager prefs;
    private ApiService apiService;

    private static final String BASE_URL = "https://studev.groept.be/api/a24ib2team104/";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_past_trips, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        prefs = new SharedPrefsManager(requireContext());

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new PastTripsAdapter(this);
        recyclerView.setAdapter(adapter);

        showPastTripsButton = view.findViewById(R.id.showPastTripsButton);
        showPastTripsButton.setOnClickListener(v -> loadPastTrips());

        // Setup Retrofit
        Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();
        apiService = retrofit.create(ApiService.class);
    }

    private void loadPastTrips() {
        int userId = prefs.getUserId();
        if (userId == -1) {
            Toast.makeText(requireContext(), "User not logged in!", Toast.LENGTH_SHORT).show();
            return;
        }

        apiService.getPreviousTrips(userId).enqueue(new Callback<List<PastTrip>>() {
            @Override
            public void onResponse(@NonNull Call<List<PastTrip>> call, @NonNull Response<List<PastTrip>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setTrips(response.body());
                } else {
                    Toast.makeText(requireContext(), "Failed to load trips", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<PastTrip>> call, @NonNull Throwable t) {
                Toast.makeText(requireContext(), "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onTripClick(PastTrip trip) {
        Toast.makeText(requireContext(), "Trip clicked: " + trip.getId(), Toast.LENGTH_SHORT).show();
    }

    public interface ApiService {
        @GET("trips/{id}")
        Call<List<PastTrip>> getPreviousTrips(@Path("id") int userId);
    }
}
