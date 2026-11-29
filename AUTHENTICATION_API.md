# Journal Application - JWT Authentication System Documentation

## Overview
This document describes the complete JWT-based authentication system added to the Journal Application. This authentication system can be used for both the Journal App and future projects like the Hotel Booking App.

## Architecture

### Components

#### 1. **DTOs (Data Transfer Objects)**
- **AuthRequest**: Contains username and password for login
- **SignupRequest**: Contains username, email, password, and confirmPassword for registration
- **AuthResponse**: Contains token, username, email, message, and success flag
- **ApiResponse**: Generic response wrapper for all API responses

#### 2. **Service Layer**
- **AuthService**: Handles all authentication business logic
  - `register()`: User registration with validation
  - `login()`: User authentication
  - `verifyToken()`: Token validation

#### 3. **Controller Layer**
- **AuthController**: REST endpoints for authentication
  - `POST /api/auth/register`: Register new user
  - `POST /api/auth/login`: Login user
  - `POST /api/auth/verify`: Verify JWT token
  - `GET /api/auth/health`: Health check

#### 4. **Security Configuration**
- **SpringSecurity**: Updated to allow public access to auth endpoints
  - `/api/auth/register` - permitAll
  - `/api/auth/login` - permitAll
  - `/api/auth/health` - permitAll
  - `/api/auth/verify` - requires authentication
  - `/journal/**` - requires authentication
  - `/user/**` - requires authentication
  - `/admin/**` - requires ADMIN role

#### 5. **Repository**
- **UserRepository**: Extended with new methods
  - `findByEmail()`: Find user by email
  - `existsByUserName()`: Check if username exists
  - `existsByEmail()`: Check if email exists

#### 6. **Entity Updates**
- **User**: Email field is now indexed with unique constraint

## API Endpoints

### 1. Register New User
```
POST /api/auth/register
Content-Type: application/json

{
    "userName": "john_doe",
    "email": "john@example.com",
    "password": "password123",
    "confirmPassword": "password123"
}

Response (201 Created):
{
    "success": true,
    "message": "Registration successful",
    "data": {
        "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
        "userName": "john_doe",
        "email": "john@example.com",
        "message": "User registered successfully",
        "success": true
    },
    "timestamp": 1620000000000
}

Response (400 Bad Request):
{
    "success": false,
    "message": "Username already exists",
    "timestamp": 1620000000000
}
```

**Validation Rules:**
- Username: Required, must be unique
- Email: Required, must be valid email format, must be unique
- Password: Required, minimum 6 characters
- Confirm Password: Must match password field

### 2. Login User
```
POST /api/auth/login
Content-Type: application/json

{
    "userName": "john_doe",
    "password": "password123"
}

Response (200 OK):
{
    "success": true,
    "message": "Login successful",
    "data": {
        "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
        "userName": "john_doe",
        "email": "john@example.com",
        "message": "Login successful",
        "success": true
    },
    "timestamp": 1620000000000
}

Response (401 Unauthorized):
{
    "success": false,
    "message": "Invalid username or password",
    "timestamp": 1620000000000
}
```

### 3. Verify Token
```
POST /api/auth/verify
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

Response (200 OK):
{
    "success": true,
    "message": "Token is valid",
    "data": "john_doe",
    "timestamp": 1620000000000
}

Response (401 Unauthorized):
{
    "success": false,
    "message": "Token is invalid or expired",
    "timestamp": 1620000000000
}
```

### 4. Health Check
```
GET /api/auth/health

Response (200 OK):
{
    "success": true,
    "message": "Auth service is running",
    "timestamp": 1620000000000
}
```

## JWT Token Details

### Token Properties
- **Algorithm**: HS256 (HMAC with SHA-256)
- **Secret Key**: TaK+HaV^uvCHEFsEVfypW#7g9^k*Z8$V (defined in JwtUtil)
- **Expiration**: 1 hour from creation
- **Claims**: Contains username as subject

### Token Usage
Include the token in the Authorization header for protected endpoints:
```
Authorization: Bearer <your_jwt_token>
```

## Usage Examples

### cURL Examples

**Register:**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "john_doe",
    "email": "john@example.com",
    "password": "password123",
    "confirmPassword": "password123"
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "john_doe",
    "password": "password123"
  }'
```

**Verify Token:**
```bash
curl -X POST http://localhost:8080/api/auth/verify \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

**Access Protected Endpoint:**
```bash
curl -X GET http://localhost:8080/user \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### JavaScript/Frontend Example

```javascript
// Registration
const registerUser = async () => {
  const response = await fetch('http://localhost:8080/api/auth/register', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      userName: 'john_doe',
      email: 'john@example.com',
      password: 'password123',
      confirmPassword: 'password123'
    })
  });
  
  const data = await response.json();
  if (data.success) {
    localStorage.setItem('token', data.data.token);
    console.log('Registration successful!');
  }
};

// Login
const loginUser = async () => {
  const response = await fetch('http://localhost:8080/api/auth/login', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      userName: 'john_doe',
      password: 'password123'
    })
  });
  
  const data = await response.json();
  if (data.success) {
    localStorage.setItem('token', data.data.token);
    console.log('Login successful!');
  }
};

// Using token in requests
const getProtectedData = async () => {
  const token = localStorage.getItem('token');
  const response = await fetch('http://localhost:8080/user', {
    method: 'GET',
    headers: {
      'Authorization': `Bearer ${token}`
    }
  });
  
  const data = await response.json();
  return data;
};
```

## Database Schema

### Users Collection
The authentication system stores users in MongoDB with the following structure:

```json
{
  "_id": ObjectId,
  "userName": "john_doe",
  "email": "john@example.com",
  "password": "$2a$10$...", // BCrypt encrypted
  "roles": ["USER"],
  "sentimentAnalysis": false,
  "journalEntries": []
}
```

**Indexes:**
- `userName`: Unique
- `email`: Unique

## Security Features

1. **Password Encryption**: BCrypt hashing algorithm
2. **JWT Token**: Secure token-based authentication
3. **Token Expiration**: 1-hour token validity
4. **Role-Based Access Control**: USER and ADMIN roles
5. **CORS Configuration**: Allows specific origins
6. **CSRF Protection**: Disabled for API (stateless authentication)
7. **Stateless Sessions**: No server-side session storage

## Error Handling

### Validation Errors
- 400 Bad Request: Input validation failed
- Error message indicates specific validation issue

### Authentication Errors
- 401 Unauthorized: Invalid credentials or expired token
- Error message: "Invalid username or password"

### Server Errors
- 500 Internal Server Error: Unexpected server error
- Error message includes error details

## Migration Guide for Hotel Booking App

To use this authentication system in the Hotel Booking App:

1. **Extend User Entity**: Add hotel-specific fields
   ```java
   @Document(collection = "users")
   public class User {
       // Existing auth fields...
       private String hotelName;
       private String phoneNumber;
       private List<String> preferences;
   }
   ```

2. **Create Hotel Entities**: Create entities for hotels, rooms, bookings
3. **Reuse Auth Components**: All auth classes work as-is
4. **Update Security Config**: Add hotel-specific endpoints
5. **Create Hotel Controllers**: Create booking and room endpoints

## Configuration

### Application Properties
```yaml
server:
  port: 8080

spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/journalApp
  security:
    jwt:
      secret: TaK+HaV^uvCHEFsEVfypW#7g9^k*Z8$V
      expiration: 3600000 # 1 hour in milliseconds
```

## Testing the API

### Using Postman

1. **Create Register Request**
   - Method: POST
   - URL: http://localhost:8080/api/auth/register
   - Body: JSON (see examples above)

2. **Create Login Request**
   - Method: POST
   - URL: http://localhost:8080/api/auth/login
   - Body: JSON (see examples above)

3. **Create Verify Request**
   - Method: POST
   - URL: http://localhost:8080/api/auth/verify
   - Headers: Authorization: Bearer <token>

## Troubleshooting

### Token Expired
- Issue: 401 response with "Token is invalid or expired"
- Solution: Login again to get a new token

### Invalid Credentials
- Issue: 401 response with "Invalid username or password"
- Solution: Check username and password are correct

### Email Already Exists
- Issue: 400 response during registration
- Solution: Use a different email address

### Username Already Exists
- Issue: 400 response during registration
- Solution: Use a different username

## Future Enhancements

1. **Email Verification**: Send confirmation email before activation
2. **Password Reset**: Allow users to reset forgotten passwords
3. **Refresh Token**: Implement refresh token for better UX
4. **Two-Factor Authentication**: Add 2FA for enhanced security
5. **Social Login**: Integrate Google, GitHub OAuth
6. **Rate Limiting**: Prevent brute force attacks
7. **Audit Logging**: Log authentication events
8. **Token Revocation**: Implement token blacklist

## Files Created/Modified

### New Files Created
- `/model/AuthRequest.java`
- `/model/AuthResponse.java`
- `/model/SignupRequest.java`
- `/model/ApiResponse.java`
- `/service/AuthService.java`
- `/controller/AuthController.java`

### Modified Files
- `/repository/UserRepository.java` - Added new query methods
- `/entity/User.java` - Added unique constraint to email
- `/config/SpringSecurity.java` - Updated security rules

## Conclusion

This JWT authentication system provides a robust, secure, and scalable solution for user authentication. It can be easily extended and customized for different applications like the Hotel Booking App.

For questions or issues, please refer to the Spring Security and JWT documentation.

