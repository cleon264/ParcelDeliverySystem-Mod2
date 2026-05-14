package com.delivery.planning;

import java.io.IOException;
import java.util.List;

import com.delivery.planning.model.AssignedOrder;
import com.delivery.planning.model.Courier;
import com.delivery.planning.model.InputOrder;
import com.delivery.planning.model.Ride;
import com.delivery.planning.service.PlannerService;
import com.delivery.planning.service.SharedStore;

/**
 * Module 2 - Delivery Planning and Courier Assignment.
 *
 * One run = one batch. The module reads orders_input.json and couriers.json,
 * assigns orders to couriers, and writes orders_planned.json.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        SharedStore store = new SharedStore();
        System.out.println("=== Module 2: Delivery Planning ===");
        System.out.println("Shared folder: " + store.getSharedDir().toAbsolutePath());

        SharedStore.InputBatch batch = store.loadInputBatch();
        List<Courier> couriers = store.loadCouriers();
        List<InputOrder> orders = batch.orders;

        System.out.println();
        System.out.println("Read batch       : " + batch.batchId);
        System.out.println("Orders to plan   : " + orders.size());
        System.out.println("Available couriers: " + couriers.size());

        PlannerService planner = new PlannerService();
        PlannerService.Plan plan = planner.plan(orders, couriers);

        System.out.println();
        System.out.println("Planned " + plan.rides.size() + " ride(s):");
        for (Ride r : plan.rides) {
            System.out.println("  " + r.getRideId()
                    + "  courier=" + r.getCourierId()
                    + "  client=" + r.getBusinessClientId()
                    + "  orders=" + assignedOrderIds(r));
        }
        if (!plan.unassignedOrderIds.isEmpty()) {
            System.out.println();
            System.out.println("WARNING: " + plan.unassignedOrderIds.size()
                    + " order(s) could not be assigned (no courier left): "
                    + plan.unassignedOrderIds);
        }

        store.savePlanned(batch.batchId, plan.rides, plan.unassignedOrderIds);
        System.out.println();
        System.out.println("Wrote " + store.getSharedDir().resolve("orders_planned.json"));
    }

    private static String assignedOrderIds(Ride r) {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (AssignedOrder ao : r.getAssignedOrders()) {
            if (!first) sb.append(", ");
            sb.append(ao.getSource().getOrderId());
            first = false;
        }
        return sb.append(']').toString();
    }
}
