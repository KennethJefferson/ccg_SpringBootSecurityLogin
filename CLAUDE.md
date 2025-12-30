# CLAUDE.md - AI Assistant Instructions

This file provides context and instructions for AI assistants working on this Spring Boot Security project.

## Project Overview

This is a Spring Boot 3.2.0 web application demonstrating Spring Security with:
- Form-based authentication
- In-memory user configuration
- Custom login page using Thymeleaf
- Protected and public routes

## Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Runtime |
| Spring Boot | 3.2.0 | Framework |
| Spring Security | 6.x | Authentication/Authorization |
| Thymeleaf | 3.x | Template Engine |
| Maven | 3.6+ | Build Tool |

## Project Structure

```
src/main/java/com/educba/security/
├── SpringBootSecurityApplication.java    # Main entry point
└── config/
    ├── WebSecurityConfig.java            # Security configuration
    └── WebMvcConfig.java                 # View controller mappings

src/main/resources/
├── application.properties                # Application configuration
└── templates/
    ├── home.html                         # Public page
    ├── login.html                        # Login form
    └── hello.html                        # Protected page
```

## Key Configuration Classes

### WebSecurityConfig.java

This is the main security configuration. Key methods:

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http)
// Configures: URL authorization, form login, logout

@Bean
public UserDetailsService userDetailsService()
// Provides: In-memory user store

@Bean
public PasswordEncoder passwordEncoder()
// Provides: BCrypt password encoding
```

### WebMvcConfig.java

Maps URLs to Thymeleaf views:

```java
public void addViewControllers(ViewControllerRegistry registry)
// Maps: /, /home, /hello, /login to their respective templates
```

## Common Tasks

### Adding a New User

In `WebSecurityConfig.java`, modify `userDetailsService()`:

```java
UserDetails newUser = User.builder()
    .username("newuser")
    .password(passwordEncoder().encode("password"))
    .roles("USER")
    .build();
return new InMemoryUserDetailsManager(existingUser, newUser);
```

### Adding a New Protected Page

1. Create template in `src/main/resources/templates/newpage.html`
2. Add view controller in `WebMvcConfig.java`:
   ```java
   registry.addViewController("/newpage").setViewName("newpage");
   ```
3. Page is automatically protected (all non-public URLs require auth)

### Making a Page Public

In `WebSecurityConfig.java`:

```java
.requestMatchers("/", "/home", "/newpublicpage").permitAll()
```

### Adding Role-Based Authorization

```java
.requestMatchers("/admin/**").hasRole("ADMIN")
.requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
```

## Build Commands

```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Test
mvn test

# Package
mvn package
```

## Testing Credentials

| Username | Password | Role |
|----------|----------|------|
| user | pass | USER |

## URLs

| URL | Access | Description |
|-----|--------|-------------|
| http://localhost:8080/ | Public | Home page |
| http://localhost:8080/home | Public | Home page |
| http://localhost:8080/login | Public | Login form |
| http://localhost:8080/hello | Auth Required | Secured page |

## Important Notes for AI Assistants

1. **Spring Security 6.x Syntax**: This project uses the new lambda DSL, not the deprecated `WebSecurityConfigurerAdapter`

2. **Password Encoding**: Always use `passwordEncoder().encode()` - never store plain text passwords

3. **Thymeleaf Namespace**: Templates must include:
   ```html
   xmlns:th="http://www.thymeleaf.org"
   ```

4. **Form Login**: The login form MUST use:
   - `method="post"`
   - `th:action="@{/login}"`
   - `name="username"` for username field
   - `name="password"` for password field

5. **Logout**: Must be POST request, typically via form:
   ```html
   <form th:action="@{/logout}" method="post">
   ```

6. **CSRF**: Enabled by default. Thymeleaf automatically includes CSRF tokens in forms with `th:action`

## Debugging Tips

1. **Enable Security Logging**:
   ```properties
   logging.level.org.springframework.security=TRACE
   ```

2. **Check Authentication**:
   ```java
   SecurityContextHolder.getContext().getAuthentication()
   ```

3. **Template Issues**: Disable caching during development:
   ```properties
   spring.thymeleaf.cache=false
   ```

## Extension Ideas

When asked to extend this project, consider:

1. **Database Authentication**: Replace in-memory with JPA UserDetailsService
2. **Registration**: Add user registration with validation
3. **Remember Me**: Add persistent login
4. **OAuth2**: Add Google/GitHub login
5. **MFA**: Add two-factor authentication
6. **Password Reset**: Email-based password recovery
