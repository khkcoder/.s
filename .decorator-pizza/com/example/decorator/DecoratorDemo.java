package com.example.decorator;

public class DecoratorDemo {
    public static void main(String[] args) {
        Pizza basicPizza = new BasicPizza();
        System.out.println(basicPizza.getDescription() + " -> Rs." + basicPizza.getCost());

        Pizza cheesePizza = new CheeseDecorator(basicPizza);
        System.out.println(cheesePizza.getDescription() + " -> Rs." + cheesePizza.getCost());

        Pizza oliveCheesePizza = new OliveDecorator(cheesePizza);
        System.out.println(oliveCheesePizza.getDescription() + " -> Rs." + oliveCheesePizza.getCost());

        Pizza fullyLoadedPizza = new MushroomDecorator(oliveCheesePizza);
        System.out.println(fullyLoadedPizza.getDescription() + " -> Rs." + fullyLoadedPizza.getCost());
    }
}
