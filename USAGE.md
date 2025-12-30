# Usage Guide - Spring Boot Security Login Demo

This guide provides detailed instructions for using and extending the Spring Boot Security application.

## Table of Contents

1. [Quick Start](#quick-start)
2. [Application Flow](#application-flow)
3. [Security Configuration Details](#security-configuration-details)
4. [Customization Guide](#customization-guide)
5. [Troubleshooting](#troubleshooting)
6. [API Reference](#api-reference)

---

## Quick Start

### Running the Application

```bash
# Using Maven
mvn spring-boot:run

# Or build and run JAR
mvn clean package
java -jar target/spring-boot-security-0.0.1-SNAPSHOT.jar
```

### Testing the Flow

1. Navigate to http://localhost:8080
2. Click "Click Here to Say Hello"
3. You'll be redirected to the login page
4. Enter credentials: `user` / `pass`
5. View the secured hello page
6. Click "Logout" to end session

---

## Application Flow

### Without Authentication

```
User                    Application
 │                          │
 ├─── GET /home ──────────▶│
 │◀──── 200 OK ────────────┤  (Public page served)
 │                          │
 ├─── GET /hello ─────────▶│
 │◀── 302 Redirect ────────┤  (Redirect to login)
 │                          │
 ├─── GET /login ─────────▶│
 │◀──── 200 OK ────────────┤  (Login page served)
```

### With Authentication

```
User                    Application
 │                          │
 ├─── POST /login ────────▶│
 │    (user/pass)           │
 │◀── 302 Redirect ────────┤  (Redirect to /hello)
 │                          │
 ├─── GET /hello ─────────▶│
 │◀──── 200 OK ────────────┤  (Secured page served)
 │                          │
 ├─── POST /logout ───────▶│
 │◀── 302 Redirect ────────┤  (Redirect to /login?logout)
```

---

## Security Configuration Details

### URL Authorization Matrix

| URL Path | Anonymous Access | Authenticated Access | Notes |
|----------|------------------|---------------------|-------|
| `/` | ✅ Yes | ✅ Yes | Redirects to home |
| `/home` | ✅ Yes | ✅ Yes | Public landing page |
| `/login` | ✅ Yes | ✅ Yes | Login form |
| `/hello` | ❌ No | ✅ Yes | Secured page |
| `/logout` | ❌ No | ✅ Yes | POST only |

### Security Filter Chain

The security configuration follows this order:

```java
http
    .authorizeHttpRequests()  // 1. Define URL access rules
    .formLogin()              // 2. Enable form-based login
    .logout()                 // 3. Enable logout support
```

### Password Encoding

All passwords are encoded using BCrypt:

```java
// How passwords are stored
String encoded = new BCryptPasswordEncoder().encode("plaintext");
// Result: $2a$10$... (60-character hash)

// How passwords are verified
boolean matches = encoder.matches("plaintext", encoded);
```

---

## Customization Guide

### Adding New Users

Edit `WebSecurityConfig.java`:

```java
@Bean
public UserDetailsService userDetailsService() {
    // Regular user
    UserDetails user = User.builder()
        .username("user")
        .password(passwordEncoder().encode("pass"))
        .roles("USER")
        .build();

    // Admin user
    UserDetails admin = User.builder()
        .username("admin")
        .password(passwordEncoder().encode("admin123"))
        .roles("ADMIN", "USER")
        .build();

    // Manager with custom authorities
    UserDetails manager = User.builder()
        .username("manager")
        .password(passwordEncoder().encode("manager123"))
        .authorities("ROLE_MANAGER", "READ_REPORTS", "APPROVE_REQUESTS")
        .build();

    return new InMemoryUserDetailsManager(user, admin, manager);
}
```

### Adding New Protected Pages

1. **Create the template** (`src/main/resources/templates/dashboard.html`):

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Dashboard</title>
</head>
<body>
    <h1>Welcome to Dashboard</h1>
    <p th:text="${#httpServletRequest.remoteUser}">User</p>
</body>
</html>
```

2. **Register the view** (`WebMvcConfig.java`):

```java
@Override
public void addViewControllers(ViewControllerRegistry registry) {
    // ... existing mappings ...
    registry.addViewController("/dashboard").setViewName("dashboard");
}
```

3. **The page is automatically protected** (any request not matching `/` or `/home` requires auth)

### Role-Based Access Control

Restrict pages to specific roles:

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(authorize -> authorize
            .requestMatchers("/", "/home").permitAll()
            .requestMatchers("/admin/**").hasRole("ADMIN")
            .requestMatchers("/manager/**").hasAnyRole("ADMIN", "MANAGER")
            .anyRequest().authenticated()
        )
        // ... rest of config
}
```

### Customizing Login Page

The login form must include:

```html
<!-- Required form attributes -->
<form th:action="@{/login}" method="post">
    <!-- Username field (name MUST be 'username') -->
    <input type="text" name="username"/>

    <!-- Password field (name MUST be 'password') -->
    <input type="password" name="password"/>

    <button type="submit">Login</button>
</form>
```

### Enabling Remember-Me

```java
http
    .formLogin(form -> form.loginPage("/login").permitAll())
    .rememberMe(remember -> remember
        .key("uniqueAndSecretKey")
        .tokenValiditySeconds(86400) // 24 hours
    );
```

Update login form:

```html
<input type="checkbox" name="remember-me"/> Remember me
```

---

## Troubleshooting

### Common Issues

#### 1. "Error: Whitelabel Error Page"

**Cause**: Missing template or incorrect view name

**Solution**: Verify:
- Template exists in `src/main/resources/templates/`
- View name in `WebMvcConfig` matches template name (without `.html`)

#### 2. "There was an unexpected error"

**Cause**: Thymeleaf parsing error

**Solution**: Check:
- All HTML tags are properly closed
- Self-closing tags use `/>`
- Thymeleaf namespace is declared

#### 3. Login Always Fails

**Cause**: Password not encoded

**Solution**: Always encode passwords:
```java
.password(passwordEncoder().encode("yourpassword"))
```

#### 4. Logout Doesn't Work

**Cause**: Using GET instead of POST

**Solution**: Use form with POST:
```html
<form th:action="@{/logout}" method="post">
    <button type="submit">Logout</button>
</form>
```

#### 5. Changes Not Reflected

**Cause**: Template caching

**Solution**:
1. Set `spring.thymeleaf.cache=false` in properties
2. Restart the application

### Debug Logging

Enable detailed security logs:

```properties
logging.level.org.springframework.security=TRACE
logging.level.org.springframework.web=DEBUG
```

---

## API Reference

### Security Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/login` | GET | Display login form |
| `/login` | POST | Process login (username, password) |
| `/logout` | POST | Invalidate session and logout |

### Query Parameters

| Parameter | Endpoint | Description |
|-----------|----------|-------------|
| `?error` | `/login` | Indicates failed login attempt |
| `?logout` | `/login` | Indicates successful logout |

### Session Cookies

| Cookie | Purpose |
|--------|---------|
| `JSESSIONID` | Session identifier |
| `remember-me` | Persistent login (if enabled) |

### HTTP Status Codes

| Code | Meaning |
|------|---------|
| 200 | Success - page rendered |
| 302 | Redirect (to login or after login) |
| 401 | Unauthorized (when accessing protected resource) |
| 403 | Forbidden (authenticated but not authorized) |

---

## Best Practices

1. **Never commit passwords** - Use environment variables for production
2. **Always use HTTPS** - Especially for login pages
3. **Enable CSRF protection** - Spring Security enables by default
4. **Use strong passwords** - Enforce password policies
5. **Session timeout** - Configure appropriate session timeout
6. **Audit logging** - Log authentication events

```properties
# Production-ready settings
server.servlet.session.timeout=30m
server.ssl.enabled=true
```
