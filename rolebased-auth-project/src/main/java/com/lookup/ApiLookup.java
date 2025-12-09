package com.lookup;

public final class ApiLookup {

    private ApiLookup() {
        throw new UnsupportedOperationException("Utility class – do not instantiate.");
    }

    // Base URLs
    public static final String USER_BASE_URL = "/user";
    public static final String ADMIN_BASE_URL = "/admin";

    // Login
    public static final String LOGIN_URL = "/auth/login";
    public static final String REGISTERUSER = "/auth/register";

    // Admin endpoints
    public static final String ADD_EMPLOYEE = ADMIN_BASE_URL + "/addEmployee";
    public static final String DELETE_EMPLOYEE = ADMIN_BASE_URL + "/deleteEmployee/{id}";
    public static final String GET_EMPLOYEE = ADMIN_BASE_URL + "/getEmployee/{id}";
    public static final String UPDATE_EMPLOYEE = ADMIN_BASE_URL + "/updateEmployee/{id}";
    public static final String GET_ALL_EMPLOYEES = ADMIN_BASE_URL + "/getAllEmployees";

    // User endpoints
    public static final String GET_ALL_EMPLOYEES_BY_USER = USER_BASE_URL + "/getAllEmployees";
    public static final String UPDATE_EMPLOYEE_BY_USER = USER_BASE_URL + "/updateEmployee/{id}";

    // Roles
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_USER = "USER";
}
