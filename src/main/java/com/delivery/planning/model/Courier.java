package com.delivery.planning.model;

import com.delivery.planning.enums.VehicleType;

public class Courier {

    private String courierId;
    private String name;
    private VehicleType vehicleType;
    private int vehicleCapacity;
    private Location currentLocation;

    public Courier() {
    }

    public String getCourierId() {
        return courierId;
    }

    public String getName() {
        return name;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public int getVehicleCapacity() {
        return vehicleCapacity;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCourierId(String courierId) {
        this.courierId = courierId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setVehicleCapacity(int vehicleCapacity) {
        this.vehicleCapacity = vehicleCapacity;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }
}
