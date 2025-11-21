package com.example.airbagsafety.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airbagsafety.R;
import com.example.airbagsafety.models.Trip;

import java.util.List;

public class PreviousTripAdapter extends RecyclerView.Adapter<PreviousTripAdapter.ViewHolder> {

    private final List<Trip> tripList;

    public PreviousTripAdapter(List<Trip> tripList) {
        this.tripList = tripList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Trip trip = tripList.get(position);
        
        // Set date directly since it's already formatted
        holder.dateText.setText(trip.getDate());
        
        // Format duration
        String formattedDuration = String.format("%.1f mins", trip.getDuration());
        holder.durationText.setText(formattedDuration);
        
        // Format distance
        String formattedDistance = String.format("%.1f km", trip.getDistance());
        holder.distanceText.setText(formattedDistance);
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView dateText;
        final TextView durationText;
        final TextView distanceText;

        ViewHolder(View itemView) {
            super(itemView);
            dateText = itemView.findViewById(R.id.tripDateText);
            durationText = itemView.findViewById(R.id.tripDurationText);
            distanceText = itemView.findViewById(R.id.tripDistanceText);
        }
    }
}
