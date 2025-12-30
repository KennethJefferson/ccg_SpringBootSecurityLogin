package com.educba.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Web Security Configuration class.
 *
 * This configuration class handles:
 * - URL authorization (which paths require authentication)
 * - Form login configuration
 * - Logout handling
 * - In-memory user authentication
 *
 * Key Concepts from Course:
 * - Authentication: Process of establishing a principal (who they claim to be)
 * - Authorization: Whether a principal is allowed to perform an action
 * - Principal: Can be a user, device, or system performing actions
 *
 * @author EduCBA
 * @version 1.0
 */
@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    /**
     * Configures the security filter chain for HTTP requests.
     *
     * This method defines:
     * - Which URLs are publicly accessible (/, /home)
     * - Which URLs require authentication (all others)
     * - Custom login page configuration
     * - Logout handling
     *
     * @param http the HttpSecurity object to configure
     * @return the configured SecurityFilterChain
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Configure authorization rules
            .authorizeHttpRequests(authorize -> authorize
                // Permit access to root and home page without authentication
                .requestMatchers("/", "/home").permitAll()
                // All other requests require authentication
                .anyRequest().authenticated()
            )
            // Configure form-based login
            .formLogin(form -> form
                // Custom login page URL
                .loginPage("/login")
                // Allow everyone to see the login page
                .permitAll()
            )
            // Configure logout
            .logout(logout -> logout
                // Allow everyone to access logout
                .permitAll()
            );

        return http.build();
    }

    /**
     * Configures in-memory user authentication.
     *
     * This creates a single user with:
     * - Username: user
     * - Password: pass (encoded with BCrypt)
     * - Role: USER
     *
     * In production, you would typically use a database-backed UserDetailsService.
     *
     * @return UserDetailsService with in-memory user store
     */
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
            .username("user")
            .password(passwordEncoder().encode("pass"))
            .roles("USER")
            .build();

        return new InMemoryUserDetailsManager(user);
    }

    /**
     * Password encoder bean using BCrypt.
     *
     * BCrypt is a strong hashing algorithm recommended for password storage.
     *
     * @return BCryptPasswordEncoder instance
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
