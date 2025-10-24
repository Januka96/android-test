package com.example.myapplication;

public class Booking {
    private String roomName;
    private String checkInDate;
    private String checkOutDate;
    private double totalPrice;
    private String status;
    private int id; // Assuming there's an ID field for the booking

    // Constructor
    public Booking(String roomName, String checkInDate, String checkOutDate, double totalPrice, String status, int id) {
        this.roomName = roomName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.id = id;
    }

    // Getter methods
    public String getRoomName() {
        return roomName;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public int getId() {
        return id;
    }

    // Setter method for status
    public void setStatus(String status) {
        this.status = status;
    }
}
