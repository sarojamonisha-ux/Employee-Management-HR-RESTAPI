package com.example.employee.Employee_Management_HR_RESTAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.employee.Employee_Management_HR_RESTAPI","controller","model"})
public class App {
    public static void main(String[] args) {
    	System.out.println("Spring Boot Application Started...");
    	SpringApplication.run(App.class, args);
    }
}
