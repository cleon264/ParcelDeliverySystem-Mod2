package com.delivery.planning.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * A ride: one courier, one business client, an ordered list of assigned orders.
 * Each ride respects the courier's vehicleCapacity (number of parcels).
 */
public class Ride {

    private final String rideId;
    private final String courierId;
    private final String businessClientId;
    private final List<AssignedOrder> assignedOrders = new ArrayList<>();

    public Ride(String rideId, String courierId, String businessClientId) {
        this.rideId = rideId;
        this.courierId = courierId;
        this.businessClientId = businessClientId;
    }

    public String getRideId()             { return rideId;           }
    public String getCourierId()          { return courierId;        }
    public String getBusinessClientId()   { return businessClientId; }
    public List<AssignedOrder> getAssignedOrders() { return assignedOrders; }

    public void add(AssignedOrder ao) { assignedOrders.add(ao); }

    public Map<String, Object> toMap() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("rideId", rideId);
        m.put("courierId", courierId);
        m.put("businessClientId", businessClientId);
        List<Object> arr = new ArrayList<>();
        for (AssignedOrder ao : assignedOrders) arr.add(ao.toMap());
        m.put("assignedOrders", arr);
        return m;
    }
}
