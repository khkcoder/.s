package com.example.bridge;

public class ProduceWorkshop implements Workshop {
    private String name;

    public ProduceWorkshop(String name) {
        this.name = name;
    }

    @Override
    public void work() {
        System.out.println("Produced at " + name);
    }
}
