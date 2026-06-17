package com.delivery.planning.model;

import com.delivery.planning.enums.OrderType;
import java.time.LocalDateTime;

/**
 * Represents one delivery order as written by Module 1 into orders_input.json.
 *
 * Exact JSON structure:
 * {
 *   "orderId":                  "O1",
 *   "businessClientId":         "BC101",
 *   "orderCreationTimestamp":   "2026-05-26T09:05:00",
 *   "orderType":                "standard",
 *   "pickupTimestamp":          "2026-05-26T10:00:00",
 *   "pickupLocation":           {"name": "Warehouse A", "lat": 50.1109, "lon": 8.6821},
 *   "deliveryLocation":         {"name": "Frankfurt West", "lat": 50.1163, "lon": 8.6540},
 *   "deliveryTimestamp":        "2026-05-26T11:30:00",
 *   "endCustomerName":          "Anna Meyer",
 *   "endCustomerAddress":       "Mainzer Landstrasse 50, Frankfurt"
 * }
 *
 * Module 2 reads these and passes them (with added sequenceIndex + status)
 * into the Ride objects it writes to orders_planned.json.
 */
public class InputOrder {

    private String        orderId;
    private String        businessClientId;
    private LocalDateTime orderCreationTimestamp;
    private OrderType     orderType;
    private LocalDateTime pickupTimestamp;
    private Location      pickupLocation;
    private Location      deliveryLocation;
    private LocalDateTime deliveryTimestamp;
    private String        endCustomerName;
    private String        endCustomerAddress;

    // No-arg constructor — required by Jackson
    public InputOrder() {}

    // --- Getters ---
    public String        getOrderId()                  { return orderId; }
    public String        getBusinessClientId()         { return businessClientId; }
    public LocalDateTime getOrderCreationTimestamp()   { return orderCreationTimestamp; }
    public OrderType     getOrderType()                { return orderType; }
    public LocalDateTime getPickupTimestamp()          { return pickupTimestamp; }
    public Location      getPickupLocation()           { return pickupLocation; }
    public Location      getDeliveryLocation()         { return deliveryLocation; }
    public LocalDateTime getDeliveryTimestamp()        { return deliveryTimestamp; }
    public String        getEndCustomerName()          { return endCustomerName; }
    public String        getEndCustomerAddress()       { return endCustomerAddress; }

    // --- Setters ---
    public void setOrderId(String orderId)                                  { this.orderId = orderId; }
    public void setBusinessClientId(String businessClientId)                { this.businessClientId = businessClientId; }
    public void setOrderCreationTimestamp(LocalDateTime ts)                 { this.orderCreationTimestamp = ts; }
    public void setOrderType(OrderType orderType)                           { this.orderType = orderType; }
    public void setPickupTimestamp(LocalDateTime pickupTimestamp)           { this.pickupTimestamp = pickupTimestamp; }
    public void setPickupLocation(Location pickupLocation)                  { this.pickupLocation = pickupLocation; }
    public void setDeliveryLocation(Location deliveryLocation)              { this.deliveryLocation = deliveryLocation; }
    public void setDeliveryTimestamp(LocalDateTime deliveryTimestamp)       { this.deliveryTimestamp = deliveryTimestamp; }
    public void setEndCustomerName(String endCustomerName)                  { this.endCustomerName = endCustomerName; }
    public void setEndCustomerAddress(String endCustomerAddress)            { this.endCustomerAddress = endCustomerAddress; }

    @Override
    public String toString() {
        return orderId + " [" + businessClientId + "] -> " + endCustomerName;
    }
}
