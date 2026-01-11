package com.example.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

/**
 * CORS Configuration for API Gateway
 * 
 * Configures Cross-Origin Resource Sharing (CORS) to allow requests
 * from different origins (e.g., frontend applications).
 * 
 * @author Spring Cloud Microservices Team
 * @version 1.0
 */
@Configuration
public class CorsConfig {

	/**
	 * Configure CORS filter for the gateway
	 * 
	 * @return CorsWebFilter configured with allowed origins, methods, and headers
	 */
	@Bean
	public CorsWebFilter corsWebFilter() {
		CorsConfiguration corsConfig = new CorsConfiguration();
		
		// Allow all origins (configure specific origins in production)
		corsConfig.setAllowedOriginPatterns(List.of("*"));
		
		// Allow common HTTP methods
		corsConfig.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
		
		// Allow common headers
		corsConfig.setAllowedHeaders(Arrays.asList(
			"Authorization",
			"Content-Type",
			"Accept",
			"X-Requested-With",
			"X-Gateway-Request"
		));
		
		// Allow credentials (cookies, authorization headers)
		corsConfig.setAllowCredentials(true);
		
		// Expose custom headers to the client
		corsConfig.setExposedHeaders(Arrays.asList(
			"X-Gateway-Response",
			"X-Total-Count"
		));
		
		// Cache preflight response for 1 hour
		corsConfig.setMaxAge(3600L);
		
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", corsConfig);
		
		return new CorsWebFilter(source);
	}
}
