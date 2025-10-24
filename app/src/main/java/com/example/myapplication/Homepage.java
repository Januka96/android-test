package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.List;

public class Homepage extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ServiceAdapter serviceAdapter;
    private List<Service> serviceList;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        recyclerView = findViewById(R.id.recycler_services);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Populate Service List
        serviceList = new ArrayList<>();
        serviceList.add(new Service("Room Booking", R.drawable.room));
        serviceList.add(new Service("Spa Services", R.drawable.spa));
        serviceList.add(new Service("Restaurant", R.drawable.dinning));
        serviceList.add(new Service("Local Attractions", R.drawable.beach));

        serviceAdapter = new ServiceAdapter(this, serviceList);
        recyclerView.setAdapter(serviceAdapter);

        // Bottom Navigation
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.nav_profile) {
                    startActivity(new Intent(Homepage.this, ProfileActivity.class));
                    return true;
                } else if (item.getItemId() == R.id.nav_history) {
                    startActivity(new Intent(Homepage.this, BookingHistoryActivity.class));
                    return true;
                } else if (item.getItemId() == R.id.nav_home) {
                    return true; // Stay on homepage
                }
                return false;
            }
        });
    }
}
