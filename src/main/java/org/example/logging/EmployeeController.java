package org.example.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeController.class);

    private static final String MSG_ALREADY_EXISTS = "Employee already exists!";
    private static final String MSG_ADDED_SUCCESS = "Employee added successfully!";

    private final Map<Integer, String> employees =
            new ConcurrentHashMap<>();

    @PostMapping
    public String addEmployee(
            @RequestParam int id,
            @RequestParam String name) {
        logger.info("Received request to add employee. ID: {}", id);
        return registerEmployee(id, name);
    }

    @GetMapping("/add")
    public String addEmployeeFromBrowser(
            @RequestParam int id,
            @RequestParam String name) {
        logger.info("Browser request to add employee. ID: {}", id);
        return registerEmployee(id, name);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getEmployee(@PathVariable int id) {
        logger.debug("Searching employee. ID: {}", id);

        String name = employees.get(id);
        if (name == null) {
            logger.warn("Employee not found. ID: {}", id);
            return ResponseEntity.notFound().build();
        }

        logger.info("Employee found. ID: {}", id);
        return ResponseEntity.ok(name);
    }

    private String registerEmployee(int id, String name) {
        String existing = employees.putIfAbsent(id, name);
        if (existing != null) {
            logger.warn("Employee already exists. ID: {}", id);
            return MSG_ALREADY_EXISTS;
        }

        logger.info("Employee added successfully. ID: {}", id);
        return MSG_ADDED_SUCCESS;
    }
}