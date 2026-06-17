package com.delivery.planning;

import com.delivery.planning.model.AssignedOrder;
import com.delivery.planning.model.Courier;
import com.delivery.planning.model.InputOrder;
import com.delivery.planning.model.Ride;
import com.delivery.planning.service.PlanningService;
import com.delivery.planning.service.PlanningService.PlanningResult;
import com.delivery.planning.service.SharedStore;

import java.io.IOException;
import java.util.List;

/**
 * Entry point for Module 2 — Delivery Planning.
 *
 * Execution order:
 *   1. Load orders_input.json  (created by Module 1)
 *   2. Load couriers.json
 *   3. Run PlanningService to assign orders to couriers
 *   4. Save result to orders_planned.json  (read by Module 3)
 *   5. Print a summary to the console
 */
public class Main {

    public static void main(String[] args) throws IOException {

        System.out.println("==============================================");
        System.out.println("   Module 2 — Delivery Planning Service");
        System.out.println("==============================================");

        SharedStore store = new SharedStore();

        // --- Load input data ---
        System.out.println("\n[1] Loading orders_input.json ...");
        List<InputOrder> orders = store.loadInputOrders();
        System.out.println("    -> " + orders.size() + " order(s) loaded.");

        System.out.println("[2] Loading couriers.json ...");
        List<Courier> couriers = store.loadCouriers();
        System.out.println("    -> " + couriers.size() + " courier(s) loaded.");

        // Guard: nothing to do if there are no orders or couriers
        if (orders.isEmpty()) {
            System.out.println("\nNo orders found. Has Module 1 run yet? Exiting.");
            return;
        }
        if (couriers.isEmpty()) {
            System.out.println("\nNo couriers available. Cannot plan. Exiting.");
            return;
        }

        // --- Run planning ---
        System.out.println("\n[3] Running planning algorithm ...");
        PlanningService planningService = new PlanningService();
        PlanningResult  result          = planningService.plan(orders, couriers);

        List<Ride>   rides      = result.getRides();
        List<String> unassigned = result.getUnassignedOrderIds();

        // --- Save result ---
        System.out.println("\n[4] Saving orders_planned.json ...");
        store.saveOrdersPlanned(rides, unassigned);
        System.out.println("    -> Saved to: "
                + store.getSharedDir().toAbsolutePath() + "/orders_planned.json");

        // --- Print summary ---
        System.out.println("\n==============================================");
        System.out.println("   Planning Summary");
        System.out.println("==============================================");

        for (Ride ride : rides) {
            System.out.println("\n  Ride ID  : " + ride.getRideId());
            System.out.println("  Courier  : " + ride.getCourierId());
            System.out.println("  Client   : " + ride.getBusinessClientId());
            System.out.println("  Orders   :");
            for (AssignedOrder ao : ride.getAssignedOrders()) {
                System.out.println("    [" + ao.getSequenceIndex() + "] "
                        + ao.getOrderId() + " -> " + ao.getEndCustomerName()
                        + " (" + ao.getDeliveryLocation().getName() + ")");
            }
        }

        if (!unassigned.isEmpty()) {
            System.out.println("\n  WARNING — Could not assign the following orders");
            System.out.println("  (all couriers were at full capacity):");
            for (String id : unassigned) {
                System.out.println("    - " + id);
            }
        } else {
            System.out.println("\n  All orders assigned successfully.");
        }

        System.out.println("\n==============================================");
        System.out.println("   Done. Module 3 can now run.");
        System.out.println("==============================================");
    }
}
