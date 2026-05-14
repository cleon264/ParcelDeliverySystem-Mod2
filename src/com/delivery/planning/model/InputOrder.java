package com.delivery.planning.model;

import java.util.Map;

import com.delivery.planning.util.Json;

/**
 * A delivery order as read from orders_input.json (Module 1 output).
 * Only the subset of fields needed for planning is exposed.
 */
public class InputOrder {

    private String   orderId;
    private String   businessClientId;
    private String   orderType;
    private String   pickupTimestamp;
    private String   deliveryTimestamp;
    private Location pickupLocation;
    private Location deliveryLocation;
    private String   endCustomerName;
    private String   endCustomerAddress;

    public String   getOrderId()             { return orderId;             }
    public String   getBusinessClientId()    { return businessClientId;    }
    public String   getOrderType()           { return orderType;           }
    public String   getPickupTimestamp()     { return pickupTimestamp;     }
    public String   getDeliveryTimestamp()   { return deliveryTimestamp;   }
    public Location getPickupLocation()      { return pickupLocation;      }
    public Location getDeliveryLocation()    { return deliveryLocation;    }
    public String   getEndCustomerName()     { return endCustomerName;     }
    public String   getEndCustomerAddress()  { return endCustomerAddress;  }

    public static InputOrder fromMap(Map<String, Object> m) {
        InputOrder o = new InputOrder();
        o.orderId            = Json.asString(m.get("orderId"));
        o.businessClientId   = Json.asString(m.get("businessClientId"));
        o.orderType          = Json.asString(m.get("orderType"));
        o.pickupTimestamp    = Json.asString(m.get("pickupTimestamp"));
        o.deliveryTimestamp  = Json.asString(m.get("deliveryTimestamp"));
        o.pickupLocation     = Location.fromMap(Json.asObject(m.get("pickupLocation")));
        o.deliveryLocation   = Location.fromMap(Json.asObject(m.get("deliveryLocation")));
        o.endCustomerName    = Json.asString(m.get("endCustomerName"));
        o.endCustomerAddress = Json.asString(m.get("endCustomerAddress"));
        return o;
    }
}
