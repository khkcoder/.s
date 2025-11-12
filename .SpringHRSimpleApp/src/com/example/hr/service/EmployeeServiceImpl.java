package com.example.hr.service;

import com.example.hr.model.Employee;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeServiceImpl() {
        employees.add(new Employee(1, "Tejas", "IT", 60000));
        employees.add(new Employee(2, "Pallavi", "HR", 55000));
        employees.add(new Employee(3, "Ravi", "Finance", 50000));
    }

    @Override
    public void displayEmployees() {
        System.out.println("Employee List:");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }
}
