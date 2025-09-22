package com.Rishita_project.Rishita_Project;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/") // sab endpoints ke liye
                        .allowedOriginPatterns("*") // sab origins allowed
                        .allowedMethods("*")       // GET, POST, PUT, DELETE etc.
                        .allowedHeaders("*")       // sab headers allowed
                        .allowCredentials(true);   // cookies/auth allowed
            }
        };
    }
}