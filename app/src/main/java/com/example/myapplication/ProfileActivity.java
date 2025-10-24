package com.example.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.io.IOException;

public class ProfileActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private ImageView profileImage;
    private TextView tvName, tvEmail, tvPhone, tvNic;
    private Button btnEditProfile, btnChangePassword, btnLogout, btnChangePicture;
    private BottomNavigationView bottomNavigationView;

    private Database database;
    private int userId = 1; // Replace with actual logged-in user ID

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize UI components
        profileImage = findViewById(R.id.profile_image);
        tvName = findViewById(R.id.tv_name);
        tvEmail = findViewById(R.id.tv_email);
        tvPhone = findViewById(R.id.tv_phone);
        tvNic = findViewById(R.id.tv_nic);
        btnEditProfile = findViewById(R.id.btn_edit_profile);
        btnChangePassword = findViewById(R.id.btn_change_password);
        btnLogout = findViewById(R.id.btn_logout);
        btnChangePicture = findViewById(R.id.btn_change_picture);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        database = new Database(this);

        // Load user profile data
        loadProfileData();

        // Edit profile button click
        btnEditProfile.setOnClickListener(view -> {
            Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            startActivity(intent);
        });

        // Change password button click
        btnChangePassword.setOnClickListener(view -> {
            Intent intent = new Intent(ProfileActivity.this, ChangePasswordActivity.class);
            startActivity(intent);
        });

        // Logout button click
        btnLogout.setOnClickListener(view -> {
            Toast.makeText(ProfileActivity.this, "Logged out!", Toast.LENGTH_SHORT).show();

            // Redirect to Login Page after logout
            Intent intent = new Intent(ProfileActivity.this, Loginpage.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear activity stack
            startActivity(intent);
            finish(); // Close ProfileActivity
        });

        // Change profile picture button click
        btnChangePicture.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });

        // Bottom Navigation listener
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_profile) {
                return true; // Stay on the ProfileActivity
            } else if (item.getItemId() == R.id.nav_home) {
                Intent intent = new Intent(ProfileActivity.this, Homepage.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }

    private void loadProfileData() {
        Cursor cursor = database.getUserProfile(userId);
        if (cursor != null && cursor.moveToFirst()) {
            tvName.setText("Name: " + cursor.getString(1));
            tvEmail.setText("Email: " + cursor.getString(2));
            tvPhone.setText("Phone: " + cursor.getString(5));
            tvNic.setText("NIC/Passport: " + cursor.getString(4));
            cursor.close();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri selectedImageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImageUri);
                profileImage.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
