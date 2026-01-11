package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Gateway Route Configuration
 * 
 * Defines routing rules for the API Gateway.
 * Routes are configured to use service discovery (lb://) for load balancing.
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Configuration
public class GatewayConfig {

	/**
	 * Configure routes for microservices
	 * 
	 * @param builder RouteLocatorBuilder for creating routes
	 * @return RouteLocator with all configured routes
	 */
	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()
			// User Service Routes
			.route("user-service", r -> r
				.path("/api/users/**")
				.filters(f -> f
					.stripPrefix(0)
					.addRequestHeader("X-Gateway-Request", "API-Gateway")
					.addResponseHeader("X-Gateway-Response", "API-Gateway"))
				.uri("lb://user-service"))
			
			// Health check route for user service
			.route("user-service-actuator", r -> r
				.path("/api/users/actuator/**")
				.filters(f -> f.stripPrefix(2))
				.uri("lb://user-service"))
			
			.build();
	}
}
