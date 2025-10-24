package com.example.myapplication;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class FormActivity extends AppCompatActivity {

    private TextView textViewDiningType, textViewPrice;
    private EditText editTextDate, editTextTime, editTextGuests;
    private Button buttonConfirmBooking;
    private String diningType;
    private double diningPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        // Initialize UI elements
        textViewDiningType = findViewById(R.id.textViewDiningType);
        textViewPrice = findViewById(R.id.textViewPrice);
        editTextDate = findViewById(R.id.editTextDate);
        editTextTime = findViewById(R.id.editTextTime);
        editTextGuests = findViewById(R.id.editTextGuests);
        buttonConfirmBooking = findViewById(R.id.buttonConfirmBooking);

        // Get selected dining details from Intent
        diningType = getIntent().getStringExtra("diningType"); // This should match the key from RestaurantActivity
        diningPrice = getIntent().getDoubleExtra("diningPrice", 0.0);

        // Check if diningType is not null and update the UI
        if (diningType != null) {
            textViewDiningType.setText(diningType);  // Display dining type in the TextView
        } else {
            textViewDiningType.setText("Dining Type Unavailable");
        }

        textViewPrice.setText("$" + diningPrice);

        // Date Picker Dialog
        editTextDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            new DatePickerDialog(FormActivity.this, (view, year, month, dayOfMonth) ->
                    editTextDate.setText(dayOfMonth + "/" + (month + 1) + "/" + year),
                    calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        // Time Picker Dialog
        editTextTime.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            new TimePickerDialog(FormActivity.this, (view, hourOfDay, minute) ->
                    editTextTime.setText(hourOfDay + ":" + (minute < 10 ? "0" + minute : minute)),
                    calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
        });

        // Confirm Booking Button
        buttonConfirmBooking.setOnClickListener(v -> saveBookingToDatabase());
    }

    // Save Booking to SQLite
    private void saveBookingToDatabase() {
        String date = editTextDate.getText().toString();
        String time = editTextTime.getText().toString();
        String guests = editTextGuests.getText().toString();

        if (date.isEmpty() || time.isEmpty() || guests.isEmpty()) {
            Toast.makeText(this, "Please fill all details!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Insert into SQLite Database
        Database dbHelper = new Database(this);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("service_name", diningType);  // Save dining type to database
        values.put("price", diningPrice);  // Save price to database
        values.put("date", date);
        values.put("time", time);
        values.put("guests", guests);

        long newRowId = db.insert("bookings", null, values);

        if (newRowId == 1) {
            // If insertion fails, log an error message
            Toast.makeText(this, "Booking Failed. Try Again.", Toast.LENGTH_SHORT).show();
            Log.e("Database", "Booking insertion failed. Dining Type: " + diningType + ", Price: " + diningPrice);
        } else {
            Toast.makeText(this, "Booking Confirmed!", Toast.LENGTH_LONG).show();
            // Navigate to Booking Success Page
            Intent intent = new Intent(FormActivity.this, BookingSuccessActivity.class);
            startActivity(intent);
            finish();  // Close FormActivity to prevent the user from returning to the form page
        }
        db.close();
    }


}
