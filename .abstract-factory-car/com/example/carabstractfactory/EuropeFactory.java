package com.example.carabstractfactory;

public class EuropeFactory implements CarFactory {
    @Override
    public Car createCar() {
        return new EuropeCar();
    }

    @Override
    public Specification createSpecification() {
        return new EuropeSpec();
    }
}
