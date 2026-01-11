package com.example.userservice.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI/Swagger Configuration
 * 
 * Configures Swagger UI for API documentation.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Configuration
public class OpenApiConfig {

	@Value("${server.port:8081}")
	private String serverPort;

	/**
	 * Configure OpenAPI documentation
	 * 
	 * @return OpenAPI configuration
	 */
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
			.info(new Info()
				.title("User Service API")
				.version("1.0.0")
				.description("RESTful API for user management with Azure AD authentication")
				.contact(new Contact()
					.name("Spring Cloud Microservices Team")
					.email("support@example.com"))
				.license(new License()
					.name("Apache 2.0")
					.url("https://www.apache.org/licenses/LICENSE-2.0")))
			.servers(List.of(
				new Server()
					.url("http://localhost:" + serverPort)
					.description("Local Development Server"),
				new Server()
					.url("http://localhost:8080/api/users")
					.description("API Gateway")))
			.components(new Components()
				.addSecuritySchemes("bearer-jwt", new SecurityScheme()
					.type(SecurityScheme.Type.HTTP)
					.scheme("bearer")
					.bearerFormat("JWT")
					.description("Azure AD JWT token authentication")));
	}
}
