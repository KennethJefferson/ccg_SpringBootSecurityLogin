package com.educba.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for Security Demo.
 *
 * This application demonstrates Spring Security features including:
 * - Form-based authentication
 * - In-memory user authentication
 * - Protected routes
 * - Login/Logout functionality
 *
 * @author EduCBA
 * @version 1.0
 */
@SpringBootApplication
public class SpringBootSecurityApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootSecurityApplication.class, args);
    }
}
