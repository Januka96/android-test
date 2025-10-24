package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class BookingActivity extends AppCompatActivity {

    private EditText customerName, customerPhone, checkInText, checkOutText;
    private TextView bookedRoomName, bookedRoomPrice, roomCountText;
    private FloatingActionButton btnIncrease, btnDecrease;
    private Button confirmBookingButton;
    private int roomCount = 1; // Default room count
    private Calendar checkInCalendar, checkOutCalendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        // Initialize UI elements
        customerName = findViewById(R.id.customerName);
        customerPhone = findViewById(R.id.customerPhone);
        bookedRoomName = findViewById(R.id.bookedRoomName);
        bookedRoomPrice = findViewById(R.id.bookedRoomPrice);
        roomCountText = findViewById(R.id.roomCount);
        checkInText = findViewById(R.id.checkInDate);
        checkOutText = findViewById(R.id.checkOutDate);
        btnIncrease = findViewById(R.id.increaseRoom);
        btnDecrease = findViewById(R.id.decreaseRoom);
        confirmBookingButton = findViewById(R.id.confirmBookingButton);

        // Initialize Calendar instances
        checkInCalendar = Calendar.getInstance();
        checkOutCalendar = Calendar.getInstance();

        // Get data from RoomBookingActivity
        Intent roomIntent = getIntent();
        if (roomIntent != null) {
            bookedRoomName.setText(roomIntent.getStringExtra("roomName"));
            bookedRoomPrice.setText(roomIntent.getStringExtra("roomPrice"));
        }

        // Set default room count
        roomCountText.setText(String.valueOf(roomCount));

        // Increase room count
        btnIncrease.setOnClickListener(v -> {
            roomCount++;
            roomCountText.setText(String.valueOf(roomCount));
        });

        // Decrease room count (minimum 1)
        btnDecrease.setOnClickListener(v -> {
            if (roomCount > 1) {
                roomCount--;
                roomCountText.setText(String.valueOf(roomCount));
            }
        });

        // Set up DatePickerDialog for Check-in Date
        checkInText.setOnClickListener(v -> {
            DatePickerDialog datePicker = new DatePickerDialog(
                    BookingActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        checkInCalendar.set(year, month, dayOfMonth);
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                        checkInText.setText(sdf.format(checkInCalendar.getTime()));
                    },
                    checkInCalendar.get(Calendar.YEAR),
                    checkInCalendar.get(Calendar.MONTH),
                    checkInCalendar.get(Calendar.DAY_OF_MONTH)
            );
            datePicker.show();
        });

        // Set up DatePickerDialog for Check-out Date
        checkOutText.setOnClickListener(v -> {
            DatePickerDialog datePicker = new DatePickerDialog(
                    BookingActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        checkOutCalendar.set(year, month, dayOfMonth);
                        if (checkOutCalendar.after(checkInCalendar)) { // Ensure checkout is after check-in
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                            checkOutText.setText(sdf.format(checkOutCalendar.getTime()));
                        } else {
                            Toast.makeText(BookingActivity.this, "Check-out date must be after check-in!", Toast.LENGTH_SHORT).show();
                        }
                    },
                    checkOutCalendar.get(Calendar.YEAR),
                    checkOutCalendar.get(Calendar.MONTH),
                    checkOutCalendar.get(Calendar.DAY_OF_MONTH)
            );
            datePicker.show();
        });

        // Confirm Booking
        confirmBookingButton.setOnClickListener(v -> {
            String name = customerName.getText().toString().trim();
            String phone = customerPhone.getText().toString().trim();
            String checkInDate = checkInText.getText().toString().trim();
            String checkOutDate = checkOutText.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || checkInDate.isEmpty() || checkOutDate.isEmpty()) {
                Toast.makeText(BookingActivity.this, "Please fill in all details!", Toast.LENGTH_SHORT).show();
            } else {
                // Get room details
                String roomName = bookedRoomName.getText().toString();
                String roomPriceText = bookedRoomPrice.getText().toString();
                int roomPrice = Integer.parseInt(roomPriceText.replaceAll("[^0-9]", "")); // Extract price

                // Calculate the number of days between check-in and check-out
                int totalDays = calculateDaysBetween(checkInDate, checkOutDate);

                // Calculate total price (roomCount * roomPrice * totalDays)
                int totalPrice = roomPrice * roomCount * totalDays;

                // Pass data to BookingDetailsActivity
                Intent bookingIntent = new Intent(BookingActivity.this, BookingDetailsActivity.class);
                bookingIntent.putExtra("customerName", name);
                bookingIntent.putExtra("customerPhone", phone);
                bookingIntent.putExtra("roomName", roomName);
                bookingIntent.putExtra("roomCount", roomCount);
                bookingIntent.putExtra("totalPrice", totalPrice);
                bookingIntent.putExtra("checkInDate", checkInDate);
                bookingIntent.putExtra("checkOutDate", checkOutDate);
                startActivity(bookingIntent);
            }
        });
    }

    // Method to calculate the number of days between check-in and check-out dates
    private int calculateDaysBetween(String checkIn, String checkOut) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);

        try {
            Date startDate = sdf.parse(checkIn);
            Date endDate = sdf.parse(checkOut);

            long diffInMillis = endDate.getTime() - startDate.getTime();
            return (int) (diffInMillis / (1000 * 60 * 60 * 24)); // Convert milliseconds to days

        } catch (ParseException e) {
            e.printStackTrace();
            return 0; // Return 0 if there is an error
        }
    }
}
