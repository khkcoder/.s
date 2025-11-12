package com.example.solid.pricing;

import com.example.solid.interfaces.IPriceCalculable;
import com.example.solid.models.Order;

/**
 * Generic price calculator. Behavior can be extended without modifying it
 * by providing different implementations of IPriceCalculable if needed.
 */
public class PriceCalculator implements IPriceCalculable {

    // Example tax rates: digital (0%), physical (10%)
    @Override
    public double calculatePrice(Order order) {
        double priceAfterDiscount = applyDiscount(order.getBasePrice(), order.getDiscountPercent());
        double tax = calculateTax(priceAfterDiscount, order.getType());
        return round(priceAfterDiscount + tax);
    }

    private double applyDiscount(double price, double discountPercent) {
        return price - (price * (discountPercent / 100.0));
    }

    private double calculateTax(double price, Order.OrderType type) {
        switch (type) {
            case DIGITAL:
                return 0.0; // digital goods - no tax in this example
            case PHYSICAL:
            default:
                return price * 0.10; // 10% tax for physical goods
        }
    }

    private double round(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
