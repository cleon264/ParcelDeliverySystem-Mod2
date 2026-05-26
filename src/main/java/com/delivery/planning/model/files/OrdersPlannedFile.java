package com.delivery.planning.model.files;

import java.util.ArrayList;
import java.util.List;

import com.delivery.planning.model.Ride;

public class OrdersPlannedFile {

    private List<Ride> rides = new ArrayList<>();
    private List<String> unassignedOrders = new ArrayList<>();

    public List<Ride> getRides() {
        return rides;
    }

    public List<String> getUnassignedOrders() {
        return unassignedOrders;
    }

    public void setRides(List<Ride> rides) {
        this.rides = rides;
    }

    public void setUnassignedOrders(List<String> unassignedOrders) {
        this.unassignedOrders = unassignedOrders;
    }
}
