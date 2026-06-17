package com.delivery.planning.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OrderStatus {
    PLANNED("planned"),
    ASSIGNED("assigned"),
    ACCEPTED("accepted"),
    PICKED_UP("picked_up"),
    DELIVERED("delivered"),
    FAILED("failed");

    private final String json;

    OrderStatus(String json) {
        this.json = json;
    }

    @JsonValue
    public String json() {
        return json;
    }

    @JsonCreator
    public static OrderStatus from(String value) {
        if (value == null) return null;
        String v = value.trim();
        for (OrderStatus s : values()) {
            if (s.json.equalsIgnoreCase(v)) return s;
        }
        throw new IllegalArgumentException("Unknown OrderStatus: " + value);
    }

    @Override
    public String toString() {

        return json;
    }
}
