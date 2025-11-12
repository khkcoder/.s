package com.example.employeedepartment.command;

import com.example.employeedepartment.service.EmployeeService;

public class ShowEmployeesCommand implements Command {
    private EmployeeService employeeService;
    private String department;

    public ShowEmployeesCommand(EmployeeService employeeService, String department) {
        this.employeeService = employeeService;
        this.department = department;
    }

    @Override
    public Object execute() {
        return employeeService.getEmployeesByDepartment(department);
    }
}