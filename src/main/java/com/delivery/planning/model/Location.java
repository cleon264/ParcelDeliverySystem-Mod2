package com.delivery.planning.model;

/**
 * Represents a named geographic location with latitude and longitude.
 *
 * The JSON files use this structure for ALL locations:
 *   {"name": "Warehouse A", "lat": 50.1109, "lon": 8.6821}
 *
 * The "name" field is optional in some places (e.g. courier currentLocation
 * has no name), so Jackson will just leave it null if it's missing —
 * that's fine because we configured FAIL_ON_UNKNOWN_PROPERTIES = false
 * and NON_NULL output in SharedStore.
 */
public class Location {

    private String name;
    private double lat;
    private double lon;

    // No-arg constructor — required by Jackson
    public Location() {

    }

    public Location(String name, double lat, double lon) {
        this.name = name;
        this.lat  = lat;
        this.lon  = lon;
    }

    // Getters
    public String getName() {
        return name;
    }
    public double getLat() {
        return lat;
    }
    public double getLon() {
        return lon;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }
    public void setLat(double lat) {
        this.lat = lat;
    }
    public void setLon(double lon) {
        this.lon = lon;
    }

    @Override
    public String toString() {

        return (name != null ? name + " " : "") + "(" + lat + ", " + lon + ")";
    }
}
