package com.example.bridge;

public class AssembleWorkshop implements Workshop {
    private String name;

    public AssembleWorkshop(String name) {
        this.name = name;
    }

    @Override
    public void work() {
        System.out.println("Assembled at " + name);
    }
}
