package com.delivery.planning.service;

import com.delivery.planning.model.AssignedOrder;
import com.delivery.planning.model.Courier;
import com.delivery.planning.model.InputOrder;
import com.delivery.planning.model.Ride;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * PlanningService — the core business logic of Module 2.
 *
 * WHAT IT DOES:
 *   Takes the orders from orders_input.json and the couriers from couriers.json,
 *   then produces a list of Ride objects to be saved in orders_planned.json.
 *
 * PLANNING STRATEGY (simple, as required by the project guidelines):
 *
 *   Step 1 — Group orders by businessClientId.
 *             All orders in one ride must belong to the same business client
 *             (this is a project rule from the System Design Guidelines).
 *
 *   Step 2 — For each client group, assign orders to couriers in batches.
 *             Each courier can carry at most vehicleCapacity parcels per ride.
 *             We fill one courier at a time:
 *               - Take the next available courier.
 *               - Fill it with as many of this client's orders as it can carry.
 *               - Create a Ride for that batch.
 *               - Move to the next courier for any remaining orders.
 *
 *   Step 3 — If no courier has any remaining capacity, mark the order unassigned.
 *
 * EXAMPLE (matching professor's sample output):
 *   BC101 has orders O1, O2, O3
 *   C1 has capacity 2  → gets O1, O2  → Ride R1
 *   C2 has capacity 4  → gets O3      → Ride R2  (only 1 order left for BC101)
 *   BC202 has order O4
 *   C3 has capacity 3  → gets O4      → Ride R3
 */
public class PlanningService {

    /**
     * Runs the planning algorithm.
     *
     * @param orders   all orders loaded from orders_input.json
     * @param couriers all couriers loaded from couriers.json
     * @return a PlanningResult with the rides list and unassigned order IDs
     */
    public PlanningResult plan(List<InputOrder> orders, List<Courier> couriers) {

        List<Ride>   rides              = new ArrayList<>();
        List<String> unassignedOrderIds = new ArrayList<>();
        int          rideCounter        = 1;  // R1, R2, R3 ...

        // ----------------------------------------------------------------
        // STEP 1: Group orders by businessClientId
        //
        // LinkedHashMap keeps insertion order so rides appear in the same
        // order as the input file — makes the output predictable.
        // ----------------------------------------------------------------
        Map<String, List<InputOrder>> ordersByClient = new LinkedHashMap<>();

        for (InputOrder order : orders) {
            String clientId = order.getBusinessClientId();
            if (!ordersByClient.containsKey(clientId)) {
                ordersByClient.put(clientId, new ArrayList<>());
            }
            ordersByClient.get(clientId).add(order);
        }

        // ----------------------------------------------------------------
        // STEP 2: For each client group, fill couriers one by one
        // ----------------------------------------------------------------
        for (Map.Entry<String, List<InputOrder>> entry : ordersByClient.entrySet()) {

            String            clientId     = entry.getKey();
            List<InputOrder>  clientOrders = entry.getValue();

            int i = 0;  // index into this client's orders

            while (i < clientOrders.size()) {

                // Find the next courier that still has space
                Courier courier = findAvailableCourier(couriers);

                if (courier == null) {
                    // All couriers are full — remaining orders cannot be assigned
                    while (i < clientOrders.size()) {
                        unassignedOrderIds.add(clientOrders.get(i).getOrderId());
                        i++;
                    }
                    break;
                }

                // Fill this courier with as many orders as it can carry
                // sequenceIndex starts at 1 for each ride (1, 2, 3 ...)
                List<AssignedOrder> batch = new ArrayList<>();
                int sequenceIndex = 1;

                while (i < clientOrders.size() && courier.getRemainingCapacity() > 0) {
                    InputOrder  source      = clientOrders.get(i);
                    AssignedOrder assigned  = AssignedOrder.fromInputOrder(source, sequenceIndex);
                    batch.add(assigned);
                    courier.reduceRemainingCapacity(1);  // each parcel = 1 unit of capacity
                    sequenceIndex++;
                    i++;
                }

                // Create the Ride and add it to the result list
                String rideId = "R" + rideCounter++;
                Ride   ride   = new Ride(rideId, courier.getCourierId(), clientId, batch);
                rides.add(ride);

                System.out.println("  Planned " + ride);
            }
        }

        return new PlanningResult(rides, unassignedOrderIds);
    }

    /**
     * Finds the first courier in the list that still has remaining capacity > 0.
     * Returns null if no courier has space left.
     *
     * Simple linear search — perfectly sufficient for this project.
     */
    private Courier findAvailableCourier(List<Courier> couriers) {
        for (Courier courier : couriers) {
            if (courier.getRemainingCapacity() > 0) {
                return courier;
            }
        }
        return null;
    }

    // ====================================================================
    // Inner class: PlanningResult
    //
    // Groups the two return values of plan() into one object.
    // An inner class is a class defined inside another class — it can only
    // be used in combination with PlanningService.
    // ====================================================================
    public static class PlanningResult {

        private final List<Ride>   rides;
        private final List<String> unassignedOrderIds;

        public PlanningResult(List<Ride> rides, List<String> unassignedOrderIds) {
            this.rides              = rides;
            this.unassignedOrderIds = unassignedOrderIds;
        }

        public List<Ride>   getRides()               { return rides; }
        public List<String> getUnassignedOrderIds()  { return unassignedOrderIds; }
    }
}
