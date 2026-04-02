package com.example.luxe;

public class Attraction {

    private String name;
    private String description;
    private String location;

    public Attraction(String name, String description, String location) {
        this.name = name;
        this.description = description;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }
}
