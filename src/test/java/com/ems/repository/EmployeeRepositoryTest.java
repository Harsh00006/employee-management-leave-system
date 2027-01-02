package com.ems.repository;

import com.ems.model.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EntityManager entityManager;

    @Test
    void testEmployeeCrudOperations() {

        // CREATE
        Employee employee = new Employee();
        employee.setName("Rahul");
        employee.setDepartment("IT");

        Employee savedEmployee =
                employeeRepository.saveAndFlush(employee);

        int employeeId = savedEmployee.getId();

        assertTrue(employeeId > 0);

        System.out.println("Generated ID: " + employeeId);

        entityManager.clear();

        // READ
        Optional<Employee> result =
                employeeRepository.findById(employeeId);

        assertTrue(result.isPresent());

        Employee retrievedEmployee = result.get();

        assertEquals("Rahul", retrievedEmployee.getName());

        // UPDATE
        retrievedEmployee.setName("Rahul Sharma");

        employeeRepository.flush();

        assertEquals(
                "Rahul Sharma",
                employeeRepository.findById(employeeId)
                        .orElseThrow()
                        .getName()
        );

        // DELETE
        employeeRepository.deleteById(employeeId);

        employeeRepository.flush();

        assertFalse(
                employeeRepository.existsById(employeeId)
        );
    }
}