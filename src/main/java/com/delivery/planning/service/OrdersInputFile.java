package com.delivery.planning.service;

import com.delivery.planning.model.InputOrder;
import java.util.List;

public class OrdersInputFile {
    private List<InputOrder> orders;
    public OrdersInputFile() {

    }
    public List<InputOrder> getOrders() {
        return orders;
    }
    public void setOrders(List<InputOrder> orders) {
        this.orders = orders;
    }
}
