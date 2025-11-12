package com.example.composite;

/**
 * Component interface for Composite Pattern.
 * Both IndividualEmployee (leaf) and Manager (composite) implement this.
 */
public interface Employee {
    String getName();
    String getRole();
    double getSalary();

    // For composite behaviour
    void add(Employee e);
    void remove(Employee e);
    java.util.List<Employee> getSubordinates();

    // Utility to print hierarchy from this node
    void print(String indent);
}
