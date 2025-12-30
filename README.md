# Spring Boot Security Login Demo

A comprehensive Spring Boot web application demonstrating Spring Security integration with form-based login, user authentication, protected routes, and in-memory user configuration.

## 📚 Course Reference

This project is based on the **Java Spring Boot - Complete Course Bundle**, specifically covering:
- Lecture 46: Spring Security in Spring Boot
- Lecture 47: Spring Security in Spring Boot Continues
- Lecture 48: Example of Spring Security
- Lecture 49: Output of Spring Security
- Lecture 50: Core Component Spring Security

## 🎯 Features

- **Form-Based Authentication**: Custom login page with username/password form
- **In-Memory User Store**: Pre-configured user for demonstration
- **Protected Routes**: Secured endpoints requiring authentication
- **Public Routes**: Openly accessible home page
- **Logout Functionality**: Secure session termination
- **Error Handling**: Login error and logout success messages
- **Thymeleaf Integration**: Server-side template rendering

## 🏗️ Architecture

### Security Flow

```
┌─────────────┐     ┌─────────────┐     ┌─────────────────┐
│  Browser    │────▶│  Security   │────▶│  Protected      │
│  Request    │     │  Filter     │     │  Resource       │
└─────────────┘     └─────────────┘     └─────────────────┘
                           │
                           ▼ (if not authenticated)
                    ┌─────────────┐
                    │  Login      │
                    │  Page       │
                    └─────────────┘
```

### Key Components

| Component | Description |
|-----------|-------------|
| `WebSecurityConfig` | Configures security rules, authentication, and authorization |
| `WebMvcConfig` | Maps URLs to Thymeleaf views |
| `home.html` | Public landing page |
| `login.html` | Custom login form |
| `hello.html` | Protected greeting page |

## 🔐 Security Concepts

### Authentication vs Authorization

- **Authentication**: Process of verifying identity ("Who are you?")
  - Establishes that a principal (user, device, system) is who they claim to be
  - In this demo: Username/password validation

- **Authorization**: Process of verifying permissions ("What can you do?")
  - Determines if an authenticated principal can perform specific actions
  - In this demo: Role-based access (USER role)

### Spring Security Core Components

1. **SecurityContext**: Stores security details for the application
2. **SecurityContextHolder**: Holds the current SecurityContext with principal details
3. **AuthenticationManager**: Coordinates authentication process
4. **AuthenticationProvider**: Performs actual authentication validation

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Installation

1. **Clone or copy the project**
   ```bash
   cd Project_SpringBootSecurityLogin
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open browser: http://localhost:8080
   - Public page: http://localhost:8080/home
   - Login page: http://localhost:8080/login
   - Protected page: http://localhost:8080/hello

### Default Credentials

| Field | Value |
|-------|-------|
| Username | `user` |
| Password | `pass` |

## 📁 Project Structure

```
Project_SpringBootSecurityLogin/
├── pom.xml                          # Maven configuration
├── README.md                        # This file
├── USAGE.md                         # Detailed usage guide
├── CHANGELOG.md                     # Version history
├── CLAUDE.md                        # AI assistant instructions
└── src/
    ├── main/
    │   ├── java/com/educba/security/
    │   │   ├── SpringBootSecurityApplication.java  # Main class
    │   │   └── config/
    │   │       ├── WebSecurityConfig.java          # Security configuration
    │   │       └── WebMvcConfig.java               # MVC view mappings
    │   └── resources/
    │       ├── application.properties              # App configuration
    │       └── templates/
    │           ├── home.html                       # Public home page
    │           ├── login.html                      # Login form
    │           └── hello.html                      # Protected page
    └── test/java/com/educba/security/
        └── SpringBootSecurityApplicationTests.java # Integration tests
```

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run with verbose output
mvn test -X
```

### Test Coverage

- Public page accessibility
- Protected page redirection
- Login with valid/invalid credentials
- Logout functionality
- Authentication state verification

## ⚙️ Configuration

### Application Properties

```properties
# Server port
server.port=8080

# Thymeleaf caching (disable for development)
spring.thymeleaf.cache=false

# Security logging
logging.level.org.springframework.security=DEBUG
```

### Customizing Users

To add or modify users, edit `WebSecurityConfig.java`:

```java
@Bean
public UserDetailsService userDetailsService() {
    UserDetails user = User.builder()
        .username("user")
        .password(passwordEncoder().encode("pass"))
        .roles("USER")
        .build();

    UserDetails admin = User.builder()
        .username("admin")
        .password(passwordEncoder().encode("admin123"))
        .roles("ADMIN", "USER")
        .build();

    return new InMemoryUserDetailsManager(user, admin);
}
```

## 📖 Key Learnings

1. **Spring Security Dependency**: Adding `spring-boot-starter-security` auto-configures basic security
2. **Custom Configuration**: Extend `WebSecurityConfigurerAdapter` (deprecated) or use `SecurityFilterChain` bean
3. **Form Login**: Configure custom login page with `.formLogin().loginPage("/login")`
4. **URL Authorization**: Use `.authorizeHttpRequests()` to define access rules
5. **Logout Handling**: Built-in `/logout` endpoint with POST method
6. **Password Encoding**: Always use `BCryptPasswordEncoder` for password storage

## 🔗 Related Topics

- Spring Security OAuth2
- JWT Token Authentication
- Database-backed UserDetailsService
- Method-level Security (@PreAuthorize, @Secured)
- CSRF Protection
- Session Management

## 📝 License

This project is created for educational purposes as part of the Java Spring Boot Complete Course Bundle.

## 🤝 Contributing

This is a learning project. Feel free to fork and experiment with:
- Adding more users and roles
- Implementing database authentication
- Adding remember-me functionality
- Implementing OAuth2 login
