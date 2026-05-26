package com.delivery.planning.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

import com.delivery.planning.model.Courier;
import com.delivery.planning.model.InputOrder;
import com.delivery.planning.model.Ride;
import com.delivery.planning.model.files.CouriersFile;
import com.delivery.planning.model.files.OrdersInputFile;
import com.delivery.planning.model.files.OrdersPlannedFile;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class SharedStore {

    public static final String DEFAULT_SHARED_DIR = "C:/dev/DeliverySystem/shared-data";

    private final Path sharedDir;
    private final ObjectMapper mapper;

    public SharedStore() {
        String fromEnv = System.getenv("DELIVERY_SHARED_DIR");
        this.sharedDir = Paths.get(fromEnv != null && !fromEnv.isEmpty() ? fromEnv : DEFAULT_SHARED_DIR);
        this.mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .enable(SerializationFeature.INDENT_OUTPUT)
                .setSerializationInclusion(JsonInclude.Include.NON_NULL);
    }

    public Path getSharedDir() {
        return sharedDir;
    }

    public List<Courier> loadCouriers() throws IOException {
        Path path = sharedDir.resolve("couriers.json");
        if (!Files.exists(path)) {
            throw new IOException("couriers.json not found in " + sharedDir.toAbsolutePath());
        }
        CouriersFile file = mapper.readValue(path.toFile(), CouriersFile.class);
        return file.getCouriers() == null ? Collections.emptyList() : file.getCouriers();
    }

    public List<InputOrder> loadInputOrders() throws IOException {
        Path path = sharedDir.resolve("orders_input.json");
        if (!Files.exists(path)) {
            throw new IOException("orders_input.json not found in " + sharedDir.toAbsolutePath()
                    + " - has Module 1 run yet?");
        }
        OrdersInputFile file = mapper.readValue(path.toFile(), OrdersInputFile.class);
        return file.getOrders() == null ? Collections.emptyList() : file.getOrders();
    }

    public void saveOrdersPlanned(List<Ride> rides, List<String> unassignedOrderIds) throws IOException {
        Path path = sharedDir.resolve("orders_planned.json");
        Files.createDirectories(path.getParent());
        OrdersPlannedFile file = new OrdersPlannedFile();
        file.setRides(rides);
        file.setUnassignedOrders(unassignedOrderIds);
        mapper.writeValue(path.toFile(), file);
    }
}
