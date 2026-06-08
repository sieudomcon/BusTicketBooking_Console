package com.busbooking.model;

public class Vehicle {
    private String id;
    private String licensePlate;
    private int totalSeats;


    public Vehicle(String id, String licensePlate, int totalSeats) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.totalSeats = totalSeats;
    }
    public Vehicle(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }



}
