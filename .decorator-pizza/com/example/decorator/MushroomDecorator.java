package com.example.decorator;

public class MushroomDecorator extends PizzaDecorator {
    public MushroomDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return tempPizza.getDescription() + ", Mushrooms";
    }

    @Override
    public double getCost() {
        return tempPizza.getCost() + 25.0;
    }
}
