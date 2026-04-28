# FoodCycle Backend - Quick Start Guide

## 🎯 Quick Setup (5 Minutes)

### Step 1: Prerequisites
Ensure you have:
- Java 17+ installed (`java -version`)
- Maven 3.6+ installed (`mvn -v`)
- MySQL 8.0+ running (or PostgreSQL)

### Step 2: Create Database
```sql
CREATE DATABASE food_cycle_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Step 3: Build & Run
```bash
# Navigate to backend directory
cd food-cycle-backend

# Build with Maven
mvn clean install

# Run the application
mvn spring-boot:run
```

✅ Backend will start at: `http://localhost:8080`

---

## 🔌 Testing the API

### Option 1: Using cURL

**Signup**:
```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "Test User",
    "email": "test@example.com",
    "password": "test123456",
    "role": "DONOR"
  }'
```

**Login**:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "test123456"
  }'
```

### Option 2: Using Postman

1. Open Postman
2. Create new POST request
3. URL: `http://localhost:8080/api/auth/signup`
4. Headers: `Content-Type: application/json`
5. Body (raw):
```json
{
  "fullName": "Test User",
  "email": "user@example.com",
  "password": "password123",
  "role": "ADMIN"
}
```
6. Click Send

---

## 🚀 Run Both Frontend & Backend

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

Access at: `http://localhost:5173`

---

## 📊 Database Schema

The application automatically creates the `users` table with:
- id (auto-increment primary key)
- fullName (varchar 100)
- email (varchar 150, unique)
- password (varchar 255, encrypted)
- role (enum: ADMIN, DONOR, RECIPIENT, ANALYST)
- isActive (boolean, default true)
- createdAt (timestamp)
- updatedAt (timestamp)

---

## 🆘 Common Issues

### Issue: Port 8080 already in use
**Solution**: Change port in `application.properties`:
```properties
server.port=8081
```

### Issue: Database connection failed
**Solution**: Verify MySQL is running:
```bash
# On Windows
net start MySQL80

# On Mac
brew services start mysql

# On Linux
sudo service mysql start
```

### Issue: Maven build fails
**Solution**: Clear cache and rebuild:
```bash
mvn clean install -U
```

---

## 📝 API Response Examples

### Successful Signup
```json
{
  "message": "Account created successfully. Please log in with your credentials.",
  "success": true,
  "email": "user@example.com"
}
```

### Successful Login
```json
{
  "message": "Login successful",
  "role": "DONOR",
  "fullName": "Test User",
  "email": "user@example.com",
  "success": true
}
```

### Error Response
```json
{
  "message": "Signup failed: Email already registered",
  "success": false,
  "email": null
}
```

---

## 🔑 Valid Roles

Use one of these values in the `role` field:

- `ADMIN` - Platform admin
- `DONOR` - Food donor
- `RECIPIENT` - Recipient organization
- `ANALYST` - Data analyst

---

## 🔐 Security Notes

✅ Passwords are encrypted using BCrypt
✅ CORS enabled for http://localhost:5173
✅ CSRF disabled for REST APIs
✅ Input validation on all endpoints
✅ Email uniqueness enforced

---

## 📦 Maven Commands

```bash
# Clean and build
mvn clean install

# Run tests
mvn test

# Run the app
mvn spring-boot:run

# Build JAR file
mvn clean package

# Run JAR file
java -jar target/food-cycle-backend-1.0.0.jar

# Skip tests during build
mvn clean install -DskipTests
```

---

## 🌡️ Health Check

Once running, test the backend:
```bash
curl http://localhost:8080/api/auth/health
```

Expected response:
```json
{
  "status": "Backend is running",
  "timestamp": "2024-04-08T10:30:00"
}
```

---

## 📚 Project Structure

```
food-cycle-backend/
├── src/main/java/com/foodcycle/
│   ├── controller/       # REST endpoints
│   ├── service/          # Business logic
│   ├── repository/       # Database access
│   ├── model/            # Entities & Enums
│   ├── dto/              # Request/Response objects
│   ├── config/           # Configuration classes
│   └── FoodCycleApplication.java
├── src/main/resources/
│   └── application.properties
├── pom.xml               # Dependencies
└── README.md
```

---

## 🎓 Key Components

### UserService
Handles user registration and authentication:
- `registerUser()` - Create new user with encrypted password
- `loginUser()` - Authenticate user
- `checkIfEmailExists()` - Validate email uniqueness
- Password encryption using BCrypt

### AuthController
REST endpoints:
- `POST /api/auth/signup` - User registration
- `POST /api/auth/login` - User login
- `GET /api/auth/health` - Health check

### SecurityConfig
- CORS configuration
- CSRF protection disabled for APIs
- Password encoder setup
- Public endpoint management

---

## ✅ What's Included

✅ Complete Entity with manual getters/setters
✅ DTOs for all requests/responses
✅ Repository layer with JPA
✅ Service layer with business logic
✅ REST Controller with error handling
✅ Spring Security configuration
✅ CORS setup for frontend
✅ Password encryption with BCrypt
✅ Input validation
✅ Database schema generation

❌ NOT included (by design)
- Lombok (manually written code)
- JWT tokens (basic auth only)
- Database seeding
- Swagger/OpenAPI documentation

---

## 🚀 Next Steps

1. ✅ Start backend: `mvn spring-boot:run`
2. ✅ Start frontend: `npm run dev`
3. ✅ Test signup endpoint
4. ✅ Test login endpoint
5. ✅ Connect frontend to backend APIs

---

## 💡 Tips

- Use Postman for API testing before integrating with frontend
- Monitor logs with `logging.level.com.foodcycle=DEBUG`
- Check browser DevTools for CORS issues
- Ensure MySQL port 3306 is accessible
- Keep backend running while developing frontend

---

**You're all set!** 🎉 The backend is ready to serve your FoodCycle application!

For detailed documentation, see `README.md`
