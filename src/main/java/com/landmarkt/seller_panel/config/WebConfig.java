package com.landmarkt.seller_panel.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuration class to enable Cross-Origin Resource Sharing (CORS).
 * This is CRITICAL to allow the frontend HTML file (running locally)
 * to make AJAX requests to the Spring Boot backend running on port 8081.
 *
 * The "Failed to fetch" error is typically caused by the browser blocking this
 * cross-origin request without these configuration headers.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Allows requests from any origin (*) to access the API endpoints.
        registry.addMapping("/api/**") // Apply this configuration to all endpoints under /api/
                .allowedOrigins("*")    // Allow all origins (This is the fix for the fetch error)
                .allowedMethods("GET", "POST", "PUT", "DELETE") // Allow all CRUD methods
                .allowedHeaders("*");   // Allow all headers
    }
}

