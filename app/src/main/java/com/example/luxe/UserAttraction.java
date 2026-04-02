package com.example.luxe;

public class UserAttraction {
    private String name;
    private String description;
    private String imagePath;
    private String location;

    // Constructor
    public UserAttraction(String name, String description, String imagePath, String location) {
        this.name = name;
        this.description = description;
        this.imagePath = imagePath;
        this.location = location;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getLocation() {
        return location;
    }
}
