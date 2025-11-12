package com.example.hr;

import com.example.hr.config.AppConfig;
import com.example.hr.service.EmployeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        EmployeeService service = context.getBean(EmployeeService.class);
        service.displayEmployees();

        context.close();
    }
}
