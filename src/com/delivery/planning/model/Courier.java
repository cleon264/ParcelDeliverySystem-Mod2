package com.delivery.planning.model;

import java.util.Map;

import com.delivery.planning.util.Json;

/** Courier as read from couriers.json. Only the fields planning needs. */
public class Courier {

    private String   courierId;
    private String   name;
    private String   vehicleType;
    private int      vehicleCapacity;
    private Location currentLocation;

    public String   getCourierId()        { return courierId;        }
    public String   getName()             { return name;             }
    public String   getVehicleType()      { return vehicleType;      }
    public int      getVehicleCapacity()  { return vehicleCapacity;  }
    public Location getCurrentLocation()  { return currentLocation;  }

    public static Courier fromMap(Map<String, Object> m) {
        Courier c = new Courier();
        c.courierId       = Json.asString(m.get("courierId"));
        c.name            = Json.asString(m.get("name"));
        c.vehicleType     = Json.asString(m.get("vehicleType"));
        c.vehicleCapacity = Json.asInt(m.get("vehicleCapacity"));
        c.currentLocation = Location.fromMap(Json.asObject(m.get("currentLocation")));
        return c;
    }
}
