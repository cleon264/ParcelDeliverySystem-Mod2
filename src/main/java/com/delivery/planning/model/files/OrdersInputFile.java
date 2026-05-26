package com.delivery.planning.model.files;

import java.util.ArrayList;
import java.util.List;

import com.delivery.planning.model.InputOrder;

public class OrdersInputFile {

    private List<InputOrder> orders = new ArrayList<>();

    public List<InputOrder> getOrders() {
        return orders;
    }

    public void setOrders(List<InputOrder> orders) {
        this.orders = orders;
    }
}
