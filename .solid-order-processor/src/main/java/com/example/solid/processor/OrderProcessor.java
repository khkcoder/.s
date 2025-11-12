package com.example.solid.processor;

import com.example.solid.interfaces.IValidatable;
import com.example.solid.interfaces.IPriceCalculable;
import com.example.solid.interfaces.ISavable;
import com.example.solid.interfaces.INotifiable;
import com.example.solid.interfaces.ILogger;
import com.example.solid.models.Order;

/**
 * High-level OrderProcessor coordinates responsibilities but depends on abstractions (interfaces).
 * This class follows SRP (orchestrates but does not implement details), DIP (depends on interfaces),
 * and OCP (specific behavior can be provided by different implementations/injections).
 */
public class OrderProcessor implements IOrderProcessor {

    private final IValidatable validator;
    private final IPriceCalculable priceCalculator;
    private final ISavable repository;
    private final INotifiable notifier;
    private final ILogger logger;

    public OrderProcessor(IValidatable validator,
                          IPriceCalculable priceCalculator,
                          ISavable repository,
                          INotifiable notifier,
                          ILogger logger) {
        this.validator = validator;
        this.priceCalculator = priceCalculator;
        this.repository = repository;
        this.notifier = notifier;
        this.logger = logger;
    }

    @Override
    public void process(Order order) {
        logger.info("Starting processing for order: " + (order != null ? order.getId() : "null"));

        if (!validator.validate(order)) {
            logger.error("Order validation failed for order: " + (order != null ? order.getId() : "null"));
            return;
        }

        double finalPrice = priceCalculator.calculatePrice(order);
        logger.info("Calculated final price: " + finalPrice);

        repository.save(order, finalPrice);
        logger.info("Order saved: " + order.getId());

        notifier.notifyCustomer(order, finalPrice);
        logger.info("Notification sent for order: " + order.getId());
    }
}
