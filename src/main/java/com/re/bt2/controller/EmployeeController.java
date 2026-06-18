package com.re.bt2.controller;

import com.re.bt2.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @GetMapping
    public List<Employee> getList() {
        return List.of(
                new Employee(1L, "Nguyễn Văn A", 1500000.0),
                new Employee(3L, "Nguyễn Văn B", 1500000.0),
                new Employee(2L, "Nguyễn Văn C", 1500000.0)
        );
    }
}
