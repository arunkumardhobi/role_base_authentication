package com.service;

import com.dto.request.LoginRequest;
import com.dto.request.RegisterRequest;
import com.dto.request.UpdateEmployeeRequest;
import com.entity.Employee;

import java.util.List;

public interface EmployeeService {


    void requireAdmin(String role);
    void requireUser(String role);


    void registerEmployee(RegisterRequest req);
    Employee login(LoginRequest req);

    List<Employee> getAllEmployees();
    Employee getOne(String id);
    Employee updateEmployee(String id, UpdateEmployeeRequest req, boolean isAdmin);
    void deleteEmployee(String id);
}
