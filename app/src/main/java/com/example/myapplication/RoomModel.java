package com.example.myapplication;


public class RoomModel {
    private int roomId;
    private String roomName;
    private String roomType;
    private double pricePerNight;
    private boolean isAvailable;
    private String description;
    private int image;
    private String amenities;  // Stored as a comma-separated string (e.g., "WiFi, Pool, Gym")

    // Constructor
    public RoomModel(int roomId, String roomName, String roomType, double pricePerNight, boolean isAvailable,
                     String description, int image, String amenities) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isAvailable = isAvailable;
        this.description = description;
        this.image = image;
        this.amenities = amenities;
    }

    // Getters and Setters
    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getImageResource() {
        return image;
    }

    public void setImageResource(int image) {
        this.image = image;
    }

    public String getAmenities() {
        return amenities;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }
}
