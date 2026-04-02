package com.example.luxe;

public class UserBooking {
    private int id; // Optional: For database purposes
    private String roomName;
    private int numPeople;
    private String startDate;
    private String endDate;
    private String userEmail; // New field to store the user's email

    // Constructor without ID (for adding bookings)
    public UserBooking(String roomName, int numPeople, String startDate, String endDate, String userEmail) {
        this.roomName = roomName;
        this.numPeople = numPeople;
        this.startDate = startDate;
        this.endDate = endDate;
        this.userEmail = userEmail;
    }

    // Constructor with ID (for retrieving bookings)
    public UserBooking(int id, String roomName, int numPeople, String startDate, String endDate, String userEmail) {
        this.id = id;
        this.roomName = roomName;
        this.numPeople = numPeople;
        this.startDate = startDate;
        this.endDate = endDate;
        this.userEmail = userEmail;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public int getNumPeople() {
        return numPeople;
    }

    public void setNumPeople(int numPeople) {
        this.numPeople = numPeople;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}
