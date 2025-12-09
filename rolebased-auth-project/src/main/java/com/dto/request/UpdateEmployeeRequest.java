package com.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
@Data
public class UpdateEmployeeRequest {

    @Size(max = 50, message = "Name cannot exceed 50 characters")
    @Pattern(
            regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$",
            message = "Name must contain letters only"
    )
    private String name;

    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    @Pattern(
            regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$",
            message = "Department must contain letters only"
    )
    private String department;

    @DecimalMin(value = "0.0", message = "Salary cannot be negative")
    private Double salary;

    @Pattern(regexp = "ADMIN|USER", message = "Role must be ADMIN or USER")
    private String role;


    @Email(message = "Invalid email format")
    private String email;

    private String password;
    public UpdateEmployeeRequest(
            String name,
            Integer age,
            String department,
            Double salary,
            String role,
            String email,
            String password
    ) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
        this.role = role;
        this.email = email;
        this.password = password;
    }
}
