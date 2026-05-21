package com.delivery.planning.model;

import java.time.LocalDateTime;

import com.delivery.planning.enums.OrderType;

public class InputOrder {

    private String orderId;
    private String businessClientId;
    private OrderType orderType;
    private LocalDateTime pickupTimestamp;
    private LocalDateTime deliveryTimestamp;
    private Location pickupLocation;
    private Location deliveryLocation;
    private String endCustomerName;
    private String endCustomerAddress;

    public InputOrder() {
    }

    public String getOrderId() {
        return orderId;
    }

    public String getBusinessClientId() {
        return businessClientId;
    }

    public OrderType getOrderType() {
        return orderType;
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

    public void setBusinessClientId(String businessClientId) {
        this.businessClientId = businessClientId;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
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
