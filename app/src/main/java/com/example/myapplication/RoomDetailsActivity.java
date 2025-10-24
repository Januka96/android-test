package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class RoomDetailsActivity extends AppCompatActivity {

    private ImageView roomImage;
    private TextView roomName, roomType, roomPrice, roomDescription, roomAmenities;
    private Button bookNowButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_details);

        // Initialize UI elements
        roomImage = findViewById(R.id.roomImage);
        roomName = findViewById(R.id.roomName);
        roomType = findViewById(R.id.roomType);
        roomPrice = findViewById(R.id.roomPrice);
        roomDescription = findViewById(R.id.roomDescription);
        roomAmenities = findViewById(R.id.roomAmenities);
        bookNowButton = findViewById(R.id.bookNowButton);

        // Get room data from Intent
        Intent intent = getIntent();
        if (intent != null) {
            int imageResource = intent.getIntExtra("imageResource", 0); // FIX: Using getIntExtra for drawable resource
            String name = intent.getStringExtra("roomName");
            String type = intent.getStringExtra("roomType");
            int price = intent.getIntExtra("roomPrice", 0); // FIX: Using getIntExtra for int value
            String description = intent.getStringExtra("description");
            String amenities = intent.getStringExtra("amenities");

            // Debugging Log
            Log.d("RoomDetailsActivity", "Image Resource: " + imageResource);
            Log.d("RoomDetailsActivity", "Room Name: " + name);
            Log.d("RoomDetailsActivity", "Room Type: " + type);
            Log.d("RoomDetailsActivity", "Price: $" + price);
            Log.d("RoomDetailsActivity", "Description: " + description);
            Log.d("RoomDetailsActivity", "Amenities: " + amenities);

            // Set room details
            if (imageResource != 0) {
                roomImage.setImageResource(imageResource); // FIX: Using setImageResource for local drawable
            }
            roomName.setText(name);
            roomType.setText("Type: " + type);
            roomPrice.setText("Price: $" + price + " per night");
            roomDescription.setText("Description: " + description);
            roomAmenities.setText("Amenities: " + amenities);
        }

        // Handle Book Now button click
        bookNowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open booking confirmation activity
                Intent bookingIntent = new Intent(RoomDetailsActivity.this, BookingActivity.class);
                bookingIntent.putExtra("roomName", roomName.getText().toString());
                bookingIntent.putExtra("roomPrice", roomPrice.getText().toString());
                startActivity(bookingIntent);
            }
        });
    }
}
