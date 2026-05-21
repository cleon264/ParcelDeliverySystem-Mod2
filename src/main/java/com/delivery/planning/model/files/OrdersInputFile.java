package com.delivery.planning.model.files;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.delivery.planning.model.InputOrder;

public class OrdersInputFile {

    private String batchId;
    private LocalDateTime generatedAt;
    private List<InputOrder> orders = new ArrayList<>();

    public String getBatchId() {
        return batchId;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public List<InputOrder> getOrders() {
        return orders;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    public void setOrders(List<InputOrder> orders) {
        this.orders = orders;
    }
}
