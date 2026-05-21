package com.delivery.planning.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.delivery.planning.enums.OrderStatus;
import com.delivery.planning.model.AssignedOrder;
import com.delivery.planning.model.Courier;
import com.delivery.planning.model.InputOrder;
import com.delivery.planning.model.Ride;

public class PlannerService {

    public Plan plan(List<InputOrder> orders, List<Courier> couriers) {
        Map<String, List<InputOrder>> byClient = new LinkedHashMap<>();
        for (InputOrder o : orders) {
            byClient.computeIfAbsent(o.getBusinessClientId(), k -> new ArrayList<>()).add(o);
        }

        List<Courier> pool = new ArrayList<>(couriers);
        List<Ride> rides = new ArrayList<>();
        List<String> unassigned = new ArrayList<>();
        int rideCounter = 1;

        for (Map.Entry<String, List<InputOrder>> e : byClient.entrySet()) {
            String clientId = e.getKey();
            List<InputOrder> queue = new ArrayList<>(e.getValue());

            while (!queue.isEmpty()) {
                if (pool.isEmpty()) {
                    for (InputOrder leftover : queue) unassigned.add(leftover.getOrderId());
                    break;
                }
                Courier c = pool.remove(0);
                int take = Math.min(c.getVehicleCapacity(), queue.size());
                Ride ride = new Ride("R" + rideCounter, c.getCourierId(), clientId);
                rideCounter++;
                for (int i = 0; i < take; i++) {
                    InputOrder o = queue.remove(0);
                    ride.add(AssignedOrder.of(o, i + 1, OrderStatus.ASSIGNED));
                }
                rides.add(ride);
            }
        }

        return new Plan(rides, unassigned);
    }

    public static final class Plan {

        public final List<Ride> rides;
        public final List<String> unassignedOrderIds;

        public Plan(List<Ride> rides, List<String> unassignedOrderIds) {
            this.rides = rides;
            this.unassignedOrderIds = unassignedOrderIds;
        }
    }
}
