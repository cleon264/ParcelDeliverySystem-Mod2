package com.delivery.planning.model;

import java.util.List;

/**
 * Represents one planned delivery ride in orders_planned.json.
 *
 * Exact JSON structure:
 * {
 *   "rideId":          "R1",
 *   "courierId":       "C1",
 *   "businessClientId":"BC101",
 *   "assignedOrders":  [ { ...AssignedOrder... }, { ...AssignedOrder... } ]
 * }
 *
 * Note: the field is "assignedOrders" (full objects), NOT "assignedOrderIds"
 * (just strings) — this is what the professor's example output shows.
 *
 * Module 3 reads this file and uses the full order details to execute deliveries.
 */
public class Ride {

    private String             rideId;
    private String             courierId;
    private String             businessClientId;
    private List<AssignedOrder> assignedOrders;

    // No-arg constructor — required by Jackson
    public Ride() {}

    /**
     * Constructor used by PlanningService when building rides.
     */
    public Ride(String rideId, String courierId, String businessClientId,
                List<AssignedOrder> assignedOrders) {
        this.rideId           = rideId;
        this.courierId        = courierId;
        this.businessClientId = businessClientId;
        this.assignedOrders   = assignedOrders;
    }

    // --- Getters ---
    public String              getRideId()           { return rideId; }
    public String              getCourierId()        { return courierId; }
    public String              getBusinessClientId() { return businessClientId; }
    public List<AssignedOrder> getAssignedOrders()   { return assignedOrders; }

    // --- Setters ---
    public void setRideId(String rideId)                            { this.rideId = rideId; }
    public void setCourierId(String courierId)                      { this.courierId = courierId; }
    public void setBusinessClientId(String businessClientId)        { this.businessClientId = businessClientId; }
    public void setAssignedOrders(List<AssignedOrder> assignedOrders){ this.assignedOrders = assignedOrders; }

    @Override
    public String toString() {
        return rideId + " -> Courier " + courierId + " | " + assignedOrders.size() + " order(s)";
    }
}
