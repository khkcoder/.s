package com.example.carabstractfactory;

public class AbstractFactoryCarDemo {
    public static void main(String[] args) {
        // North America Cars
        CarFactory naFactory = new NorthAmericaFactory();
        System.out.println("--- North America Car Factory ---");
        Car naCar = naFactory.createCar();
        Specification naSpec = naFactory.createSpecification();
        naCar.display();
        naSpec.showSpecs();

        System.out.println();

        // Europe Cars
        CarFactory euFactory = new EuropeFactory();
        System.out.println("--- Europe Car Factory ---");
        Car euCar = euFactory.createCar();
        Specification euSpec = euFactory.createSpecification();
        euCar.display();
        euSpec.showSpecs();
    }
}
