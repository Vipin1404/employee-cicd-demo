
package com.example.employeecicd.test;

import com.example.employeecicd.controller.EmployeeController;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnEmployees() throws Exception {

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Employee API is running successfully!"));
    }

    @Test
    void shouldReturnEmployeeById() throws Exception {

        mockMvc.perform(get("/api/employees/101"))
                .andExpect(status().isOk())
                .andExpect(content().string("Employee ID: 101"));
    }
}
