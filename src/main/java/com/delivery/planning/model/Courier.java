package com.delivery.planning.model;

import com.delivery.planning.enums.VehicleType;

/**
 * Represents a courier loaded from couriers.json.
 *
 * Exact JSON structure:
 * {
 *   "courierId":        "C1",
 *   "password":         "pass-c1",
 *   "name":             "Lukas Becker",
 *   "vehicleType":      "bike",
 *   "vehicleCapacity":  2,
 *   "currentLocation":  {"lat": 50.1070, "lon": 8.6700}
 * }
 *
 * Note: currentLocation has no "name" field — Jackson will just set it null,
 * which is fine.
 *
 * "remainingCapacity" is internal planning state — marked transient so
 * Jackson never writes it to any JSON file.
 */
public class Courier {

    private String      courierId;
    private String      password;
    private String      name;
    private VehicleType vehicleType;
    private int         vehicleCapacity;
    private Location    currentLocation;

    // Internal planning counter — NOT written to JSON (transient)
    private transient int remainingCapacity;

    // No-arg constructor — required by Jackson
    public Courier() {

    }

    // --- Getters ---
    public String getCourierId() {
        return courierId;
    }
    public String getPassword() {
        return password;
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
    public int getRemainingCapacity() {
        return remainingCapacity;
    }

    // --- Setters ---
    public void setCourierId(String courierId) {
        this.courierId = courierId;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
    public void setCurrentLocation(Location loc) {
        this.currentLocation = loc;
    }

    /**
     * When Jackson reads vehicleCapacity from JSON, we also initialise
     * remainingCapacity to the same value so the planning algorithm
     * can count down without touching the original.
     */
    public void setVehicleCapacity(int vehicleCapacity) {
        this.vehicleCapacity  = vehicleCapacity;
        this.remainingCapacity = vehicleCapacity;
    }

    /** Called by PlanningService each time one order is assigned. */
    public void reduceRemainingCapacity(int amount) {
        this.remainingCapacity -= amount;
    }

    @Override
    public String toString() {
        return courierId + " – " + name + " (" + vehicleType + ", cap=" + vehicleCapacity + ")";
    }
}
