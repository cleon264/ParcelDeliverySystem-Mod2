# Module 2 - Delivery Planning and Courier Assignment

Independent Maven project. Reads `orders_input.json` and `couriers.json`,
assigns orders to couriers respecting `vehicleCapacity`, and writes
`orders_planned.json`.

## Responsibility

* Read `orders_input.json` (Module 1 output) and `couriers.json` (seed).
* Group orders by business client.
* Assign orders to couriers, respecting `vehicleCapacity`.
* Enforce the rule **"all orders in one ride belong to the same business client"**.
* Write the result to `orders_planned.json`.

## Build and run

```bat
mvnw.cmd compile
mvnw.cmd exec:java
```

One run processes one batch and exits.

## Dependencies

* `com.fasterxml.jackson.core:jackson-databind`
* `com.fasterxml.jackson.datatype:jackson-datatype-jsr310`

## Enums used by this module

| Enum          | JSON values                                  |
|---------------|----------------------------------------------|
| `OrderType`   | `standard`, `express`, `same-hour`           |
| `VehicleType` | `bike`, `car`, `van`, `truck`                |
| `OrderStatus` | `planned`, `assigned`, `accepted`, `picked_up`, `delivered`, `failed` |

This module always writes `assigned` as the initial status of every order.

## Planning strategy

```
group orders by businessClientId
for each business-client group:
    while orders remain in this group:
        pick the next unused courier
        let take = min(courier.vehicleCapacity, orders_remaining)
        create a ride with `take` orders for this courier
        if no couriers left -> remaining orders go to "unassignedOrders"
```

Intentionally simple - not mathematically optimal, but respects all constraints
from the System Design Guidelines:

* each ride is single-client,
* `vehicleCapacity` is never exceeded,
* every courier is used at most once per batch.

## Source layout

```
src\main\java\com\delivery\planning\
    Main.java
    enums\
        OrderStatus.java
        OrderType.java
        VehicleType.java
    model\
        AssignedOrder.java
        Courier.java
        InputOrder.java
        Location.java
        Ride.java
        files\
            CouriersFile.java
            OrdersInputFile.java
            OrdersPlannedFile.java
    service\
        PlannerService.java
        SharedStore.java
```
