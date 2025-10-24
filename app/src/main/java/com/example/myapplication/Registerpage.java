package com.example.myapplication;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class Registerpage extends AppCompatActivity {

    // Declare UI components
    private EditText nameEditText, emailEditText, passwordEditText, nicOrPassportEditText, phoneNumberEditText;
    private ConstraintLayout registerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registerpage);

        // Initialize UI components
        nameEditText = findViewById(R.id.NameEditText);
        emailEditText = findViewById(R.id.EmailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        nicOrPassportEditText = findViewById(R.id.NicOrPassportEditText);
        phoneNumberEditText = findViewById(R.id.PhoneNumberEditText);
        registerBtn = findViewById(R.id.registerBtn);

        // Handle Register Button click
        registerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
    }

    private void registerUser() {
        // Get user input
        String name = nameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String nicOrPassport = nicOrPassportEditText.getText().toString().trim();
        String phoneNumber = phoneNumberEditText.getText().toString().trim();

        // Validate input
        if (TextUtils.isEmpty(name)) {
            nameEditText.setError("Name is required");
            return;
        }
        if (TextUtils.isEmpty(email)) {
            emailEditText.setError("Email is required");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError("Password is required");
            return;
        }
        if (TextUtils.isEmpty(nicOrPassport)) {
            nicOrPassportEditText.setError("NIC or Passport is required");
            return;
        }
        if (TextUtils.isEmpty(phoneNumber)) {
            phoneNumberEditText.setError("Phone number is required");
            return;
        }

        // Add user to database (Example using SQLite)
        Database db = new Database(this);
        ContentValues values = new ContentValues();
        values.put(Database.COLUMN_USER_NAME, name);
        values.put(Database.COLUMN_USER_EMAIL, email);
        values.put(Database.COLUMN_USER_PASSWORD, password);
        values.put(Database.COLUMN_USER_NIC_PASSPORT, nicOrPassport);
        values.put(Database.COLUMN_USER_PHONE, phoneNumber);

        long userId = db.getWritableDatabase().insert(Database.TABLE_USERS, null, values);

        if (userId != -1) {
            Toast.makeText(this, "User registered successfully!", Toast.LENGTH_SHORT).show();

            // Navigate to the Main Page
            Intent intent = new Intent(Registerpage.this, Loginpage.class);
            startActivity(intent);
            finish(); // Close the Register Page
        } else {
            Toast.makeText(this, "Failed to register user. Try again!", Toast.LENGTH_SHORT).show();
        }

        db.close();
    }
}
