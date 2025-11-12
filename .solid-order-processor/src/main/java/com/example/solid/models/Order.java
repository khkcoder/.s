package com.example.solid.models;

public class Order {
    public enum OrderType { DIGITAL, PHYSICAL }

    private String id;
    private String customerEmail;
    private double basePrice;
    private OrderType type;
    private double discountPercent;

    public Order(String id, String customerEmail, double basePrice, OrderType type, double discountPercent) {
        this.id = id;
        this.customerEmail = customerEmail;
        this.basePrice = basePrice;
        this.type = type;
        this.discountPercent = discountPercent;
    }

    public String getId() { return id; }
    public String getCustomerEmail() { return customerEmail; }
    public double getBasePrice() { return basePrice; }
    public OrderType getType() { return type; }
    public double getDiscountPercent() { return discountPercent; }
}
