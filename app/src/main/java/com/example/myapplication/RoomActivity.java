package com.example.myapplication;



import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.RoomAdapter1;
import com.example.myapplication.RoomModel;

import java.util.ArrayList;
import java.util.List;

public class RoomActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private RoomAdapter1 roomAdapter;
    private List<RoomModel> roomList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room);

        recyclerView = findViewById(R.id.recycler_view_rooms);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        roomList = new ArrayList<>();
        roomList.add(new RoomModel(1, "Ocean View Suite", "Suite", 250.00, true, "Luxury suite with ocean views.", R.drawable.oceanviewsuite, "WiFi, Pool"));
        roomList.add(new RoomModel(2, "Deluxe Garden Room", "Deluxe", 180.00, true, "Relaxing garden view with premium amenities.", R.drawable.oceanview2, "WiFi, Pool, Gym"));

        roomAdapter = new RoomAdapter1(this, roomList);
        recyclerView.setAdapter(roomAdapter);
    }
}
