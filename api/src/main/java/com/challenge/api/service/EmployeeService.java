package com.challenge.api.service;

import com.challenge.api.model.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeEntity;
import java.time.Instant;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Service layer for managing employee operations.
 * Provides business logic for employee CRUD operations with in-memory storage.
 */
@Service
public class EmployeeService {

    private List<EmployeeEntity> employees = new ArrayList<>();

    // Constructor to initialize the employees list
    public EmployeeService() {
        // Initialize with mock employee data for testing
        employees.add(EmployeeEntity.builder()
                .uuid(UUID.randomUUID())
                .firstName("John")
                .lastName("Doe")
                .fullName("John Doe")
                .email("john.doe@company.com")
                .salary(75000)
                .age(30)
                .jobTitle("Software Engineer")
                .contractHireDate(Instant.now())
                .build());
        employees.add(EmployeeEntity.builder()
                .uuid(UUID.randomUUID())
                .firstName("Jane")
                .lastName("Smith")
                .fullName("Jane Smith")
                .email("jane.smith@company.com")
                .salary(85000)
                .age(28)
                .jobTitle("Senior Developer")
                .contractHireDate(Instant.now())
                .build());
        employees.add(EmployeeEntity.builder()
                .uuid(UUID.randomUUID())
                .firstName("Mike")
                .lastName("Johnson")
                .fullName("Mike Johnson")
                .email("mike.johnson@company.com")
                .salary(95000)
                .age(35)
                .jobTitle("Tech Lead")
                .contractHireDate(Instant.now())
                .build());
    }

    /**
     * Retrieves all employees
     * @return List of all employees
     */
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Retrieves an employee by UUID
     * @param uuid Employee UUID
     * @return Employee if found
     * @throws ResponseStatusException if employee not found
     */
    public Employee getEmployeeByUuid(UUID uuid) {
        return employees.stream()
                .filter(emp -> emp.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    /**
     * Creates a new employee
     * @param request Employee creation request
     * @return Created employee
     */
    public Employee createEmployee(CreateEmployeeRequest request) {
        EmployeeEntity employee = EmployeeEntity.builder()
                .uuid(UUID.randomUUID())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .fullName(request.getFullName())
                .salary(request.getSalary())
                .age(request.getAge())
                .jobTitle(request.getJobTitle())
                .email(request.getEmail())
                .contractHireDate(request.getContractHireDate() != null ? request.getContractHireDate() : Instant.now())
                .build();

        employees.add(employee);
        return employee;
    }
}
