package com.example.solid.interfaces;

import com.example.solid.models.Order;

public interface ISavable {
    void save(Order order, double finalPrice);
}
