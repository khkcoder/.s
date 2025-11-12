package com.example.composite;

import java.util.Collections;
import java.util.List;

public class IndividualEmployee implements Employee {
    private final String name;
    private final String role;
    private final double salary;

    public IndividualEmployee(String name, String role, double salary) {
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

    // Leaf: no subordinates; add/remove do nothing or throw UnsupportedOperationException
    @Override
    public void add(Employee e) {
        throw new UnsupportedOperationException("Individual employee cannot have subordinates.");
    }

    @Override
    public void remove(Employee e) {
        throw new UnsupportedOperationException("Individual employee cannot have subordinates.");
    }

    @Override
    public List<Employee> getSubordinates() {
        return Collections.emptyList();
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "- " + name + " [" + role + "] Salary: " + salary);
    }
}
