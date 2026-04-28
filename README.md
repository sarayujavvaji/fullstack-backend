# FoodCycle Backend - Spring Boot API

A complete Spring Boot backend for the FoodCycle application - a food waste management platform that connects food donors, recipient organizations, admins, and data analysts.

## 🚀 Tech Stack

- **Framework**: Spring Boot 3.1.5
- **Language**: Java 17
- **Database**: MySQL 8.0+ (or PostgreSQL 42.6.0)
- **ORM**: Hibernate JPA
- **Security**: Spring Security with BCrypt
- **Build Tool**: Maven
- **Authentication**: Form-based + HTTP Basic

## 📁 Project Structure

```
food-cycle-backend/
├── src/main/java/com/foodcycle/
│   ├── controller/
│   │   └── AuthController.java          # REST API endpoints
│   ├── service/
│   │   └── UserService.java             # Business logic layer
│   ├── repository/
│   │   └── UserRepository.java          # Data access layer
│   ├── model/
│   │   ├── User.java                    # User entity
│   │   └── UserRole.java                # Role enum
│   ├── dto/
│   │   ├── SignupRequest.java           # Signup DTO
│   │   ├── LoginRequest.java            # Login DTO
│   │   ├── SignupResponse.java          # Signup response
│   │   └── LoginResponse.java           # Login response
│   ├── config/
│   │   └── SecurityConfig.java          # Security configuration
│   └── FoodCycleApplication.java        # Main application class
├── src/main/resources/
│   └── application.properties           # Configuration file
├── pom.xml                              # Maven dependencies
└── README.md                            # This file
```

## 🔧 Prerequisites

- Java 17+ (JDK)
- Maven 3.6+
- MySQL 8.0+ or PostgreSQL 42.6.0
- IDE: IntelliJ IDEA, Eclipse, or VS Code with Java extensions

## 📥 Installation & Setup

### 1. Clone/Navigate to Project
```bash
cd food-cycle-backend
```

### 2. Create Database
```sql
CREATE DATABASE food_cycle_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configure Database Connection
Edit `src/main/resources/application.properties`:

**For MySQL:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/food_cycle_db
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

**For PostgreSQL:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/food_cycle_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### 4. Build Project
```bash
mvn clean install
```

### 5. Run Application
```bash
mvn spring-boot:run
```

Or compile and run JAR:
```bash
mvn package
java -jar target/food-cycle-backend-1.0.0.jar
```

The application will start on **http://localhost:8080**

## 📊 Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'DONOR', 'RECIPIENT', 'ANALYST') NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
);
```

## 👥 User Roles

- **ADMIN**: Manage platform content, oversee user interactions, and ensure data accuracy
- **DONOR** (Food Donor): List surplus food, coordinate donations, and track impact
- **RECIPIENT** (Recipient Organization): Request food donations, manage logistics, and distribute
- **ANALYST** (Data Analyst): Track food waste trends, analyze data, and generate reports

## 🔐 API Endpoints

### Authentication Endpoints

#### 1. Signup
**Endpoint**: `POST /api/auth/signup`

**Request Body**:
```json
{
  "fullName": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "DONOR"
}
```

**Success Response** (201 CREATED):
```json
{
  "message": "Account created successfully. Please log in with your credentials.",
  "success": true,
  "email": "john@example.com"
}
```

**Error Response** (400 BAD REQUEST):
```json
{
  "message": "Signup failed: Email already registered",
  "success": false,
  "email": null
}
```

#### 2. Login
**Endpoint**: `POST /api/auth/login`

**Request Body**:
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```

**Success Response** (200 OK):
```json
{
  "message": "Login successful",
  "role": "DONOR",
  "fullName": "John Doe",
  "email": "john@example.com",
  "success": true
}
```

**Error Response** (400 BAD REQUEST):
```json
{
  "message": "Login failed: Invalid password",
  "role": null,
  "fullName": null,
  "email": null,
  "success": false
}
```

#### 3. Health Check
**Endpoint**: `GET /api/auth/health`

**Response** (200 OK):
```json
{
  "status": "Backend is running",
  "timestamp": "2024-04-08T10:30:00"
}
```

## 🔒 Security Features

### Password Encryption
- Uses **BCryptPasswordEncoder** for secure password hashing
- Passwords are never stored in plain text
- Salting is automatically handled by BCrypt

### CORS Configuration
- Enabled for React frontend at `http://localhost:5173`
- Supports all HTTP methods (GET, POST, PUT, DELETE, OPTIONS)
- Credentials are allowed

### CSRF Protection
- CSRF protection is disabled for stateless REST APIs
- Production should use CSRF tokens for form-based submissions

### Validation
- Email format validation
- Password minimum length (6 characters)
- Full name length validation (2-100 characters)
- Required field validation

## 🧪 Testing API Endpoints

### Using cURL

**Signup**:
```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Jane Smith",
    "email": "jane@example.com",
    "password": "password123",
    "role": "RECIPIENT"
  }'
```

**Login**:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "jane@example.com",
    "password": "password123"
  }'
```

### Using Postman

1. Create a new POST request
2. Set URL: `http://localhost:8080/api/auth/signup`
3. Set Headers: `Content-Type: application/json`
4. Set Body (raw JSON):
```json
{
  "fullName": "Test User",
  "email": "test@example.com",
  "password": "test123456",
  "role": "DONOR"
}
```
5. Click Send

## 🌐 React Frontend Integration

The React frontend (food-cycle) will communicate with this backend using:

```javascript
// Signup
fetch('http://localhost:8080/api/auth/signup', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    fullName: 'John Doe',
    email: 'john@example.com',
    password: 'password123',
    role: 'DONOR'
  })
})

// Login
fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    email: 'john@example.com',
    password: 'password123'
  })
})
```

## 📝 Key Features

✅ Fully typed DTOs and Entities
✅ Manual getters/setters (No Lombok)
✅ Comprehensive error handling
✅ Input validation with detailed messages
✅ BCrypt password encryption
✅ CORS enabled for frontend
✅ CSRF protection disabled for APIs
✅ Hibernate ORM with JPA
✅ Clean service-repository pattern
✅ Role-based user management

## 🛠️ Configuration Properties

**Key properties in application.properties**:
- `server.port`: REST API port (default: 8080)
- `spring.datasource.url`: Database connection URL
- `spring.jpa.hibernate.ddl-auto`: Schema generation (update/create/validate)
- `spring.jpa.show-sql`: Show generated SQL in logs
- `logging.level.*`: Logging levels for different packages

## 📚 Dependencies

### Core
- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Security
- Spring Validation

### Database
- MySQL Connector
- PostgreSQL Driver

### Development
- Spring Boot DevTools

## 🚨 Troubleshooting

### Database Connection Failed
```
Error: java.sql.SQLException: Unknown database 'food_cycle_db'
```
**Solution**: Create the database first using SQL:
```sql
CREATE DATABASE food_cycle_db;
```

### Port Already in Use
```
Error: Address already in use: bind
```
**Solution**: Change port in application.properties:
```properties
server.port=8081
```

### BCrypt Password Mismatch
- Ensure passwords are encoded before storage (handled by UserService)
- Use the same BCryptPasswordEncoder instance for matching

## 📦 Building Production JAR

```bash
mvn clean package -DskipTests
```

JAR file will be generated at: `target/food-cycle-backend-1.0.0.jar`

## 🔄 Running Side-by-Side

Run both frontend and backend together:

**Terminal 1 - Backend**:
```bash
cd food-cycle-backend
mvn spring-boot:run
```

**Terminal 2 - Frontend**:
```bash
cd food-cycle
npm run dev
```

Then access the application at `http://localhost:5173`

## 📖 Additional Resources

- [Spring Boot Official Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [Hibernate ORM Guide](https://hibernate.org/orm/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Maven Guide](https://maven.apache.org/guides/index.html)

## 📄 License

This project is provided as-is for educational purposes.

---

**Happy Coding!** 🚀

For questions or issues, please refer to the code documentation and Spring Boot guides.
