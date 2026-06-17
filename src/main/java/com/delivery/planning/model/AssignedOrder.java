package com.delivery.planning.model;

import com.delivery.planning.enums.OrderStatus;
import java.time.LocalDateTime;

/**
 * Represents one order as it appears inside a Ride in orders_planned.json.
 *
 * This is NOT the same as InputOrder. When Module 2 assigns an order to a ride,
 * it creates an AssignedOrder that contains the key fields from the InputOrder
 * PLUS two new fields added by Module 2:
 *   - sequenceIndex  (the delivery order within the ride: 1, 2, 3 ...)
 *   - status         (always "assigned" when Module 2 writes it)
 *
 * Exact JSON structure inside orders_planned.json:
 * {
 *   "orderId":           "O1",
 *   "sequenceIndex":     1,
 *   "status":            "assigned",
 *   "pickupTimestamp":   "2026-05-26T10:00:00",
 *   "deliveryTimestamp": "2026-05-26T11:30:00",
 *   "pickupLocation":    {"name": "Warehouse A",    "lat": 50.1109, "lon": 8.6821},
 *   "deliveryLocation":  {"name": "Frankfurt West", "lat": 50.1163, "lon": 8.6540},
 *   "endCustomerName":   "Anna Meyer",
 *   "endCustomerAddress":"Mainzer Landstrasse 50, Frankfurt"
 * }
 */
public class AssignedOrder {

    private String        orderId;
    private int           sequenceIndex;
    private OrderStatus   status;
    private LocalDateTime pickupTimestamp;
    private LocalDateTime deliveryTimestamp;
    private Location      pickupLocation;
    private Location      deliveryLocation;
    private String        endCustomerName;
    private String        endCustomerAddress;

    // No-arg constructor — required by Jackson
    public AssignedOrder() {}

    /**
     * Build an AssignedOrder directly from an InputOrder.
     * Called by PlanningService when assigning orders to a ride.
     *
     * @param source        the original order from orders_input.json
     * @param sequenceIndex the position in the ride (1-based)
     */
    public static AssignedOrder fromInputOrder(InputOrder source, int sequenceIndex) {
        AssignedOrder ao = new AssignedOrder();
        ao.orderId           = source.getOrderId();
        ao.sequenceIndex     = sequenceIndex;
        ao.status            = OrderStatus.ASSIGNED;   // Module 2 always sets this
        ao.pickupTimestamp   = source.getPickupTimestamp();
        ao.deliveryTimestamp = source.getDeliveryTimestamp();
        ao.pickupLocation    = source.getPickupLocation();
        ao.deliveryLocation  = source.getDeliveryLocation();
        ao.endCustomerName   = source.getEndCustomerName();
        ao.endCustomerAddress = source.getEndCustomerAddress();
        return ao;
    }

    // --- Getters ---
    public String        getOrderId()           { return orderId; }
    public int           getSequenceIndex()     { return sequenceIndex; }
    public OrderStatus   getStatus()            { return status; }
    public LocalDateTime getPickupTimestamp()   { return pickupTimestamp; }
    public LocalDateTime getDeliveryTimestamp() { return deliveryTimestamp; }
    public Location      getPickupLocation()    { return pickupLocation; }
    public Location      getDeliveryLocation()  { return deliveryLocation; }
    public String        getEndCustomerName()   { return endCustomerName; }
    public String        getEndCustomerAddress(){ return endCustomerAddress; }

    // --- Setters (needed by Jackson) ---
    public void setOrderId(String orderId)                      { this.orderId = orderId; }
    public void setSequenceIndex(int sequenceIndex)             { this.sequenceIndex = sequenceIndex; }
    public void setStatus(OrderStatus status)                   { this.status = status; }
    public void setPickupTimestamp(LocalDateTime ts)            { this.pickupTimestamp = ts; }
    public void setDeliveryTimestamp(LocalDateTime ts)          { this.deliveryTimestamp = ts; }
    public void setPickupLocation(Location loc)                 { this.pickupLocation = loc; }
    public void setDeliveryLocation(Location loc)               { this.deliveryLocation = loc; }
    public void setEndCustomerName(String name)                 { this.endCustomerName = name; }
    public void setEndCustomerAddress(String addr)              { this.endCustomerAddress = addr; }

    @Override
    public String toString() {
        return "[" + sequenceIndex + "] " + orderId + " -> " + endCustomerName;
    }
}
