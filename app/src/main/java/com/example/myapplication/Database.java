package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Database extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "HotelManagement.db";
    private static final int DATABASE_VERSION = 2; // Updated version

    // Table names
    public static final String TABLE_USERS = "users";
    public static final String TABLE_BOOKINGS = "bookings";

    // Users Table Columns
    public static final String COLUMN_USER_ID = "id";
    public static final String COLUMN_USER_NAME = "name";
    public static final String COLUMN_USER_EMAIL = "email";
    public static final String COLUMN_USER_PASSWORD = "password";
    public static final String COLUMN_USER_NIC_PASSPORT = "nicOrPassport";
    public static final String COLUMN_USER_PHONE = "phone";

    // Bookings Table Columns
    public static final String COLUMN_BOOKING_ID = "id";
    public static final String COLUMN_BOOKING_USER_ID = "user_id";
    public static final String COLUMN_BOOKING_ROOM_NAME = "room_name";
    public static final String COLUMN_BOOKING_ROOM_COUNT = "room_count";
    public static final String COLUMN_BOOKING_TOTAL_PRICE = "total_price";
    public static final String COLUMN_BOOKING_CHECKIN_DATE = "check_in_date";
    public static final String COLUMN_BOOKING_CHECKOUT_DATE = "check_out_date";
    public static final String COLUMN_BOOKING_STATUS = "status"; // Confirmed, Cancelled, Rescheduled
    public static final String COLUMN_BOOKING_TIMESTAMP = "timestamp"; // New column for booking time

    public Database(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Method to retrieve user profile details
    public Cursor getUserProfile(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_USER_ID + " = ?", new String[]{String.valueOf(userId)});
        if (cursor != null) {
            cursor.moveToFirst();
        }
        return cursor;
    }

    // Method to update user profile details
    public boolean updateUserProfile(int userId, String name, String email, String phone, String nic) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, name);
        values.put(COLUMN_USER_EMAIL, email);
        values.put(COLUMN_USER_PHONE, phone);
        values.put(COLUMN_USER_NIC_PASSPORT, nic);

        int result = db.update(TABLE_USERS, values, COLUMN_USER_ID + " = ?", new String[]{String.valueOf(userId)});
        db.close();
        return result > 0;
    }

    // Method to update user password
    public boolean updateUserPassword(int userId, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_USER_PASSWORD, newPassword);

        int rowsAffected = db.update(TABLE_USERS, contentValues, COLUMN_USER_ID + " = ?", new String[]{String.valueOf(userId)});
        db.close();
        return rowsAffected > 0;
    }

    // Method to get the stored password for a user
    public String getUserPassword(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_USER_PASSWORD + " FROM " + TABLE_USERS + " WHERE " + COLUMN_USER_ID + " = ?", new String[]{String.valueOf(userId)});

        if (cursor != null && cursor.moveToFirst()) {
            String password = cursor.getString(0);
            cursor.close();
            return password;
        }
        return null;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USER_NAME + " TEXT, " +
                COLUMN_USER_EMAIL + " TEXT, " +
                COLUMN_USER_PASSWORD + " TEXT, " +
                COLUMN_USER_NIC_PASSPORT + " TEXT, " +
                COLUMN_USER_PHONE + " TEXT)";
        db.execSQL(CREATE_USERS_TABLE);

        // Create Bookings table
        String CREATE_BOOKINGS_TABLE = "CREATE TABLE " + TABLE_BOOKINGS + " (" +
                COLUMN_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_BOOKING_USER_ID + " INTEGER, " +
                COLUMN_BOOKING_ROOM_NAME + " TEXT, " +
                COLUMN_BOOKING_ROOM_COUNT + " INTEGER, " +
                COLUMN_BOOKING_TOTAL_PRICE + " REAL, " +  // Changed to REAL for decimal prices
                COLUMN_BOOKING_CHECKIN_DATE + " TEXT, " +
                COLUMN_BOOKING_CHECKOUT_DATE + " TEXT, " +
                COLUMN_BOOKING_STATUS + " TEXT DEFAULT 'Confirmed', " +
                COLUMN_BOOKING_TIMESTAMP + " TEXT DEFAULT CURRENT_TIMESTAMP, " +  // Added timestamp
                "FOREIGN KEY(" + COLUMN_BOOKING_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + "))";
        db.execSQL(CREATE_BOOKINGS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
        onCreate(db);
    }

    // Method to cancel booking (update the status to "Cancelled")
    public void cancelBooking(int bookingId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_BOOKING_STATUS, "Cancelled");

        // Update the booking's status where ID matches
        db.update(TABLE_BOOKINGS, values, COLUMN_BOOKING_ID + " = ?", new String[]{String.valueOf(bookingId)});
        db.close();
    }

    // Method to reschedule booking (update the check-in and check-out dates)
    public void rescheduleBooking(int bookingId, String newCheckInDate, String newCheckOutDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_BOOKING_CHECKIN_DATE, newCheckInDate);
        contentValues.put(COLUMN_BOOKING_CHECKOUT_DATE, newCheckOutDate);
        db.update(TABLE_BOOKINGS, contentValues, COLUMN_BOOKING_ID + " = ?", new String[]{String.valueOf(bookingId)});
        db.close();
    }

    // Method to retrieve booking history for a user
    public Cursor getBookingHistory(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS + " WHERE " + COLUMN_BOOKING_USER_ID + " = ?", new String[]{String.valueOf(userId)});
    }
}
