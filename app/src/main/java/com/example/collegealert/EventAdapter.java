package com.example.collegealert;

import android.view.LayoutInflater;

import android.view.View;

import android.view.ViewGroup;

import android.widget.TextView;

import androidx.annotation.NonNull;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private final List<Event> events;

    public EventAdapter(List<Event> events) {

        this.events = events;

    }

    @NonNull

    @Override

    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_event, parent, false);

        return new EventViewHolder(view);

    }

    @Override

    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {

        Event event = events.get(position);

        holder.title.setText(event.getTitle());

        holder.description.setText(event.getDescription());

        holder.date.setText(event.getDate());

        holder.type.setText(event.getType());

    }

    @Override

    public int getItemCount() {

        return events.size();

    }

    static class EventViewHolder extends RecyclerView.ViewHolder {

        final TextView title;

        final TextView description;

        final TextView date;

        final TextView type;

        public EventViewHolder(@NonNull View itemView) {

            super(itemView);

            title = itemView.findViewById(R.id.textTitle);

            description = itemView.findViewById(R.id.textDescription);

            date = itemView.findViewById(R.id.textDate);

            type = itemView.findViewById(R.id.textType);

        }

    }

}