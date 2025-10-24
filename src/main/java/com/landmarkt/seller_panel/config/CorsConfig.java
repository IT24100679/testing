package com.landmarkt.seller_panel.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuration class to enable Cross-Origin Resource Sharing (CORS).
 * This allows the React frontend (running on a different port, typically 3000 or 5173) 
 * to make HTTP requests to the Spring Boot backend (running on port 8080).
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // Apply CORS configuration to all paths under /api
                .allowedOrigins("http://localhost:3000", "http://localhost:5173", "http://127.0.0.1:3000", "http://127.0.0.1:5173") // Allow common development origins
                .allowedMethods("GET", "POST", "PUT", "DELETE") // Allow the CRUD methods used
                .allowedHeaders("*") // Allow all headers
                .allowCredentials(true); // Allow cookies/authorization headers
    }
}
