package com.delivery.planning.service;

import com.delivery.planning.model.Courier;
import java.util.List;

public class CouriersFile {
    private List<Courier> couriers;
    public CouriersFile() {

    }
    public List<Courier> getCouriers() {
        return couriers;
    }
    public void setCouriers(List<Courier> couriers) {
        this.couriers = couriers;
    }
}
