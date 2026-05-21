package com.delivery.planning.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum VehicleType {
    BIKE("bike"),
    CAR("car"),
    VAN("van"),
    TRUCK("truck");

    private final String json;

    VehicleType(String json) {
        this.json = json;
    }

    @JsonValue
    public String json() {
        return json;
    }

    @JsonCreator
    public static VehicleType from(String value) {
        if (value == null) return null;
        String v = value.trim();
        for (VehicleType type : values()) {
            if (type.json.equalsIgnoreCase(v)) return type;
        }
        throw new IllegalArgumentException("Unknown VehicleType: " + value);
    }

    @Override
    public String toString() {
        return json;
    }
}
