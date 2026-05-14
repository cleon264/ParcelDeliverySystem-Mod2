# Module 2 — Delivery Planning and Courier Assignment

Independent Java project. Reads two JSON files from the shared folder
and writes one back.

## Responsibility

* Read `orders_input.json` (produced by Module 1) and `couriers.json` (seed).
* Group orders by business client.
* Assign orders to couriers, respecting `vehicleCapacity`.
* Enforce the rule **"all orders in one ride belong to the same business client"**.
* Write the result to `orders_planned.json`.

## Build and run

Requires JDK 8 or newer.

```bat
compile.bat
run.bat
```

The module is **batch-oriented** — one run processes one batch and exits.

## Planning strategy (also documented in the report)

```
group orders by businessClientId
for each business-client group:
    while orders remain in this group:
        pick the next unused courier
        let take = min(courier.vehicleCapacity, orders_remaining)
        create a ride with `take` orders for this courier
        if no couriers left -> remaining orders go to "unassignedOrders"
```

This is intentionally simple. It is not mathematically optimal, but it
respects all the constraints from the System Design Guidelines:

* each ride is single-client,
* `vehicleCapacity` is never exceeded,
* every courier is used at most once per batch.

## Output file shape

See `..\shared-data\README.md` for the canonical shape of `orders_planned.json`.

## Source layout

```
src\com\delivery\planning\
    Main.java
    model\
        AssignedOrder.java
        Courier.java
        InputOrder.java
        Location.java
        Ride.java
    service\
        PlannerService.java
        SharedStore.java
    util\
        Json.java
```
