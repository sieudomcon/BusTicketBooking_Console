package com.busbooking.model;

public class Route {
    private String id;
    private String departure;
    private String destination;
    private double basePrice;

    public Route(String id, String departure, String destination, double basePrice) {
        this.id = id;
        this.departure = departure;
        this.destination = destination;
        this.basePrice = basePrice;
    }

    public Route(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
}
