package com.delivery.planning.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OrderType {
    STANDARD("standard"),
    EXPRESS("express"),
    SAME_HOUR("same-hour");

    private final String json;

    OrderType(String json) {
        this.json = json;
    }

    @JsonValue
    public String json() {
        return json;
    }

    @JsonCreator
    public static OrderType from(String value) {
        if (value == null) return null;
        String v = value.trim();
        for (OrderType type : values()) {
            if (type.json.equalsIgnoreCase(v)) return type;
        }
        throw new IllegalArgumentException("Unknown OrderType: " + value);
    }

    @Override
    public String toString() {
        return json;
    }
}
