package com.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponse {
    private String id;
    private String name;
    private int age;
    private String department;
    private double salary;
    private String role;
    private String email;
}
