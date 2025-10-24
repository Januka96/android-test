package com.example.myapplication;

public class SpaModel {
    private String name;
    private String price;
    private String time;
    private int imageResource;

    // Constructor
    public SpaModel(String name, String price, String time, int imageResource) {
        this.name = name;
        this.price = price;
        this.time = time;
        this.imageResource = imageResource;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getTime() {
        return time;
    }

    public int getImageResource() {
        return imageResource;
    }
}
