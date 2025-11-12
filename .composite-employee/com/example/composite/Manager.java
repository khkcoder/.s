package com.example.composite;

import java.util.ArrayList;
import java.util.List;

public class Manager implements Employee {
    private final String name;
    private final String role;
    private final double salary;
    private final List<Employee> subordinates = new ArrayList<>();

    public Manager(String name, String role, double salary) {
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void add(Employee e) {
        subordinates.add(e);
    }

    @Override
    public void remove(Employee e) {
        subordinates.remove(e);
    }

    @Override
    public List<Employee> getSubordinates() {
        return java.util.Collections.unmodifiableList(subordinates);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "+ " + name + " [" + role + "] Salary: " + salary);
        for (Employee e : subordinates) {
            e.print(indent + "    ");
        }
    }

    // Convenience: compute total salary under this manager (including self)
    public double totalSalary() {
        double total = salary;
        for (Employee e : subordinates) {
            if (e instanceof Manager) {
                total += ((Manager) e).totalSalary();
            } else {
                total += e.getSalary();
            }
        }
        return total;
    }
}
