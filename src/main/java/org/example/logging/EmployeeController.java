
package org.example.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    // Create Logger object
    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    // Store employee details
    private final Map<Integer, String> employees =
            new ConcurrentHashMap<>();

    // Add employee using POST
    @PostMapping
    public String addEmployee(
            @RequestParam int id,
            @RequestParam String name) {

        logger.info("Received request to add employee: {}", id);

        if (employees.containsKey(id)) {
            logger.warn("Employee already exists with ID: {}", id);
            return "Employee already exists!";
        }

        employees.put(id, name);

        logger.info("Employee added successfully: {}", name);

        return "Employee added successfully!";
    }

    // Add employee using GET (for browser testing)
    @GetMapping("/add")
    public String addEmployeeFromBrowser(
            @RequestParam int id,
            @RequestParam String name) {

        logger.info("Adding employee with ID: {}", id);

        if (employees.containsKey(id)) {
            logger.warn("Employee already exists: {}", id);
            return "Employee already exists!";
        }

        employees.put(id, name);

        logger.info("Employee added successfully: {}", name);

        return "Employee added successfully!";
    }

    // Search employee using GET
    @GetMapping("/{id}")
    public ResponseEntity<String> getEmployee(
            @PathVariable int id) {

        logger.debug("Searching employee with ID: {}", id);

        String name = employees.get(id);

        if (name == null) {
            logger.warn("Employee not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }

        logger.info("Employee found: {}", name);

        return ResponseEntity.ok(name);
    }
}
