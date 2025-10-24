package com.example.myapplication;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class SpaReservationActivity extends AppCompatActivity {

    private EditText etServiceDate;
    private Button btnSearchServices;
    private RecyclerView rvServices;
    private SpaAdapter spaAdapter;
    private List<SpaModel> serviceList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spa_reservation);

        etServiceDate = findViewById(R.id.etSpaDate);
        btnSearchServices = findViewById(R.id.btnSearchSpa);
        rvServices = findViewById(R.id.rvSpa);

        etServiceDate.setOnClickListener(v -> showDatePickerDialog());
        btnSearchServices.setOnClickListener(v -> loadServices());

        // Load services initially
        loadServices();
    }

    private void showDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (DatePicker view, int year, int month, int dayOfMonth) -> {
                    String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                    etServiceDate.setText(selectedDate);
                },
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.show();
    }

    private void loadServices() {
        serviceList = new ArrayList<>();
        // Adding static sample spa services
        serviceList.add(new SpaModel("Couples Massage", "LKR 5000.00", "10:00 AM - 11:00 AM", R.drawable.couplespa));
        serviceList.add(new SpaModel("Aromatherapy Massage", "LKR 2000.00", "11:30 AM - 12:30 PM", R.drawable.aroma));
        serviceList.add(new SpaModel("Hot Stone Massage", "LKR 8000.00", "1:00 PM - 2:00 PM", R.drawable.hotstone));
        serviceList.add(new SpaModel("Deep Tissue Massage", "LKR 6500.00", "3:00 PM - 4:00 PM", R.drawable.deeptissue));

        // Initialize adapter and set it to RecyclerView
        spaAdapter = new SpaAdapter(this, serviceList); // Fixed: Context first
        rvServices.setLayoutManager(new LinearLayoutManager(this));
        rvServices.setAdapter(spaAdapter);
    }
}
