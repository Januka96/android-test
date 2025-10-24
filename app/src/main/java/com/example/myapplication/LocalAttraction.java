package com.example.myapplication;

public class LocalAttraction {
    private String name, description, hours, contact, locationUrl;
    private int imageResourceId;

    public LocalAttraction(String name, String description, String hours, String contact, int imageResourceId, String locationUrl) {
        this.name = name;
        this.description = description;
        this.hours = hours;
        this.contact = contact;
        this.imageResourceId = imageResourceId;
        this.locationUrl = locationUrl;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getHours() { return hours; }
    public String getContact() { return contact; }
    public int getImageResourceId() { return imageResourceId; }
    public String getLocationUrl() { return locationUrl; }
}
