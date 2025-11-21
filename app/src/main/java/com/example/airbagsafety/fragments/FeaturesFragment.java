package com.example.airbagsafety.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.airbagsafety.R;

public class FeaturesFragment extends Fragment {

    public FeaturesFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_features, container, false);

        Button emergencyBtn = view.findViewById(R.id.emergencyContactsButton);
        Button tripsBtn = view.findViewById(R.id.previousTripsButton);
        Button fallEventsBtn = view.findViewById(R.id.fallEventsButton);
        Button sosBtn = view.findViewById(R.id.sosButton);

        emergencyBtn.setOnClickListener(v ->
                loadInnerFragment(new EmergencyContactsFragment()));

        tripsBtn.setOnClickListener(v ->
                loadInnerFragment(new PreviousTripsFragment()));

        fallEventsBtn.setOnClickListener(v ->
                loadInnerFragment(new FallEventsFragment()));

        sosBtn.setOnClickListener(v ->
                loadInnerFragment(new HelpSOSFragment()));

        return view;
    }

    private void loadInnerFragment(Fragment fragment) {
        FragmentTransaction transaction = requireActivity()
                .getSupportFragmentManager()
                .beginTransaction();
        transaction.replace(R.id.featuresInnerContent, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}
