package com.example.solid.notifier;

import com.example.solid.interfaces.INotifiable;
import com.example.solid.models.Order;

public class EmailNotifier implements INotifiable {

    @Override
    public void notifyCustomer(Order order, double finalPrice) {
        // Simulated email send
        System.out.println("[EmailNotifier] Sending email to " + order.getCustomerEmail()
                + " - Your order " + order.getId() + " has been processed. Total: " + finalPrice);
    }
}
