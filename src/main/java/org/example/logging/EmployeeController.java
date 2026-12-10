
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

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    private final Map<Integer, String> employees =
            new ConcurrentHashMap<>();

    // Add employee using POST
    @PostMapping
    public String addEmployee(
            @RequestParam int id,
            @RequestParam String name) {

        logger.info("Received request to add employee. ID: {}", id);

        if (employees.containsKey(id)) {
            logger.warn("Employee already exists. ID: {}", id);
            return "Employee already exists!";
        }

        employees.put(id, name);

        logger.info("Employee added successfully. ID: {}", id);

        return "Employee added successfully!";
    }

    // Add employee using GET (browser testing)
    @GetMapping("/add")
    public String addEmployeeFromBrowser(
            @RequestParam int id,
            @RequestParam String name) {

        logger.info("Browser request to add employee. ID: {}", id);

        if (employees.containsKey(id)) {
            logger.warn("Employee already exists. ID: {}", id);
            return "Employee already exists!";
        }

        employees.put(id, name);

        logger.info("Employee added successfully. ID: {}", id);

        return "Employee added successfully!";
    }

    // Search employee
    @GetMapping("/{id}")
    public ResponseEntity<String> getEmployee(
            @PathVariable int id) {

        logger.debug("Searching employee. ID: {}", id);

        String name = employees.get(id);

        if (name == null) {
            logger.warn("Employee not found. ID: {}", id);
            return ResponseEntity.notFound().build();
        }

        logger.info("Employee found. ID: {}", id);

        return ResponseEntity.ok(name);
    }
}
