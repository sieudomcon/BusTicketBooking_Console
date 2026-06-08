package com.busbooking.model;

import java.time.LocalDateTime;

public class Trip {
    private String id;
    private Route route;
    private Vehicle vehicle;
    private LocalDateTime departureTime;
    private TripStatus status;

    public Trip(String id, Route route, Vehicle vehicle, LocalDateTime departureTime, TripStatus status) {
        this.id = id;
        this.route = route;
        this.vehicle = vehicle;
        this.departureTime = departureTime;
        this.status = status;
    }

    public Trip(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public TripStatus getStatus() {
        return status;
    }

    public void setStatus(TripStatus status) {
        this.status = status;
    }
}
