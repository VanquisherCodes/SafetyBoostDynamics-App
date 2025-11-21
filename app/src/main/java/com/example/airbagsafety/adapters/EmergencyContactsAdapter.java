package com.example.airbagsafety.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airbagsafety.R;
import com.example.airbagsafety.models.EmergencyContacts;

import java.util.ArrayList;
import java.util.List;

public class EmergencyContactsAdapter extends RecyclerView.Adapter<EmergencyContactsAdapter.ViewHolder> {

    private List<EmergencyContacts> contactList = new ArrayList<>();

    public void setContacts(List<EmergencyContacts> contacts) {
        this.contactList = contacts;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, phone, relation;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.contactNameText);
            phone = itemView.findViewById(R.id.contactPhoneText);
            relation = itemView.findViewById(R.id.contactRelationText);
        }
    }

    @NonNull
    @Override
    public EmergencyContactsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_emergency_contact, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmergencyContactsAdapter.ViewHolder holder, int position) {
        EmergencyContacts contact = contactList.get(position);
        holder.name.setText("Name: " + contact.getName());
        holder.phone.setText("Phone: " + contact.getPhoneNumber());
        holder.relation.setText("Relation: " + contact.getRelationship());
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }
}
