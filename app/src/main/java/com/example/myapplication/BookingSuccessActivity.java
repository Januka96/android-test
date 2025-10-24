package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BookingSuccessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_success);

        TextView tvSuccessMessage = findViewById(R.id.tvSuccessMessage);
        Button btnHome = findViewById(R.id.btnHome);

        tvSuccessMessage.setText("Your booking has been successfully confirmed !!");

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(BookingSuccessActivity.this, Homepage.class);
            startActivity(intent);
            finish();
        });
    }
}
