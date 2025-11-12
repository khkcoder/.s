package com.example.solid.interfaces;

import com.example.solid.models.Order;

public interface IValidatable {
    boolean validate(Order order);
}
