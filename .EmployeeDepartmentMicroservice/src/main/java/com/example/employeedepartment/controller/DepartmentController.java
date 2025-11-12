package com.example.employeedepartment.controller;

import com.example.employeedepartment.command.DepartmentCommandInvoker;
import com.example.employeedepartment.command.ShowEmployeesCommand;
import com.example.employeedepartment.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentCommandInvoker invoker;

    @GetMapping("/{dept}/employees")
    public Object getEmployeesByDepartment(@PathVariable("dept") String dept) {
        ShowEmployeesCommand command = new ShowEmployeesCommand(employeeService, dept);
        return invoker.executeCommand(command);
    }
}