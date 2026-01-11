package com.example.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * User Service Application
 * 
 * Microservice for user management with Azure AD authentication.
 * Provides RESTful APIs for user CRUD operations.
 * 
 * Service URL: http://localhost:8081
 * Swagger UI: http://localhost:8081/swagger-ui.html
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@SpringBootApplication
@EnableDiscoveryClient
public class UserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
	}
}
