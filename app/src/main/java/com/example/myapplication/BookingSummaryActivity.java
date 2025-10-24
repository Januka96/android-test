package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookingSummaryActivity extends AppCompatActivity {

    private TextView tvSummaryServiceName, tvSummaryServicePrice, tvSummaryServiceTime;
    private Button btnConfirmBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_summary);

        // Initialize UI elements
        tvSummaryServiceName = findViewById(R.id.tvSummaryServiceName);
        tvSummaryServicePrice = findViewById(R.id.tvSummaryServicePrice);
        tvSummaryServiceTime = findViewById(R.id.tvSummaryServiceTime);
        btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        // Retrieve data from Intent
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("serviceName")) {
            String serviceName = intent.getStringExtra("serviceName");
            String servicePrice = intent.getStringExtra("servicePrice");
            String serviceTime = intent.getStringExtra("serviceTime");

            // Set data to UI elements
            tvSummaryServiceName.setText(serviceName);
            tvSummaryServicePrice.setText(servicePrice);
            tvSummaryServiceTime.setText(serviceTime);
        } else {
            Toast.makeText(this, "No booking details found!", Toast.LENGTH_LONG).show();
        }

        // Confirm Booking
        btnConfirmBooking.setOnClickListener(v -> {
            // Display a booking success message
            showBookingSuccess();
        });
    }

    private void showBookingSuccess() {
        // Display success message in a Toast
        Toast.makeText(this, "Booking Confirmed!", Toast.LENGTH_SHORT).show();

        // Alternatively, you could use a Snackbar or update the TextView here
        // Snackbar.make(findViewById(android.R.id.content), "Booking Confirmed!", Snackbar.LENGTH_LONG).show();

        // Optionally, you can finish the activity or navigate elsewhere
        finish();  // Close the BookingSummaryActivity after confirmation
    }
}
