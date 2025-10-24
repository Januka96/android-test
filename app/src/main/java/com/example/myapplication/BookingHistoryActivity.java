package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BookingHistoryActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private BookingAdapter bookingAdapter;
    private List<Booking> bookingList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_history);

        recyclerView = findViewById(R.id.recycler_booking_history);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadBookingHistory();
    }

    private void loadBookingHistory() {
        bookingList = new ArrayList<>();
        SharedPreferences sharedPreferences = getSharedPreferences("BookingHistory", MODE_PRIVATE);
        Set<String> bookingSet = sharedPreferences.getStringSet("bookings", null);

        if (bookingSet != null) {
            for (String booking : bookingSet) {
                String[] details = booking.split("\\|");
                if (details.length == 6) {
                    String customerName = details[0];
                    String roomName = details[1];
                    String roomCount = details[2];
                    String totalPrice = details[3];
                    String checkInDate = details[4];
                    String checkOutDate = details[5];

                    bookingList.add(new Booking(roomName, checkInDate, checkOutDate, Double.parseDouble(totalPrice.replaceAll("[^0-9]", "")), "Confirmed", 1));
                }
            }
        } else {
            Toast.makeText(this, "No Booking History Available", Toast.LENGTH_SHORT).show();
        }

        bookingAdapter = new BookingAdapter(this, bookingList);
        recyclerView.setAdapter(bookingAdapter);
    }
}
