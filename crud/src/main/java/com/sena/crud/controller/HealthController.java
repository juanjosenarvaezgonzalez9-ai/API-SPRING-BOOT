package com.sena.crud.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HealthController {

    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("service", "api-gestion-academica");
        response.put("timestamp", Instant.now().toString());

        try (Connection connection = dataSource.getConnection()) {
            boolean dbValid = connection.isValid(2);
            response.put("status", dbValid ? "UP" : "DOWN");
            response.put("database", dbValid ? "UP" : "DOWN");
            return ResponseEntity.status(dbValid ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE)
                    .body(response);
        } catch (Exception ex) {
            response.put("status", "DOWN");
            response.put("database", "DOWN");
            response.put("error", ex.getMessage());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
        }
    }
}
