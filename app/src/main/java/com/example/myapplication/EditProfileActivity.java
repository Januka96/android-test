package com.example.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone, etNic;
    private Button btnSaveChanges, btnCancel;

    private Database database;
    private int userId = 1; // Replace with actual logged-in user ID

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        // Initialize Views
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        etNic = findViewById(R.id.et_nic);
        btnSaveChanges = findViewById(R.id.btn_save_changes);
        btnCancel = findViewById(R.id.btn_cancel);

        // Initialize Database
        database = new Database(this);

        // Load current profile data
        loadProfileData();

        // Save changes button listener
        btnSaveChanges.setOnClickListener(view -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String nic = etNic.getText().toString().trim();

            // Ensure fields are not empty
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || nic.isEmpty()) {
                Toast.makeText(this, "All fields must be filled", Toast.LENGTH_SHORT).show();
                return;
            }

            // Update the profile data in the database
            boolean isUpdated = database.updateUserProfile(userId, name, email, phone, nic);
            if (isUpdated) {
                Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
                finish(); // Close the activity and return to the previous screen
            } else {
                Toast.makeText(this, "Failed to update profile", Toast.LENGTH_SHORT).show();
            }
        });

        // Cancel button listener
        btnCancel.setOnClickListener(view -> {
            finish(); // Simply close the activity if user cancels
        });
    }

    // Load current profile data from the database
    private void loadProfileData() {
        Cursor cursor = database.getUserProfile(userId);
        if (cursor != null && cursor.moveToFirst()) {
            etName.setText(cursor.getString(cursor.getColumnIndex(Database.COLUMN_USER_NAME)));
            etEmail.setText(cursor.getString(cursor.getColumnIndex(Database.COLUMN_USER_EMAIL)));
            etPhone.setText(cursor.getString(cursor.getColumnIndex(Database.COLUMN_USER_PHONE)));
            etNic.setText(cursor.getString(cursor.getColumnIndex(Database.COLUMN_USER_NIC_PASSPORT)));
            cursor.close();
        }
    }
}
