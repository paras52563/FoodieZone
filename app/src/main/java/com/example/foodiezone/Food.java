package com.example.foodiezone;

public class Food {
    private String name;
    private String price;
    private int imageId;

    private String description;

    public Food(String name, String price, int imageId, String description) {
        this.name = name;
        this.price = price;
        this.imageId = imageId;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public int getImageId() {
        return imageId;
    }

    public String getDescription() {
        return description;
    }
}
