package com.example.solid.factory;

import com.example.solid.interfaces.IValidatable;
import com.example.solid.interfaces.IPriceCalculable;
import com.example.solid.interfaces.ISavable;
import com.example.solid.interfaces.INotifiable;
import com.example.solid.interfaces.ILogger;
import com.example.solid.models.Order;
import com.example.solid.processor.DigitalOrderProcessor;
import com.example.solid.processor.PhysicalOrderProcessor;
import com.example.solid.processor.IOrderProcessor;

public class OrderProcessorFactory {

    public static IOrderProcessor createProcessorFor(Order order,
                                                     IValidatable validator,
                                                     IPriceCalculable priceCalculator,
                                                     ISavable repository,
                                                     INotifiable notifier,
                                                     ILogger logger) {
        if (order == null) throw new IllegalArgumentException("Order cannot be null");
        switch (order.getType()) {
            case DIGITAL:
                return new DigitalOrderProcessor(validator, priceCalculator, repository, notifier, logger);
            case PHYSICAL:
            default:
                return new PhysicalOrderProcessor(validator, priceCalculator, repository, notifier, logger);
        }
    }
}
