package com.example.solid.repository;

import com.example.solid.interfaces.ISavable;
import com.example.solid.models.Order;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class OrderRepository implements ISavable {

    private final String storageFile;

    public OrderRepository(String storageFile) {
        this.storageFile = storageFile;
    }

    @Override
    public void save(Order order, double finalPrice) {
        // Simulate save to DB by appending to a file
        try (FileWriter fw = new FileWriter(storageFile, true)) {
            fw.write(LocalDateTime.now() + " | OrderID: " + order.getId() +
                     " | Type: " + order.getType() +
                     " | FinalPrice: " + finalPrice +
                     " | Customer: " + order.getCustomerEmail() + "\n");
        } catch (IOException e) {
            throw new RuntimeException("Failed to save order: " + e.getMessage(), e);
        }
    }
}
