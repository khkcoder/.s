package com.example.solid.processor;

import com.example.solid.interfaces.IValidatable;
import com.example.solid.interfaces.IPriceCalculable;
import com.example.solid.interfaces.ISavable;
import com.example.solid.interfaces.INotifiable;
import com.example.solid.interfaces.ILogger;
import com.example.solid.models.Order;

/**
 * Concrete processor for physical orders. Could handle inventory, shipping, etc.
 */
public class PhysicalOrderProcessor extends OrderProcessor {

    public PhysicalOrderProcessor(IValidatable validator, IPriceCalculable priceCalculator, ISavable repository, INotifiable notifier, ILogger logger) {
        super(validator, priceCalculator, repository, notifier, logger);
    }

    @Override
    public void process(Order order) {
        super.process(order);
        // Physical-specific: arrange shipping (simulated)
        System.out.println("[PhysicalOrderProcessor] Scheduling shipment for order: " + order.getId());
    }
}
