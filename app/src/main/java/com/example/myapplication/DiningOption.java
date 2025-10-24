package com.example.myapplication;

public class DiningOption {
    private String name;
    private String description;
    private int imageResource;
    private double price;

    public DiningOption(String name, String description, int imageResource, double price) {
        this.name = name;
        this.description = description;
        this.imageResource = imageResource;
        this.price = price;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getImageResource() { return imageResource; }
    public double getPrice() { return price; }
}
