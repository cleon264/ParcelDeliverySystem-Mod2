package com.delivery.planning.model;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import com.delivery.planning.util.Json;

/** A geographic point with an optional human-readable name. */
public class Location {

    private String name;
    private double lat;
    private double lon;

    public Location() {}

    public Location(String name, double lat, double lon) {
        this.name = name;
        this.lat = lat;
        this.lon = lon;
    }

    public String getName() { return name; }
    public double getLat()  { return lat;  }
    public double getLon()  { return lon;  }

    public Map<String, Object> toMap() {
        Map<String, Object> m = new LinkedHashMap<>();
        if (name != null) m.put("name", name);
        m.put("lat", lat);
        m.put("lon", lon);
        return m;
    }

    public static Location fromMap(Map<String, Object> m) {
        if (m == null) return null;
        Location loc = new Location();
        loc.name = Json.asString(m.get("name"));
        loc.lat  = Json.asDouble(m.get("lat"));
        loc.lon  = Json.asDouble(m.get("lon"));
        return loc;
    }

    @Override
    public String toString() {
        if (name != null && !name.isEmpty()) {
            return String.format(Locale.ROOT, "%s (%.4f, %.4f)", name, lat, lon);
        }
        return String.format(Locale.ROOT, "(%.4f, %.4f)", lat, lon);
    }
}
