package com.ems.controller;

import com.ems.model.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private List<Employee> getSampleEmployees() {
        return List.of(
                new Employee(101, "Rahul", "IT"),
                new Employee(102, "Amit", "HR"),
                new Employee(103, "Priya", "IT"),
                new Employee(104, "Neha", "Finance"),
                new Employee(105, "Rohit", "HR")
        );
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees(
            @RequestParam(required = false, name = "department")
            String department) {

        List<Employee> employees = getSampleEmployees();

        if (department == null) {
            return ResponseEntity.ok(employees);
        }

        List<Employee> filteredEmployees = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getDepartment().equalsIgnoreCase(department)) {
                filteredEmployees.add(employee);
            }
        }

        return ResponseEntity.ok(filteredEmployees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable("id") int id) {

        for (Employee employee : getSampleEmployees()) {
            if (employee.getId() == id) {
                return ResponseEntity.ok(employee);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(
            @RequestBody Employee employee) {

        if (employee.getId() <= 0
                || employee.getName() == null
                || employee.getName().isBlank()
                || employee.getDepartment() == null
                || employee.getDepartment().isBlank()) {

            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(employee);
    }
}