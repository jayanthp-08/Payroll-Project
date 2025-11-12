package com.example.payroll.integration;

import com.example.payroll.Application;
import com.example.payroll.model.Employee;
import com.example.payroll.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles; // <-- make sure to import this
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    classes = Application.class
)
@ActiveProfiles("test") // <-- this is essential
public class SalaryControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setup() {
        employeeRepository.deleteAll(); // Clean DB before each test
    }

    @Test
    public void generateSalaryEndpoint() {
        // Arrange
        Employee e = new Employee();
        e.setName("Test Emp");
        e.setBasicSalary(40000.0);
        Employee saved = employeeRepository.save(e); // save and get the managed entity
        Long employeeId = saved.getId();

        // Act
        String url = "http://localhost:" + port + "/api/salary/generate/" + employeeId + "?month=2025-11-01";
        ResponseEntity<Map> res = restTemplate.postForEntity(url, null, Map.class);

        // Debug output
        System.out.println("Actual HTTP Status: " + res.getStatusCodeValue());
        System.out.println("Actual Response Body: " + res.getBody());

        // Assert
        assertEquals(200, res.getStatusCodeValue(), "Expected HTTP 200 OK");
        assertNotNull(res.getBody(), "Response body should not be null");
        assertTrue(res.getBody().containsKey("netSalary"), "Response must contain 'netSalary'");
    }
}
