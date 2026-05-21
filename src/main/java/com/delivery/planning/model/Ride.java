package com.delivery.planning.model;

import java.util.ArrayList;
import java.util.List;

public class Ride {

    private String rideId;
    private String courierId;
    private String businessClientId;
    private List<AssignedOrder> assignedOrders = new ArrayList<>();

    public Ride() {
    }

    public Ride(String rideId, String courierId, String businessClientId) {
        this.rideId = rideId;
        this.courierId = courierId;
        this.businessClientId = businessClientId;
    }

    public String getRideId() {
        return rideId;
    }

    public String getCourierId() {
        return courierId;
    }

    public String getBusinessClientId() {
        return businessClientId;
    }

    public List<AssignedOrder> getAssignedOrders() {
        return assignedOrders;
    }

    public void setRideId(String rideId) {
        this.rideId = rideId;
    }

    public void setCourierId(String courierId) {
        this.courierId = courierId;
    }

    public void setBusinessClientId(String businessClientId) {
        this.businessClientId = businessClientId;
    }

    public void setAssignedOrders(List<AssignedOrder> assignedOrders) {
        this.assignedOrders = assignedOrders;
    }

    public void add(AssignedOrder ao) {
        assignedOrders.add(ao);
    }
}
