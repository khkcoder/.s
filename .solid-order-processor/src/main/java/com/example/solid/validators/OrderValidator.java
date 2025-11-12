package com.example.solid.validators;

import com.example.solid.interfaces.IValidatable;
import com.example.solid.models.Order;

public class OrderValidator implements IValidatable {

    @Override
    public boolean validate(Order order) {
        if (order == null) return false;
        if (order.getId() == null || order.getId().trim().isEmpty()) return false;
        if (order.getCustomerEmail() == null || !order.getCustomerEmail().contains("@")) return false;
        if (order.getBasePrice() < 0) return false;
        if (order.getDiscountPercent() < 0 || order.getDiscountPercent() > 100) return false;
        return true;
    }
}
