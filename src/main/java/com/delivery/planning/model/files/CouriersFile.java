package com.delivery.planning.model.files;

import java.util.ArrayList;
import java.util.List;

import com.delivery.planning.model.Courier;

public class CouriersFile {

    private List<Courier> couriers = new ArrayList<>();

    public List<Courier> getCouriers() {
        return couriers;
    }

    public void setCouriers(List<Courier> couriers) {
        this.couriers = couriers;
    }
}
