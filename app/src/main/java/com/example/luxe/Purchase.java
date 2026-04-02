package com.example.luxe;

public class Purchase {

    private int id;
    private String userEmail;
    private String serviceName;
    private double price;
    private String date;

    public Purchase(int id, String userEmail, String serviceName, double price, String date) {
        this.id = id;
        this.userEmail = userEmail;
        this.serviceName = serviceName;
        this.price = price;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getPrice() {
        return price;
    }

    public String getDate() {
        return date;
    }
}
