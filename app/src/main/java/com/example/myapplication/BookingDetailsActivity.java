package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;
import java.util.Set;

public class BookingDetailsActivity extends AppCompatActivity {

    private TextView customerNameText, customerPhoneText, bookedRoomNameText, roomCountText, totalPriceText, checkInText, checkOutText;
    private Button bookButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_details);

        // Initialize UI elements
        customerNameText = findViewById(R.id.customerNameText);
        customerPhoneText = findViewById(R.id.customerPhoneText);
        bookedRoomNameText = findViewById(R.id.bookedRoomNameText);
        roomCountText = findViewById(R.id.roomCountText);
        totalPriceText = findViewById(R.id.totalPriceText);
        checkInText = findViewById(R.id.checkInText);
        checkOutText = findViewById(R.id.checkOutText);
        bookButton = findViewById(R.id.bookButton);

        // Retrieve data from Intent
        Intent intent = getIntent();
        if (intent != null) {
            String customerName = intent.getStringExtra("customerName");
            String customerPhone = intent.getStringExtra("customerPhone");
            String roomName = intent.getStringExtra("roomName");
            int roomCount = intent.getIntExtra("roomCount", 1);
            int totalPrice = intent.getIntExtra("totalPrice", 0);
            String checkInDate = intent.getStringExtra("checkInDate");
            String checkOutDate = intent.getStringExtra("checkOutDate");

            // Set data to TextViews
            customerNameText.setText("Name: " + customerName);
            customerPhoneText.setText("Phone: " + customerPhone);
            bookedRoomNameText.setText("Room: " + roomName);
            roomCountText.setText("Room Count: " + roomCount);
            totalPriceText.setText("Total Price: $" + totalPrice);
            checkInText.setText("Check-in: " + checkInDate);
            checkOutText.setText("Check-out: " + checkOutDate);
        }

        // Book button functionality
        bookButton.setOnClickListener(v -> {
            Toast.makeText(BookingDetailsActivity.this, "Booking Confirmed!", Toast.LENGTH_SHORT).show();

            // Save booking details in SharedPreferences for BookingHistoryActivity
            saveBookingDetails();

            // Create intent to go to BookingSuccessActivity
            Intent successIntent = new Intent(BookingDetailsActivity.this, BookingSuccessActivity.class);
            startActivity(successIntent);

            // Close the current activity
            finish();
        });
    }

    private void saveBookingDetails() {
        SharedPreferences sharedPreferences = getSharedPreferences("BookingHistory", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Retrieve existing bookings
        Set<String> bookingSet = sharedPreferences.getStringSet("bookings", new HashSet<>());

        // Add new booking
        String newBooking = customerNameText.getText().toString() + "|" +
                bookedRoomNameText.getText().toString() + "|" +
                roomCountText.getText().toString() + "|" +
                totalPriceText.getText().toString() + "|" +
                checkInText.getText().toString() + "|" +
                checkOutText.getText().toString();

        bookingSet.add(newBooking);
        editor.putStringSet("bookings", bookingSet);
        editor.apply();
    }
}
