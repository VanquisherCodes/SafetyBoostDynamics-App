package com.example.airbagsafety.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.airbagsafety.R;
import com.example.airbagsafety.models.FallEvent;
import java.util.ArrayList;
import java.util.List;

public class FallEventsAdapter extends RecyclerView.Adapter<FallEventsAdapter.FallEventViewHolder> {
    private List<FallEvent> fallEvents = new ArrayList<>();

    @NonNull
    @Override
    public FallEventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_fall_event, parent, false);
        return new FallEventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FallEventViewHolder holder, int position) {
        FallEvent event = fallEvents.get(position);
        holder.dateText.setText("Fall detected at " + event.getTimestamp());
    }

    @Override
    public int getItemCount() {
        return fallEvents.size();
    }

    public void setFallEvents(List<FallEvent> events) {
        this.fallEvents = events;
        notifyDataSetChanged();
    }

    static class FallEventViewHolder extends RecyclerView.ViewHolder {
        TextView dateText;

        FallEventViewHolder(View itemView) {
            super(itemView);
            dateText = itemView.findViewById(R.id.dateText);
        }
    }
}
