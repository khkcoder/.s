package com.example.solid.interfaces;

import com.example.solid.models.Order;

public interface INotifiable {
    void notifyCustomer(Order order, double finalPrice);
}
