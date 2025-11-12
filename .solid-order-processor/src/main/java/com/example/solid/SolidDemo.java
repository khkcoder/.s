package com.example.solid;

import com.example.solid.factory.OrderProcessorFactory;
import com.example.solid.interfaces.IValidatable;
import com.example.solid.interfaces.IPriceCalculable;
import com.example.solid.interfaces.ISavable;
import com.example.solid.interfaces.INotifiable;
import com.example.solid.interfaces.ILogger;
import com.example.solid.models.Order;
import com.example.solid.validators.OrderValidator;
import com.example.solid.pricing.PriceCalculator;
import com.example.solid.repository.OrderRepository;
import com.example.solid.notifier.EmailNotifier;
import com.example.solid.logger.ConsoleLogger;
import com.example.solid.processor.IOrderProcessor;

public class SolidDemo {

    public static void main(String[] args) {
        // Create concrete implementations
        IValidatable validator = new OrderValidator();
        IPriceCalculable priceCalculator = new PriceCalculator();
        ISavable repository = new OrderRepository("orders_storage.txt");
        INotifiable notifier = new EmailNotifier();
        ILogger logger = new ConsoleLogger();

        // Example orders
        Order digitalOrder = new Order("ORD-1001", "alice@example.com", 50.0, Order.OrderType.DIGITAL, 10.0);
        Order physicalOrder = new Order("ORD-1002", "bob@example.com", 200.0, Order.OrderType.PHYSICAL, 5.0);

        // Use factory to obtain processor without changing OrderProcessor
        IOrderProcessor digitalProcessor = OrderProcessorFactory.createProcessorFor(digitalOrder, validator, priceCalculator, repository, notifier, logger);
        IOrderProcessor physicalProcessor = OrderProcessorFactory.createProcessorFor(physicalOrder, validator, priceCalculator, repository, notifier, logger);

        System.out.println("\n--- Processing Digital Order ---");
        digitalProcessor.process(digitalOrder);

        System.out.println("\n--- Processing Physical Order ---");
        physicalProcessor.process(physicalOrder);
    }
}
