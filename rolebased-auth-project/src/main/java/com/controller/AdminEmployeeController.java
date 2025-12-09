package com.controller;

import com.dto.mapper.EmployeeMapper;
import com.dto.response.EmployeeResponse;
import com.dto.request.RegisterRequest;
import com.dto.request.UpdateEmployeeRequest;
import com.entity.Employee;
import com.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.lookup.ApiLookup.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class AdminEmployeeController {

    private final EmployeeService employeeService;

    @PostMapping(ADD_EMPLOYEE)
    public ResponseEntity<String> addEmployee(
            @RequestAttribute String role,
            @Valid @RequestBody RegisterRequest req) {

        employeeService.requireAdmin(role);
        employeeService.registerEmployee(req);

        return ResponseEntity.ok("Employee added successfully");
    }

    @GetMapping(GET_ALL_EMPLOYEES)
    public ResponseEntity<List<EmployeeResponse>> getAll(@RequestAttribute String role) {

        employeeService.requireAdmin(role);

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
                        .stream()
                        .map(EmployeeMapper::toResponse)
                        .toList()
        );
    }

    @GetMapping(GET_EMPLOYEE)
    public ResponseEntity<EmployeeResponse> getOne(
            @RequestAttribute String role,
            @PathVariable String id) {

        employeeService.requireAdmin(role);

        Employee emp = employeeService.getOne(id);
        return ResponseEntity.ok(EmployeeMapper.toResponse(emp));
    }

    @PutMapping(UPDATE_EMPLOYEE)
    public ResponseEntity<EmployeeResponse> update(
            @RequestAttribute String role,
            @PathVariable String id,
            @Valid @RequestBody UpdateEmployeeRequest req) {

        employeeService.requireAdmin(role);

        Employee updated = employeeService.updateEmployee(id, req, true);
        return ResponseEntity.ok(EmployeeMapper.toResponse(updated));
    }

    @DeleteMapping(DELETE_EMPLOYEE)
    public ResponseEntity<String> delete(
            @RequestAttribute String role,
            @PathVariable String id) {

        employeeService.requireAdmin(role);
        employeeService.deleteEmployee(id);

        return ResponseEntity.ok("Employee deleted");
    }
}
