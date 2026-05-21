package com.delivery.planning.model;

import java.time.LocalDateTime;

import com.delivery.planning.enums.OrderStatus;

public class AssignedOrder {

    private String orderId;
    private int sequenceIndex;
    private OrderStatus status;
    private LocalDateTime pickupTimestamp;
    private LocalDateTime deliveryTimestamp;
    private Location pickupLocation;
    private Location deliveryLocation;
    private String endCustomerName;
    private String endCustomerAddress;

    public AssignedOrder() {
    }

    public static AssignedOrder of(InputOrder source, int sequenceIndex, OrderStatus status) {
        AssignedOrder ao = new AssignedOrder();
        ao.orderId = source.getOrderId();
        ao.sequenceIndex = sequenceIndex;
        ao.status = status;
        ao.pickupTimestamp = source.getPickupTimestamp();
        ao.deliveryTimestamp = source.getDeliveryTimestamp();
        ao.pickupLocation = source.getPickupLocation();
        ao.deliveryLocation = source.getDeliveryLocation();
        ao.endCustomerName = source.getEndCustomerName();
        ao.endCustomerAddress = source.getEndCustomerAddress();
        return ao;
    }

    public String getOrderId() {
        return orderId;
    }

    public int getSequenceIndex() {
        return sequenceIndex;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getPickupTimestamp() {
        return pickupTimestamp;
    }

    public LocalDateTime getDeliveryTimestamp() {
        return deliveryTimestamp;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public Location getDeliveryLocation() {
        return deliveryLocation;
    }

    public String getEndCustomerName() {
        return endCustomerName;
    }

    public String getEndCustomerAddress() {
        return endCustomerAddress;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setSequenceIndex(int sequenceIndex) {
        this.sequenceIndex = sequenceIndex;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setPickupTimestamp(LocalDateTime pickupTimestamp) {
        this.pickupTimestamp = pickupTimestamp;
    }

    public void setDeliveryTimestamp(LocalDateTime deliveryTimestamp) {
        this.deliveryTimestamp = deliveryTimestamp;
    }

    public void setPickupLocation(Location pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public void setDeliveryLocation(Location deliveryLocation) {
        this.deliveryLocation = deliveryLocation;
    }

    public void setEndCustomerName(String endCustomerName) {
        this.endCustomerName = endCustomerName;
    }

    public void setEndCustomerAddress(String endCustomerAddress) {
        this.endCustomerAddress = endCustomerAddress;
    }
}
