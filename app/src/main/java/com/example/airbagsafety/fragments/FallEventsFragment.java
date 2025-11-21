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
import com.example.airbagsafety.adapters.FallEventsAdapter;
import com.example.airbagsafety.models.FallEvent;
import com.example.airbagsafety.network.ApiClient;
import com.example.airbagsafety.network.ApiService;
import com.example.airbagsafety.utils.SharedPrefsManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FallEventsFragment extends Fragment {

    private RecyclerView recyclerView;
    private FallEventsAdapter adapter;

    public FallEventsFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fall_events, container, false);

        recyclerView = view.findViewById(R.id.fallEventsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new FallEventsAdapter();
        recyclerView.setAdapter(adapter);

        fetchFallEvents();

        return view;
    }

    private void fetchFallEvents() {
        int userId = new SharedPrefsManager(requireContext()).getUserId();

        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        apiService.getFallEvents(userId).enqueue(new Callback<>() {  // ⬅️ Replaced List<FallEvent> with <>
            @Override
            public void onResponse(@NonNull Call<List<FallEvent>> call, @NonNull Response<List<FallEvent>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setFallEvents(response.body());
                } else {
                    Toast.makeText(getContext(), "No fall events found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<FallEvent>> call, @NonNull Throwable t) {
                Toast.makeText(getContext(), "Failed to fetch fall events", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
