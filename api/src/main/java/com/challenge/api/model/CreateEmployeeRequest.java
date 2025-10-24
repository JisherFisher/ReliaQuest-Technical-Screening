package com.challenge.api.model;

import java.time.Instant;
import lombok.Data;

/**
 * Request DTO for creating a new employee.
 */
@Data
public class CreateEmployeeRequest {
    private String firstName;
    private String lastName;
    private String fullName;
    private Integer salary;
    private Integer age;
    private String jobTitle;
    private String email;
    private Instant contractHireDate;
}
