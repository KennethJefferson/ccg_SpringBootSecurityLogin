package com.educba.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.logout;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for Spring Security configuration.
 *
 * These tests verify:
 * - Public pages are accessible without authentication
 * - Protected pages require authentication
 * - Login functionality works correctly
 * - Logout functionality works correctly
 *
 * @author EduCBA
 * @version 1.0
 */
@SpringBootTest
@AutoConfigureMockMvc
class SpringBootSecurityApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    /**
     * Verify that the Spring Boot application context loads successfully.
     */
    @Test
    void contextLoads() {
    }

    /**
     * Test that the home page is accessible without authentication.
     */
    @Test
    void homePageIsAccessible() throws Exception {
        mockMvc.perform(get("/home"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"));
    }

    /**
     * Test that the root path redirects to home and is accessible.
     */
    @Test
    void rootPathIsAccessible() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"));
    }

    /**
     * Test that the login page is accessible without authentication.
     */
    @Test
    void loginPageIsAccessible() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"));
    }

    /**
     * Test that the hello page redirects to login when not authenticated.
     */
    @Test
    void helloPageRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));
    }

    /**
     * Test that the hello page is accessible when authenticated.
     */
    @Test
    @WithMockUser(username = "testuser", roles = {"USER"})
    void helloPageIsAccessibleWhenAuthenticated() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(view().name("hello"));
    }

    /**
     * Test successful login with valid credentials.
     */
    @Test
    void loginWithValidCredentials() throws Exception {
        mockMvc.perform(formLogin("/login")
                        .user("user")
                        .password("pass"))
                .andExpect(authenticated().withUsername("user"));
    }

    /**
     * Test login failure with invalid credentials.
     */
    @Test
    void loginWithInvalidCredentials() throws Exception {
        mockMvc.perform(formLogin("/login")
                        .user("invaliduser")
                        .password("wrongpass"))
                .andExpect(unauthenticated());
    }

    /**
     * Test logout functionality.
     */
    @Test
    @WithMockUser(username = "testuser")
    void logoutSuccessfully() throws Exception {
        mockMvc.perform(logout())
                .andExpect(status().is3xxRedirection())
                .andExpect(unauthenticated());
    }
}
