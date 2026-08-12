package com.example.demo.Controller;

import com.example.demo.Model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @GetMapping
    public List<Employee> getAllEmployees() {
        return Arrays.asList(new Employee(1,"Nguyễn Văn A","100000"),
                new Employee(2,"Trần Thị B","200000"),
                new Employee(3,"Lê Văn C","200000")
        );
    }
}
