package com.example.userservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Health Check Controller
 * 
 * Provides public health check endpoint (no authentication required).
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/health")
@Tag(name = "Health Check", description = "Service health check endpoints")
public class HealthController {

	/**
	 * Simple health check endpoint
	 * 
	 * @return Health status
	 */
	@GetMapping
	@Operation(summary = "Health check", description = "Check if the service is running")
	public ResponseEntity<Map<String, String>> health() {
		log.debug("Health check requested");
		Map<String, String> response = new HashMap<>();
		response.put("status", "UP");
		response.put("service", "user-service");
		return ResponseEntity.ok(response);
	}
}
