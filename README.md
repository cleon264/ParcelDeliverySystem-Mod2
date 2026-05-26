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

