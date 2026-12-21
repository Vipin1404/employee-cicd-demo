package com.example.employeecicd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/employees")
@RestController
public class EmployeeController {


        @GetMapping
        public String getEmployees() {
            return "Employee API is running successfully!";
        }

        @GetMapping("/{id}")
        public String getEmployee(@PathVariable Long id) {
            return "Employee ID: " + id;
        }
    }
