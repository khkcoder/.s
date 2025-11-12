package com.example.solid.processor;

import com.example.solid.interfaces.IValidatable;
import com.example.solid.interfaces.IPriceCalculable;
import com.example.solid.interfaces.ISavable;
import com.example.solid.interfaces.INotifiable;
import com.example.solid.interfaces.ILogger;
import com.example.solid.models.Order;

/**
 * Concrete processor for digital orders. It can have additional behavior unique to digital orders
 * (e.g., immediate download link generation) but still conforms to IOrderProcessor.
 */
public class DigitalOrderProcessor extends OrderProcessor {

    public DigitalOrderProcessor(IValidatable validator, IPriceCalculable priceCalculator, ISavable repository, INotifiable notifier, ILogger logger) {
        super(validator, priceCalculator, repository, notifier, logger);
    }

    @Override
    public void process(Order order) {
        super.process(order);
        // Digital-specific: grant download or license (simulated)
        System.out.println("[DigitalOrderProcessor] Granting digital access for order: " + order.getId());
    }
}
