package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BookingFormActivity extends AppCompatActivity {

    private TextView serviceTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_form);

        serviceTitle = findViewById(R.id.service_title);
        String serviceName = getIntent().getStringExtra("serviceName");
        serviceTitle.setText("Book " + serviceName);
    }
}
