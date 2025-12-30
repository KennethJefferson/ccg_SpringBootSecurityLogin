package com.educba.security.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC Configuration class.
 *
 * This configuration class registers view controllers that map URLs to Thymeleaf templates.
 * Instead of creating a full controller class for simple page navigation,
 * we use ViewControllerRegistry to map URLs directly to views.
 *
 * @author EduCBA
 * @version 1.0
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * Registers view controllers for simple URL-to-view mappings.
     *
     * Mappings:
     * - "/" -> home.html (redirects empty path to home)
     * - "/home" -> home.html (home page)
     * - "/hello" -> hello.html (secured hello page)
     * - "/login" -> login.html (custom login page)
     *
     * @param registry the ViewControllerRegistry to add mappings to
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Root path redirects to home
        registry.addViewController("/").setViewName("home");

        // Home page - publicly accessible
        registry.addViewController("/home").setViewName("home");

        // Hello page - requires authentication
        registry.addViewController("/hello").setViewName("hello");

        // Custom login page
        registry.addViewController("/login").setViewName("login");
    }
}
