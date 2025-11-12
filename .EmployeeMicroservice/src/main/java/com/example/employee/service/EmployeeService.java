package com.example.employee.service;

import com.example.employee.model.Employee;
import org.springframework.stereotype.Service;
import java.io.FileWriter;
import java.io.IOException;

@Service
public class EmployeeService {
    private static final String FILE_PATH = "employees.txt";

    public void saveEmployee(Employee emp) {
        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            writer.write(String.format("%d,%s,%s,%s,%.2f%n",
                    emp.getEno(),
                    emp.getEname(),
                    emp.getDesignation(),
                    emp.getDeptName(),
                    emp.getSalary()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
