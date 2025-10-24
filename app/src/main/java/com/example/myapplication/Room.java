package com.example.myapplication;

public class Room {
    private String name;
    private String description;
    private int price;
    private int imageResource;
    private String type;
    private String amenities;

    public Room(String name, String description, int price, int imageResource, String type, String amenities) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageResource = imageResource;
        this.type = type;
        this.amenities = amenities;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getType() { return type; }
    public String getAmenities() { return amenities; }
    public int getPrice() { return price; }
    public int getImageResource() { return imageResource; }
}
