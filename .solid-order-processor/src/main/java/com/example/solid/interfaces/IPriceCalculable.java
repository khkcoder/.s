package com.example.solid.interfaces;

import com.example.solid.models.Order;

public interface IPriceCalculable {
    double calculatePrice(Order order);
}
