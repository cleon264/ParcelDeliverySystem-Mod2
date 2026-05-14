package com.delivery.planning.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * An order that has been placed onto a ride.
 * Status starts as "assigned" - execution module (Module 3) updates it later.
 */
public class AssignedOrder {

    private final InputOrder source;
    private final int sequenceIndex;
    private final String status;

    public AssignedOrder(InputOrder source, int sequenceIndex, String status) {
        this.source = source;
        this.sequenceIndex = sequenceIndex;
        this.status = status;
    }

    public InputOrder getSource()      { return source;        }
    public int getSequenceIndex()      { return sequenceIndex; }
    public String getStatus()          { return status;        }

    public Map<String, Object> toMap() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("orderId", source.getOrderId());
        m.put("sequenceIndex", sequenceIndex);
        m.put("status", status);
        m.put("pickupTimestamp", source.getPickupTimestamp());
        m.put("deliveryTimestamp", source.getDeliveryTimestamp());
        m.put("pickupLocation",
                source.getPickupLocation() == null ? null : source.getPickupLocation().toMap());
        m.put("deliveryLocation",
                source.getDeliveryLocation() == null ? null : source.getDeliveryLocation().toMap());
        m.put("endCustomerName",    source.getEndCustomerName());
        m.put("endCustomerAddress", source.getEndCustomerAddress());
        return m;
    }
}
