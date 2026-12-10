package org.example.logging;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EmployeeControllerTest {

    private EmployeeController controller;

    @BeforeEach
    void setUp() {
        controller = new EmployeeController();
    }

    @Test
    void addEmployee_addsNewEmployee() {
        assertEquals("Employee added successfully!",
                controller.addEmployee(1, "Alice"));
    }

    @Test
    void addEmployee_rejectsDuplicateEmployeeId() {
        controller.addEmployee(1, "Alice");

        assertEquals("Employee already exists!",
                controller.addEmployee(1, "Bob"));

        assertEquals("Alice",
                controller.getEmployee(1).getBody());
    }

    @Test
    void addEmployee_allowsDifferentEmployeeIds() {
        assertEquals("Employee added successfully!",
                controller.addEmployee(1, "Alice"));

        assertEquals("Employee added successfully!",
                controller.addEmployee(2, "Bob"));
    }

    @Test
    void addEmployeeFromBrowser_addsNewEmployee() {
        assertEquals("Employee added successfully!",
                controller.addEmployeeFromBrowser(3, "Charlie"));
    }

    @Test
    void addEmployeeFromBrowser_rejectsDuplicateEmployeeId() {
        controller.addEmployeeFromBrowser(4, "David");

        assertEquals("Employee already exists!",
                controller.addEmployeeFromBrowser(4, "John"));

        assertEquals("David",
                controller.getEmployee(4).getBody());
    }

    @Test
    void getEmployee_returnsNotFoundWhenEmployeeDoesNotExist() {
        ResponseEntity<String> response =
                controller.getEmployee(100);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void getEmployee_returnsEmployeeWhenFound() {
        controller.addEmployee(5, "Emma");

        ResponseEntity<String> response =
                controller.getEmployee(5);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Emma", response.getBody());
    }

    @Test
    void getEmployee_returnsCorrectEmployeeForMultipleEmployees() {
        controller.addEmployee(6, "Frank");
        controller.addEmployee(7, "George");

        assertEquals("Frank",
                controller.getEmployee(6).getBody());

        assertEquals("George",
                controller.getEmployee(7).getBody());
    }

    @Test
    void browserAddedEmployee_canBeRetrieved() {
        controller.addEmployeeFromBrowser(8, "Henry");

        ResponseEntity<String> response =
                controller.getEmployee(8);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Henry", response.getBody());
    }
}
