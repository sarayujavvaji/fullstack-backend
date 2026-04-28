# FoodCycle Backend - Project Structure Overview

## 📂 Complete Directory Layout

```
food-cycle-backend/
│
├── src/main/java/com/foodcycle/
│   │
│   ├── FoodCycleApplication.java
│   │   └── Main Spring Boot application class
│   │       - Application entry point
│   │       - Startup message logging
│   │
│   ├── controller/
│   │   └── AuthController.java
│   │       - REST endpoint handlers
│   │       - POST /api/auth/signup
│   │       - POST /api/auth/login
│   │       - GET /api/auth/health
│   │       - Error handling
│   │       - CORS configuration
│   │
│   ├── service/
│   │   └── UserService.java
│   │       - Business logic layer
│   │       - registerUser() - Create new user
│   │       - loginUser() - Authenticate user
│   │       - checkIfEmailExists() - Email validation
│   │       - Password encryption with BCrypt
│   │       - User account management
│   │
│   ├── repository/
│   │   └── UserRepository.java
│   │       - Data access layer
│   │       - JPA Repository interface
│   │       - findByEmail(String email)
│   │       - existsByEmail(String email)
│   │       - findByIsActiveTrue()
│   │       - countByRole(String role)
│   │
│   ├── model/
│   │   ├── User.java
│   │   │   - Entity class with JPA annotations
│   │   │   - Fields: id, fullName, email, password, role, isActive, timestamps
│   │   │   - Manual constructors (default, parameterized, full)
│   │   │   - Manual getters and setters
│   │   │   - toString(), equals(), hashCode()
│   │   │   - Pre-update timestamp handling
│   │   │
│   │   └── UserRole.java
│   │       - Enum for user roles
│   │       - ADMIN, DONOR, RECIPIENT, ANALYST
│   │       - Display names mapping
│   │       - fromString() utility method
│   │
│   ├── dto/
│   │   ├── SignupRequest.java
│   │   │   - DTO for signup request
│   │   │   - Fields: fullName, email, password, role
│   │   │   - Validation annotations
│   │   │   - Manual getters/setters
│   │   │
│   │   ├── LoginRequest.java
│   │   │   - DTO for login request
│   │   │   - Fields: email, password
│   │   │   - Validation annotations
│   │   │   - Manual getters/setters
│   │   │
│   │   ├── SignupResponse.java
│   │   │   - Response for signup
│   │   │   - Fields: message, success, email
│   │   │   - Manual getters/setters
│   │   │
│   │   ├── LoginResponse.java
│   │   │   - Response for login
│   │   │   - Fields: message, role, fullName, email, success
│   │   │   - Manual getters/setters
│   │   │
│   │   └── ErrorResponse.java
│   │       - Standard error response format
│   │       - Fields: message, error, status, timestamp, path
│   │       - Manual getters/setters
│   │
│   ├── config/
│   │   └── SecurityConfig.java
│   │       - Spring Security configuration
│   │       - CORS setup for http://localhost:5173
│   │       - CSRF disabled for APIs
│   │       - BCryptPasswordEncoder bean
│   │       - Public/Protected endpoint configuration
│   │       - Exception handling
│   │
│   └── exception/
│       └── GlobalExceptionHandler.java
│           - Global exception handling
│           - IllegalArgumentException handler
│           - Validation exception handler
│           - 404 Not Found handler
│           - Generic exception handler
│           - Consistent error responses
│
├── src/main/resources/
│   ├── application.properties
│   │   - Server configuration (port 8080)
│   │   - MySQL database connection
│   │   - JPA/Hibernate settings
│   │   - Logging configuration
│   │   - CORS settings
│   │   - Jackson serialization settings
│   │
│   └── application-postgresql.properties
│       - PostgreSQL configuration (alternative)
│       - Database connection info
│       - Hibernate dialect for PostgreSQL
│
├── src/test/java/
│   └── (Unit tests - can be added)
│
├── pom.xml
│   - Maven project configuration
│   - Dependencies:
│     * Spring Boot Web
│     * Spring Data JPA
│     * Spring Security
│     * MySQL Driver
│     * PostgreSQL Driver
│     * Validation
│     * Test dependencies
│   - Build plugins
│   - Project metadata
│
├── README.md
│   - Complete project documentation
│   - Setup instructions
│   - API endpoints
│   - Database schema
│   - Configuration guide
│   - Troubleshooting
│
├── SETUP.md
│   - Quick start guide
│   - 5-minute setup
│   - Testing instructions
│   - Common issues
│
├── API_DOCUMENTATION.md
│   - Detailed API reference
│   - All endpoints with examples
│   - Request/Response formats
│   - Status codes
│   - cURL examples
│   - Postman setup
│
├── .gitignore
│   - Git ignore rules
│   - Maven, IDE, system files
│
└── (Other files)
    - .mvn/ (Maven wrapper - optional)
    - target/ (Build output - after mvn build)
```

---

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                    React Frontend                            │
│              (http://localhost:5173)                         │
└────────────────────────┬────────────────────────────────────┘
                         │ HTTP Requests
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                  Spring Boot Backend                         │
│              (http://localhost:8080)                         │
├─────────────────────────────────────────────────────────────┤
│                                                               │
│  ┌──────────────────────────────────────────────────────┐   │
│  │            AuthController                            │   │
│  │   - POST /api/auth/signup                            │   │
│  │   - POST /api/auth/login                             │   │
│  │   - GET /api/auth/health                             │   │
│  └──────────────────┬───────────────────────────────────┘   │
│                     │                                         │
│                     ▼                                         │
│  ┌──────────────────────────────────────────────────────┐   │
│  │            UserService                               │   │
│  │   - registerUser()                                   │   │
│  │   - loginUser()                                      │   │
│  │   - checkIfEmailExists()                             │   │
│  │   - Password encryption (BCrypt)                     │   │
│  └──────────────────┬───────────────────────────────────┘   │
│                     │                                         │
│                     ▼                                         │
│  ┌──────────────────────────────────────────────────────┐   │
│  │            UserRepository                            │   │
│  │   - Database queries                                 │   │
│  │   - JPA operations                                   │   │
│  └──────────────────┬───────────────────────────────────┘   │
│                     │                                         │
│                     ▼                                         │
│  ┌──────────────────────────────────────────────────────┐   │
│  │            Hibernate ORM                             │   │
│  │   - Object-Relational Mapping                        │   │
│  │   - Entity mapping                                   │   │
│  └──────────────────┬───────────────────────────────────┘   │
│                     │                                         │
│                     ▼                                         │
│  ┌──────────────────────────────────────────────────────┐   │
│  │            Spring Data JPA                           │   │
│  │   - Database abstraction                             │   │
│  │   - Query generation                                │   │
│  └──────────────────┬───────────────────────────────────┘   │
│                     │                                         │
└─────────────────────┼─────────────────────────────────────────┘
                      │
                      ▼
       ┌──────────────────────────────┐
       │    MySQL/PostgreSQL          │
       │    Database                  │
       │  (food_cycle_db)             │
       │                              │
       │  ┌──────────────────────┐   │
       │  │ users table          │   │
       │  │ - id                 │   │
       │  │ - fullName           │   │
       │  │ - email              │   │
       │  │ - password           │   │
       │  │ - role               │   │
       │  │ - isActive           │   │
       │  │ - timestamps         │   │
       │  └──────────────────────┘   │
       └──────────────────────────────┘
```

---

## 📦 Key Technologies

### Spring Boot Ecosystem
- **Spring Boot**: Framework for rapid development
- **Spring Web**: REST API support
- **Spring Data JPA**: Database access abstraction
- **Spring Security**: Authentication & authorization
- **Hibernate**: ORM framework

### Database
- **MySQL 8.0+**: Primary database
- **PostgreSQL 42.6**: Alternative option

### Development Tools
- **Maven**: Build and dependency management
- **Java 17**: Programming language
- **DevTools**: Hot reload during development

---

## 🔄 Request/Response Flow

### Signup Request Flow
```
1. Frontend → POST /api/auth/signup
   {fullName, email, password, role}
        ↓
2. Controller receives request
   - Validates input using @Valid
   - Calls UserService.registerUser()
        ↓
3. Service layer
   - Checks email uniqueness
   - Validates role
   - Encrypts password with BCrypt
   - Creates User entity
        ↓
4. Repository saves User
   - Hibernate maps object to SQL
   - Inserts row in users table
        ↓
5. Response to Frontend
   {message, success, email}
```

### Login Request Flow
```
1. Frontend → POST /api/auth/login
   {email, password}
        ↓
2. Controller receives request
   - Validates input
   - Calls UserService.loginUser()
        ↓
3. Service layer
   - Queries database by email
   - Compares passwords using BCrypt
   - Returns User object
        ↓
4. Response to Frontend
   {message, role, fullName, email, success}
```

---

## 🔐 Security Layers

1. **Input Validation**
   - @NotBlank, @Email, @Size annotations
   - MethodArgumentNotValidException handler

2. **Password Security**
   - BCryptPasswordEncoder (10 rounds)
   - Never stored in plain text

3. **CORS Protection**
   - Limited to http://localhost:5173
   - No credentials by default

4. **CSRF Protection**
   - Disabled for stateless REST APIs
   - Can be enabled for form-based endpoints

5. **Exception Handling**
   - GlobalExceptionHandler centralized
   - Consistent error responses
   - No sensitive information exposed

---

## 📊 Data Models

### User Entity
```
┌─────────────────────────────┐
│         User                │
├─────────────────────────────┤
│ id: Long (PK, Auto)         │
│ fullName: String            │
│ email: String (Unique)      │
│ password: String (Encrypted)│
│ role: UserRole (Enum)       │
│ isActive: Boolean           │
│ createdAt: LocalDateTime    │
│ updatedAt: LocalDateTime    │
└─────────────────────────────┘
```

### UserRole Enum
```
┌─────────────────────────────┐
│      UserRole               │
├─────────────────────────────┤
│ ADMIN                       │
│ DONOR                       │
│ RECIPIENT                   │
│ ANALYST                     │
└─────────────────────────────┘
```

---

## 🚀 Build & Run Process

```
Source Code (.java)
        ↓
   Maven Compiler
        ↓
    .class Files
        ↓
    JAR Packaging
        ↓
Spring Boot Runtime
        ↓
   Embedded Tomcat   ← listens on port 8080
        ↓
Application Ready ✅
```

---

## 📝 Coding Standards

✅ **Applied**:
- Manual getters/setters (No Lombok)
- Comprehensive Javadoc
- Meaningful variable names
- Service-Controller-Repository pattern
- DTOs for all I/O
- Global exception handling
- Input validation
- Consistent naming conventions

❌ **Not Applied**:
- Lombok annotations
- Hardcoded magic numbers
- God classes
- Tightly coupled code
- Silent exception handling

---

## 🧪 Testing Points

- Email uniqueness validation
- Password encryption/verification
- Role enum validation
- CORS headers
- Request validation
- Error scenarios
- Edge cases (null, empty strings)

---

## 📚 Dependencies Explained

| Dependency | Purpose |
|-----------|---------|
| spring-boot-starter-web | REST API support |
| spring-boot-starter-data-jpa | Database ORM |
| spring-boot-starter-security | Authentication |
| mysql-connector-j | MySQL driver |
| postgresql | PostgreSQL driver |
| spring-boot-starter-validation | Input validation |
| spring-boot-devtools | Live reload |
| spring-boot-starter-test | Unit testing |
| spring-security-test | Security testing |

---

## 🔍 Key Files Summary

| File | Purpose | Lines | Key Methods |
|------|---------|-------|-------------|
| User.java | Entity | ~200 | Getters, Setters, Constructors |
| UserService.java | Business Logic | ~150 | registerUser, loginUser |
| UserRepository.java | Data Access | ~30 | findByEmail, existsByEmail |
| AuthController.java | REST API | ~120 | signup, login, health |
| SecurityConfig.java | Security | ~80 | securityFilterChain, CORS |
| SignupRequest.java | DTO | ~60 | Getters, Setters |
| LoginRequest.java | DTO | ~50 | Getters, Setters |

---

**Total Lines of Code**: ~1000-1200 lines of production code

**No External Testing Frameworks**: Focus on core Spring Boot functionality

**Ready for Production**: With proper database backup and monitoring setup

---

For detailed information on any specific component, refer to the respective documentation files.
