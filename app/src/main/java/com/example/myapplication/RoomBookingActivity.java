package com.example.myapplication;

import android.content.Intent;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class RoomBookingActivity extends AppCompatActivity {

    private Spinner spinnerRoomType;
    private EditText etCheckInDate, etCheckOutDate;
    private Button btnSearchRooms;
    private RecyclerView rvRooms;
    private RoomAdapter roomAdapter;
    private List<Room> roomList;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_booking);

        // Initialize views

        etCheckInDate = findViewById(R.id.etCheckInDate);
        etCheckOutDate = findViewById(R.id.etCheckOutDate);
        btnSearchRooms = findViewById(R.id.btnSearchRooms);
        rvRooms = findViewById(R.id.rvRooms);

        // Initialize RecyclerView
        rvRooms.setLayoutManager(new LinearLayoutManager(this));
        roomList = new ArrayList<>();
        roomAdapter = new RoomAdapter(this, roomList);
        rvRooms.setAdapter(roomAdapter);

        // Set DatePickers for check-in and check-out dates
        etCheckInDate.setOnClickListener(v -> showDatePickerDialog(etCheckInDate));
        etCheckOutDate.setOnClickListener(v -> showDatePickerDialog(etCheckOutDate));

        // Handle Search Button Click
        btnSearchRooms.setOnClickListener(v -> searchAvailableRooms());
    }

    // Show Date Picker Dialog
    private void showDatePickerDialog(EditText editText) {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String selectedDate = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    editText.setText(selectedDate);
                }, year, month, day);
        datePickerDialog.show();
    }

    // Simulated room search logic
    private void searchAvailableRooms() {
        // Clear previous list
        roomList.clear();

        // Sample rooms (In real scenario, fetch from database)
        roomList.add(new Room("Deluxe Ocean View", "A stylish deluxe room with a stunning oceanfront view, private balcony, and modern interior", 250, R.drawable.deluxe, "Deluxe", "Free WiFi, Smart TV, Minibar, Private Balcony, Air Conditioning"));
        roomList.add(new Room("Beachfront Suite", "A luxurious suite right on the beach with direct beach access and a private jacuzzi", 500, R.drawable.beachfront, "Suite", "King-size Bed, Butler Service, Jacuzzi, Ocean View, Complimentary Breakfast"));
        roomList.add(new Room("Garden Villa", "A tranquil garden-facing villa with an outdoor shower and private patio, perfect for relaxation.", 400, R.drawable.villa, "Villa", "Private Garden, WiFi, Smart TV, Outdoor Shower, Lounge Area"));
        roomList.add(new Room("Penthouse Suite", "A high-end penthouse with a private infinity pool and breathtaking ocean views.", 1200, R.drawable.penthhouse, "Penthouse", "Private Pool, VIP Lounge Access, Personal Chef (on request), Rooftop Views, Luxury Bath"));

        // Notify adapter of changes
        roomAdapter.notifyDataSetChanged();
        Toast.makeText(this, "Showing available rooms", Toast.LENGTH_SHORT).show();
    }

    // Handle room selection and pass data to BookingDetailsActivity
    private void confirmBooking(Room room) {
        String checkInDate = etCheckInDate.getText().toString().trim();
        String checkOutDate = etCheckOutDate.getText().toString().trim();

        if (checkInDate.isEmpty() || checkOutDate.isEmpty()) {
            Toast.makeText(this, "Please select check-in and check-out dates", Toast.LENGTH_SHORT).show();
            return;
        }

        // Debugging: Check values before passing
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);

        // Create Intent to send data
        Intent bookingIntent = new Intent(RoomBookingActivity.this, BookingDetailsActivity.class);

        // Pass correct data
        bookingIntent.putExtra("roomName", room.getName());
        bookingIntent.putExtra("roomPrice", room.getPrice());
        bookingIntent.putExtra("checkInDate", checkInDate);
        bookingIntent.putExtra("checkOutDate", checkOutDate);

        // Sample hardcoded customer details (replace with real user data)
        bookingIntent.putExtra("customerName", "John Doe");
        bookingIntent.putExtra("customerPhone", "+123456789");

        // Room count and total price (modify logic as needed)
        int roomCount = 1; // Modify this based on user selection
        bookingIntent.putExtra("roomCount", roomCount);
        bookingIntent.putExtra("totalPrice", room.getPrice() * roomCount);

        // Start BookingDetailsActivity
        startActivity(bookingIntent);
    }




    // Simulated room selection (you would implement this when a user selects a room in the RecyclerView)
    private void onRoomSelected(Room selectedRoom) {
        confirmBooking(selectedRoom);
    }
}
