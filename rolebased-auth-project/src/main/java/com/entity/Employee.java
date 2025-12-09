package com.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "employees")

public class Employee {

    @Id
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String id;

//    @NotBlank(message = "Name cannot be blank")
//    @Size(max = 50, message = "Name cannot exceed 50 characters")
//    @Pattern(
//            regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$",
//            message = "Name must contain only letters"
//    )
    private String name;

//    @Min(value = 18, message = "Age must be at least 18")
    private int age;

//    @NotBlank(message = "Department is required")
//    @Pattern(regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$",
//            message = "Department must contain letters only")
    private String department;

//    @DecimalMin(value = "0.0", message = "Salary cannot be negative")
    private double salary;

//    @Pattern(regexp = "ADMIN|USER",
//            message = "Role must be ADMIN or USER")
    private String role;

//    @Email(message = "Invalid email format")
//    @NotBlank(message = "Email is required")
//    @Indexed(unique = true)
    private String email;

//    @NotBlank(message = "Password is required")
//    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
}
