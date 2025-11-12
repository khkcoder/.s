package com.example.factory;

public class FactoryMethodDemo {
    public static void main(String[] args) {
        PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();

        Pizza pizza = nyStore.orderPizza("cheese");
        System.out.println("Your " + pizza.getName() + " is ready!\n");

        pizza = chicagoStore.orderPizza("cheese");
        System.out.println("Your " + pizza.getName() + " is ready!");
    }
}
