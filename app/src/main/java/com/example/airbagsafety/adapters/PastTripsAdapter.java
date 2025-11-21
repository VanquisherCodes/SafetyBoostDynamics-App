package com.example.airbagsafety.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airbagsafety.R;
import com.example.airbagsafety.models.PastTrip;
import com.example.airbagsafety.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class PastTripsAdapter extends RecyclerView.Adapter<PastTripsAdapter.TripViewHolder> {
    private List<PastTrip> trips = new ArrayList<>();
    private OnTripClickListener listener;

    public interface OnTripClickListener {
        void onTripClick(PastTrip trip);
    }

    public PastTripsAdapter(OnTripClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_past_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        PastTrip trip = trips.get(position);
        holder.bind(trip);
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    public void setTrips(List<PastTrip> trips) {
        this.trips = trips;
        notifyDataSetChanged();
    }

    class TripViewHolder extends RecyclerView.ViewHolder {
        private final TextView dateText;
        private final TextView timeText;
        private final TextView distanceText;
        private final TextView durationText;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            dateText = itemView.findViewById(R.id.dateText);
            timeText = itemView.findViewById(R.id.timeText);
            distanceText = itemView.findViewById(R.id.distanceText);
            durationText = itemView.findViewById(R.id.durationText);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onTripClick(trips.get(position));
                }
            });
        }

        public void bind(PastTrip trip) {
            dateText.setText(DateUtils.formatDate(trip.getStartTime()));
            timeText.setText(DateUtils.formatTime(trip.getStartTime()));
            distanceText.setText(String.format("%.1f km", trip.getDistance()));
            durationText.setText(DateUtils.formatDuration(trip.getDuration()));
        }
    }
} 