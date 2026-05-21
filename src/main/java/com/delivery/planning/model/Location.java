package com.delivery.planning.model;

import java.util.Locale;

public class Location {

    private String name;
    private double lat;
    private double lon;

    public Location() {
    }

    public Location(String name, double lat, double lon) {
        this.name = name;
        this.lat = lat;
        this.lon = lon;
    }

    public String getName() {
        return name;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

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
        if (name != null && !name.isEmpty()) {
            return String.format(Locale.ROOT, "%s (%.4f, %.4f)", name, lat, lon);
        }
        return String.format(Locale.ROOT, "(%.4f, %.4f)", lat, lon);
    }
}
