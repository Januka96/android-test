package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RestaurantActivity extends AppCompatActivity implements DiningAdapter.DiningOptionSelectedListener {

    private RecyclerView recyclerView;
    private List<DiningOption> diningOptions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant);

        recyclerView = findViewById(R.id.recyclerViewDining);

        // Initialize the dining options list
        diningOptions = new ArrayList<>();
        diningOptions.add(new DiningOption("Oceanfront Candlelight Dinner",
                "Romantic beachfront dinner with a gourmet 5-course meal.",
                R.drawable.ocean_dining, 100));
        diningOptions.add(new DiningOption("Luxury Buffet Experience",
                "An all-you-can-eat fine dining buffet with international delicacies.",
                R.drawable.buffet_dining, 150));
        diningOptions.add(new DiningOption("VIP Chef’s Table",
                "Exclusive dining with a personal chef preparing a custom menu.",
                R.drawable.chefs_table, 180));
        diningOptions.add(new DiningOption("Sunset Rooftop Dining",
                "Stunning rooftop view with a Mediterranean-themed dinner.",
                R.drawable.rooftop_dining, 100));

        // Set up the RecyclerView with DiningAdapter
        DiningAdapter adapter = new DiningAdapter(this, diningOptions, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onDiningOptionSelected(DiningOption diningOption) {
        // Handle the "Book Now" button click (e.g., navigate to the booking page)
        Intent intent = new Intent(RestaurantActivity.this, FormActivity.class);
        intent.putExtra("diningType", diningOption.getName()); // Change from diningName to diningType
        intent.putExtra("diningPrice", diningOption.getPrice());
        startActivity(intent);
    }
}
