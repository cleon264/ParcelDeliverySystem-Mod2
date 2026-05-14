package com.delivery.planning.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.delivery.planning.model.Courier;
import com.delivery.planning.model.InputOrder;
import com.delivery.planning.model.Ride;
import com.delivery.planning.util.Json;

/** Reads and writes JSON files in the shared-data folder. */
public class SharedStore {

    public static final String DEFAULT_SHARED_DIR = "C:/dev/DeliverySystem/shared-data";

    private final Path sharedDir;

    public SharedStore() {
        String fromEnv = System.getenv("DELIVERY_SHARED_DIR");
        this.sharedDir = Paths.get(fromEnv != null && !fromEnv.isEmpty() ? fromEnv : DEFAULT_SHARED_DIR);
    }

    public Path getSharedDir() { return sharedDir; }

    // -------- couriers.json --------

    public List<Courier> loadCouriers() throws IOException {
        Path p = sharedDir.resolve("couriers.json");
        if (!Files.exists(p)) {
            throw new IOException("couriers.json not found in " + sharedDir.toAbsolutePath());
        }
        Map<String, Object> root = Json.asObject(Json.readFile(p));
        List<Object> arr = Json.asArray(root.get("couriers"));
        List<Courier> out = new ArrayList<>();
        for (Object o : arr) out.add(Courier.fromMap(Json.asObject(o)));
        return out;
    }

    // -------- orders_input.json --------

    public InputBatch loadInputBatch() throws IOException {
        Path p = sharedDir.resolve("orders_input.json");
        if (!Files.exists(p)) {
            throw new IOException("orders_input.json not found in " + sharedDir.toAbsolutePath()
                    + " - has Module 1 run yet?");
        }
        Map<String, Object> root = Json.asObject(Json.readFile(p));
        String batchId = Json.asString(root.get("batchId"));
        List<Object> arr = Json.asArray(root.get("orders"));
        List<InputOrder> orders = new ArrayList<>();
        for (Object o : arr) orders.add(InputOrder.fromMap(Json.asObject(o)));
        return new InputBatch(batchId, orders);
    }

    // -------- orders_planned.json --------

    public void savePlanned(String batchId, List<Ride> rides, List<String> unassignedOrderIds) throws IOException {
        Path p = sharedDir.resolve("orders_planned.json");
        Map<String, Object> root = new LinkedHashMap<>();
        root.put("batchId", batchId);
        root.put("generatedAt", java.time.LocalDateTime.now().toString());
        List<Object> ridesArr = new ArrayList<>();
        for (Ride r : rides) ridesArr.add(r.toMap());
        root.put("rides", ridesArr);
        root.put("unassignedOrders", unassignedOrderIds == null
                ? new ArrayList<>() : new ArrayList<Object>(unassignedOrderIds));
        Json.writeFile(p, root);
    }

    /** Tiny container - Java 8 friendly (no records). */
    public static final class InputBatch {
        public final String batchId;
        public final List<InputOrder> orders;
        public InputBatch(String batchId, List<InputOrder> orders) {
            this.batchId = batchId;
            this.orders = orders;
        }
    }
}
