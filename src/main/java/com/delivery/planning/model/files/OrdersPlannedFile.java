package com.delivery.planning.model.files;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.delivery.planning.model.Ride;

public class OrdersPlannedFile {

    private String batchId;
    private LocalDateTime generatedAt;
    private List<Ride> rides = new ArrayList<>();
    private List<String> unassignedOrders = new ArrayList<>();

    public String getBatchId() {
        return batchId;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public List<Ride> getRides() {
        return rides;
    }

    public List<String> getUnassignedOrders() {
        return unassignedOrders;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    public void setRides(List<Ride> rides) {
        this.rides = rides;
    }

    public void setUnassignedOrders(List<String> unassignedOrders) {
        this.unassignedOrders = unassignedOrders;
    }
}
