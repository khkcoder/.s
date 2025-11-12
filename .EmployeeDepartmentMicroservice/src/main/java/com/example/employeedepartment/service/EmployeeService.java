package com.example.employeedepartment.service;

import com.example.employeedepartment.model.Employee;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

@Service
public class EmployeeService {

    private List<Employee> employees = Arrays.asList(
            new Employee(1, "Tejas", "Developer", "IT"),
            new Employee(2, "Pallavi", "Tester", "IT"),
            new Employee(3, "Rohit", "HR Executive", "HR"),
            new Employee(4, "Sneha", "Accountant", "Finance")
    );

    public List<Employee> getEmployeesByDepartment(String department) {
        return employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }
}