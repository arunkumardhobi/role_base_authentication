package com.dto.mapper;

import com.dto.response.EmployeeResponse;
import com.entity.Employee;

public final class EmployeeMapper {

    // Private constructor to prevent instantiation
    private EmployeeMapper() {
        // no-op
    }

    public static EmployeeResponse toResponse(Employee employee) {
        if (employee == null) {
            return EmployeeResponse.builder().build(); // avoids returning null (Sonar rule)
        }

        return EmployeeResponse.builder()
                .id(employee.getId())
                .name(employee.getName())
                .age(employee.getAge())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .role(employee.getRole())
                .email(employee.getEmail())
                .build();
    }
}
