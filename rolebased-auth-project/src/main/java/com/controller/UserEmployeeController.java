package com.controller;

import com.dto.mapper.EmployeeMapper;
import com.dto.response.EmployeeResponse;
import com.dto.request.UpdateEmployeeRequest;
import com.entity.Employee;
import com.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.lookup.ApiLookup.*;


@Validated
@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserEmployeeController {

    private final EmployeeService employeeService;

    @GetMapping(GET_ALL_EMPLOYEES_BY_USER)
    public ResponseEntity<List<EmployeeResponse>> getAll() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
                        .stream()
                        .map(EmployeeMapper::toResponse)
                        .toList()
        );
    }

    @PutMapping(UPDATE_EMPLOYEE_BY_USER)
    public ResponseEntity<EmployeeResponse> updateOwn(
            @RequestAttribute String role,
            @RequestAttribute String email,
            @PathVariable String id,
            @Valid @RequestBody UpdateEmployeeRequest req) {

        employeeService.requireUser(role);

        Employee employee = employeeService.getOne(id);

        if (!employee.getEmail().equals(email)) {
            throw new IllegalArgumentException("You can update ONLY your own data");
        }

        Employee updated = employeeService.updateEmployee(id, req, false);
        return ResponseEntity.ok(EmployeeMapper.toResponse(updated));
    }
}
