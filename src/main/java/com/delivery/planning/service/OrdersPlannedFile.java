package com.delivery.planning.service;

import com.delivery.planning.model.Ride;
import java.util.List;

public class OrdersPlannedFile {
    private List<Ride> rides;
    private List<String> unassignedOrders;
    public OrdersPlannedFile() {

    }
    public List<Ride> getRides() {
        return rides;
    }
    public void setRides(List<Ride> rides) {
        this.rides = rides;
    }
    public List<String> getUnassignedOrders() {
        return unassignedOrders;
    }
    public void setUnassignedOrders(List<String> list) {
        this.unassignedOrders = list;
    }
}
