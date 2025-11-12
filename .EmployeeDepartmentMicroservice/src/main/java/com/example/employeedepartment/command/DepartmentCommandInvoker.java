package com.example.employeedepartment.command;

import org.springframework.stereotype.Component;

@Component
public class DepartmentCommandInvoker {
    public Object executeCommand(Command command) {
        return command.execute();
    }
}