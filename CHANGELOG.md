# Changelog

All notable changes to the Spring Boot Security Login Demo project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2024-01-15

### Added

- **Project Structure**
  - Maven-based Spring Boot 3.2.0 project
  - Java 17 compatibility
  - Organized package structure under `com.educba.security`

- **Security Configuration**
  - `WebSecurityConfig` class with `SecurityFilterChain` bean
  - Form-based login authentication
  - In-memory user authentication with BCrypt password encoding
  - Protected routes configuration
  - Logout functionality

- **View Controllers**
  - `WebMvcConfig` class for URL-to-view mappings
  - Simple view controller registrations for static pages

- **Thymeleaf Templates**
  - `home.html` - Public landing page with styled UI
  - `login.html` - Custom login form with error/logout messages
  - `hello.html` - Secured greeting page with username display

- **Application Properties**
  - Server port configuration (8080)
  - Thymeleaf caching disabled for development
  - Security debug logging enabled

- **Testing**
  - Integration tests for security configuration
  - Tests for public page accessibility
  - Tests for protected page redirection
  - Login/logout functionality tests

- **Documentation**
  - Comprehensive README with setup instructions
  - Detailed USAGE guide with customization examples
  - CLAUDE.md for AI assistant guidance

### Technical Details

- **Spring Boot Version**: 3.2.0
- **Spring Security Version**: 6.x (via starter)
- **Thymeleaf Version**: 3.x (via starter)
- **Java Version**: 17
- **Build Tool**: Maven

### Dependencies

```xml
- spring-boot-starter-web
- spring-boot-starter-security
- spring-boot-starter-thymeleaf
- thymeleaf-extras-springsecurity6
- spring-boot-devtools
- spring-boot-starter-test
- spring-security-test
```

### Security Features

| Feature | Implementation |
|---------|----------------|
| Authentication | Form-based with custom login page |
| User Store | In-memory with single user |
| Password Encoding | BCrypt |
| Session Management | Default Spring Security |
| CSRF Protection | Enabled by default |
| Logout | POST /logout with redirect |

### Default Credentials

| Username | Password | Roles |
|----------|----------|-------|
| user | pass | USER |

---

## [Unreleased]

### Planned Features

- [ ] Database-backed user authentication (JPA/Hibernate)
- [ ] Remember-me functionality
- [ ] Password reset flow
- [ ] Registration page
- [ ] Admin dashboard
- [ ] Role-based page access
- [ ] OAuth2 social login
- [ ] Two-factor authentication
- [ ] Account lockout after failed attempts
- [ ] Audit logging for security events

### Known Issues

- None reported

---

## Migration Notes

### From Spring Security 5.x to 6.x

This project uses Spring Security 6.x which has breaking changes from 5.x:

1. **WebSecurityConfigurerAdapter is deprecated**
   - Use `SecurityFilterChain` bean instead
   - Configuration via lambda DSL

2. **New authorization patterns**
   - `authorizeHttpRequests()` instead of `authorizeRequests()`
   - `requestMatchers()` instead of `antMatchers()`

3. **New Thymeleaf extras**
   - Use `thymeleaf-extras-springsecurity6` instead of `springsecurity5`

---

## Course Reference

Based on lectures from **Java Spring Boot - Complete Course Bundle**:

| Lecture | Topic | Implementation |
|---------|-------|----------------|
| 46 | Spring Security in Spring Boot | Security concepts, dependencies |
| 47 | Spring Security Continues | Template creation, view configuration |
| 48 | Example of Spring Security | Security config, login page |
| 49 | Output of Spring Security | Testing, error handling |
| 50 | Core Components | Annotations, best practices |
