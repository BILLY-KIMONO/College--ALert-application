package com.example.collegealert;

import android.os.Bundle;

import android.view.View;

import android.widget.ProgressBar;

import android.widget.TextView;

import android.widget.Toast;

import androidx.annotation.NonNull;

import androidx.appcompat.app.AppCompatActivity;

import androidx.recyclerview.widget.LinearLayoutManager;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;

import com.google.firebase.database.DatabaseError;

import com.google.firebase.database.DatabaseReference;

import com.google.firebase.database.FirebaseDatabase;

import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EventAdapter adapter;

    private List<Event> eventList;

    private ProgressBar progressBar;

    private TextView emptyText;

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerEvents);

        progressBar = findViewById(R.id.progressBar);

        emptyText = findViewById(R.id.textEmpty);

        eventList = new ArrayList<>();

        adapter = new EventAdapter(eventList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.setAdapter(adapter);

        loadEventsFromFirebase();

    }

    private void loadEventsFromFirebase() {

        progressBar.setVisibility(View.VISIBLE);

        DatabaseReference eventsRef = FirebaseDatabase.getInstance().getReference("events");

        eventsRef.addValueEventListener(new ValueEventListener() {

            @Override

            public void onDataChange(@NonNull DataSnapshot snapshot) {

                progressBar.setVisibility(View.GONE);

                eventList.clear();

                for (DataSnapshot child : snapshot.getChildren()) {

                    Event event = child.getValue(Event.class);

                    if (event != null) {

                        eventList.add(event);

                    }

                }

                adapter.notifyDataSetChanged();

                updateEmptyState();

            }

            @Override

            public void onCancelled(@NonNull DatabaseError error) {

                progressBar.setVisibility(View.GONE);

                Toast.makeText(MainActivity.this, "Unable to load events: " + error.getMessage(), Toast.LENGTH_LONG).show();

                updateEmptyState();

            }

        });

    }

    private void updateEmptyState() {

        emptyText.setVisibility(eventList.isEmpty() ? View.VISIBLE : View.GONE);

    }

}