package com.delivery.planning.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.delivery.planning.model.AssignedOrder;
import com.delivery.planning.model.Courier;
import com.delivery.planning.model.InputOrder;
import com.delivery.planning.model.Ride;

/**
 * The planning strategy.
 *
 * Strategy (intentionally simple, as the project guidelines allow):
 *   1. Group all orders by businessClientId.
 *   2. For each business-client group, hand the orders out to the next
 *      available courier, up to that courier's vehicleCapacity.
 *   3. Each courier is used for at most one ride per batch.
 *   4. If we run out of couriers, the leftover orders are reported as
 *      "unassigned" so the team can see what happened.
 *
 * Constraint enforced from the System Design Guidelines:
 *   "All orders executed by one courier in one ride belong to the same
 *    business client."
 */
public class PlannerService {

    public Plan plan(List<InputOrder> orders, List<Courier> couriers) {
        // 1. Group orders by business client (LinkedHashMap preserves first-seen order).
        Map<String, List<InputOrder>> byClient = new LinkedHashMap<>();
        for (InputOrder o : orders) {
            byClient.computeIfAbsent(o.getBusinessClientId(), k -> new ArrayList<>()).add(o);
        }

        // 2. Round-robin couriers. Each courier may be used at most once per batch.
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
                    ride.add(new AssignedOrder(o, i + 1, "assigned"));
                }
                rides.add(ride);
            }
        }

        return new Plan(rides, unassigned);
    }

    /** Result wrapper. */
    public static final class Plan {
        public final List<Ride> rides;
        public final List<String> unassignedOrderIds;
        public Plan(List<Ride> rides, List<String> unassignedOrderIds) {
            this.rides = rides;
            this.unassignedOrderIds = unassignedOrderIds;
        }
    }
}
