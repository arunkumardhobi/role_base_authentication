package com.service.impl;

import com.dto.request.LoginRequest;
import com.dto.request.RegisterRequest;
import com.dto.request.UpdateEmployeeRequest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.repository.EmployeeRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static com.lookup.ApiLookup.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = true)
@ActiveProfiles("test")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EmployeeServiceImplTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper mapper;
    @Autowired private EmployeeRepository employeeRepository;

    private static String adminToken;
    private static String userToken;
    private static String userId;

    @BeforeAll
    static void setup(@Autowired EmployeeRepository employeeRepository) {
        employeeRepository.deleteAll();
    }


    private MvcResult doRequest(org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder requestBuilder)
            throws Exception {
        return mockMvc.perform(requestBuilder)
                .andExpect(status().isOk())
                .andReturn();
    }

    private String findEmployeeId(String email) throws Exception {
        MvcResult result = mockMvc.perform(
                get(GET_ALL_EMPLOYEES)
                        .header("Authorization", "Bearer " + adminToken)
        ).andExpect(status().isOk()).andReturn();

        JsonNode readTree = mapper.readTree(result.getResponse().getContentAsString());

        for (JsonNode node : readTree) {
            if (email.equals(node.get("email").asText())) {
                return node.get("id").asText(null);
            }
        }
        return null;
    }

    @Test
    @Order(1)
    void registerAdmin() throws Exception {

        RegisterRequest registerRequest = new RegisterRequest(
                "Admin", 30, "IT", 90000.0,
                "ADMIN", "admin@test.com", "admin123"
        );

        mockMvc.perform(
                post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(registerRequest))
        ).andExpect(status().isOk());
    }

    @Test
    @Order(2)
    void loginAdmin() throws Exception {

        LoginRequest login = new LoginRequest("admin@test.com", "admin123");

        MvcResult result = doRequest(
                post(LOGIN_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(login))
        );

        adminToken = mapper.readTree(result.getResponse().getContentAsString())
                .get("token").asText();
    }

    @Test
    @Order(3)
    void registerUser() throws Exception {

        RegisterRequest req = new RegisterRequest(
                "User", 25, "HR", 30000.0,
                "USER", "user@test.com", "user123"
        );

        mockMvc.perform(
                post(ADD_EMPLOYEE)
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req))
        ).andExpect(status().isOk());
    }

    @Test
    @Order(4)
    void loginUser() throws Exception {

        LoginRequest login = new LoginRequest("user@test.com", "user123");

        MvcResult result = doRequest(
                post(LOGIN_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(login))
        );

        userToken = mapper.readTree(result.getResponse().getContentAsString())
                .get("token").asText();
    }

    @Test
    @Order(5)
    void captureUserId() throws Exception {
        userId = findEmployeeId("user@test.com");
        Assertions.assertNotNull(userId, "User ID NOT FOUND!");
    }

    @Test
    @Order(6)
    void adminGetAllEmployees() throws Exception {

        mockMvc.perform(
                get(GET_ALL_EMPLOYEES)
                        .header("Authorization", "Bearer " + adminToken)
        ).andExpect(status().isOk());
    }

    @Test
    @Order(7)
    void adminGetEmployeeById() throws Exception {

        mockMvc.perform(
                get(GET_EMPLOYEE.replace("{id}", userId))
                        .header("Authorization", "Bearer " + adminToken)
        ).andExpect(status().isOk());
    }

    @Test
    @Order(8)
    void userGetAllEmployees() throws Exception {

        mockMvc.perform(
                get(GET_ALL_EMPLOYEES_BY_USER)
                        .header("Authorization", "Bearer " + userToken)
        ).andExpect(status().isOk());
    }

    @Test
    @Order(9)
    void adminUpdatesUser() throws Exception {

        UpdateEmployeeRequest update = new UpdateEmployeeRequest(
                "UpdatedByAdmin", 29, "Finance", 45000.0,
                "USER", "user@test.com", "90"
        );

        mockMvc.perform(
                put(UPDATE_EMPLOYEE.replace("{id}", userId))
                        .header("Authorization", "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(update))
        ).andExpect(status().isOk());
    }

    @Test
    @Order(10)
    void userUpdatesSelf() throws Exception {

        UpdateEmployeeRequest updateEmployeeRequest = new UpdateEmployeeRequest(
                "UserSelfUpdated", 26, "HR", 26000.0,
                "USER", "user@test.com", "123"
        );

        mockMvc.perform(
                put(UPDATE_EMPLOYEE_BY_USER.replace("{id}", userId))
                        .header("Authorization", "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(updateEmployeeRequest))
        ).andExpect(status().isOk());
    }

    @Test
    @Order(11)
    void adminDeletesUser() throws Exception {

        mockMvc.perform(
                delete(DELETE_EMPLOYEE.replace("{id}", userId))
                        .header("Authorization", "Bearer " + adminToken)
        ).andExpect(status().isOk());
    }

    // =====================================================================
    // ---------------- EXTRA TEST CASES FOR COVERAGE ----------------------
    // =====================================================================

    @Test
    @Order(12)
    void loginFailsWithWrongPassword() throws Exception {

        LoginRequest req = new LoginRequest("admin@test.com", "wrong");

        mockMvc.perform(
                post(LOGIN_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req))
        ).andExpect(status().is4xxClientError());
    }

    @Test
    @Order(13)
    void addEmployeeUnauthorized() throws Exception {

        RegisterRequest req = new RegisterRequest(
                "TestUser", 22, "IT", 20000.0,
                "USER", "unauthorized@test.com", "1234"
        );

        mockMvc.perform(
                post(ADD_EMPLOYEE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req))
        ).andExpect(status().isForbidden()); // FIXED
    }


    @Test
    @Order(14)
    void userCannotUpdateAnotherUser() throws Exception {

        UpdateEmployeeRequest update = new UpdateEmployeeRequest(
                "Hack", 30, "Dev", 10000.0,
                "USER", "wrong@mail.com", "pass"
        );

        mockMvc.perform(
                put(UPDATE_EMPLOYEE_BY_USER.replace("{id}", "fake-id"))
                        .header("Authorization", "Bearer " + userToken)
                        .requestAttr("email", "notmatching@mail.com")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(update))
        ).andExpect(status().isInternalServerError());
    }


    @Test
    @Order(15)
    void invalidTokenShouldFail() throws Exception {

        mockMvc.perform(
                get(GET_ALL_EMPLOYEES)
                        .header("Authorization", "Bearer invalid.token")
        ).andExpect(status().isUnauthorized());
    }

    @Test
    void invalidJwtShouldReturn401() throws Exception {

        mockMvc.perform(
                get(GET_ALL_EMPLOYEES)
                        .header("Authorization", "Bearer invalid.jwt.token")
        ).andExpect(status().isUnauthorized());
    }

    @Test
    void mapperReturnsEmptyDtoWhenEmployeeIsNull() {

        var dto = com.dto.mapper.EmployeeMapper.toResponse(null);

        Assertions.assertNotNull(dto, "DTO should not be null");

        Assertions.assertNull(dto.getId());
        Assertions.assertNull(dto.getName());
        Assertions.assertNull(dto.getEmail());
        Assertions.assertNull(dto.getRole());
        Assertions.assertNull(dto.getDepartment());

        Assertions.assertEquals(0.0, dto.getSalary());
        Assertions.assertEquals(0, dto.getAge());
    }



}
