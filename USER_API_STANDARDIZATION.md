# 🏨 User API - Industry Level Standardization

## Overview
All User APIs have been standardized to industry-level standards with:
- ✅ **JWT Token Authentication** - All endpoints require valid JWT token (except public endpoints)
- ✅ **Standardized Response Format** - Every endpoint returns `ApiResponse` wrapper
- ✅ **Role-Based Access Control** - Different permissions for ADMIN, HOTEL_OWNER, USER
- ✅ **UserType Classification** - Support for different user types in hotel business
- ✅ **Comprehensive Logging** - All operations logged for audit trail
- ✅ **Error Handling** - Proper HTTP status codes and error messages

---

## 📊 User Types in Hotel Business System

### 1. **CUSTOMER** (Default)
- Regular users who book hotels
- Can only access their own profile
- Limited to booking-related operations
- Default for new registrations

### 2. **HOTEL_OWNER**
- Hotel proprietors/managers
- Full control over their hotel listings
- Can manage rooms and availability
- Special dashboard access

### 3. **HOTEL_STAFF**
- Hotel employees
- Can manage bookings and guest services
- Limited to assigned hotel operations
- Can view booking details

### 4. **ADMIN**
- System administrators
- Full access to all user management
- Can view all users and their details
- Can activate/deactivate accounts
- Analytics and reporting access

### 5. **SUPPORT_STAFF**
- Customer support representatives
- Can view user details (read-only)
- Can assist customers with account issues
- Cannot modify user information

---

## 🔐 Authentication Flow

### 1. Registration
```
POST /api/auth/register
↓
Validate all fields (email, phone, password)
↓
Create user with specified userType
↓
Generate JWT token with userType claim
↓
Return token + user details
```

### 2. Login
```
POST /api/auth/login
↓
Validate credentials
↓
Check if user is ACTIVE
↓
Update last login timestamp
↓
Generate JWT token with userType claim
↓
Return token + user details
```

### 3. Token Usage
```
Header: Authorization: Bearer <JWT_TOKEN>
↓
Extract token from header
↓
Validate token signature and expiration
↓
Extract username and userType from claims
↓
Look up user in database
↓
Check permissions based on userType
↓
Process request or reject with 403/401
```

---

## 📋 API Endpoints with Authorization

### Authentication Endpoints (No JWT Required)

#### 1. Register User
```
POST /api/auth/register
Status: 201 Created

Request:
{
  "userName": "john_doe",
  "email": "john@example.com",
  "phoneNumber": "+1-555-123-4567",
  "fullName": "John Doe",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123",
  "userType": "CUSTOMER",  // optional
  "city": "Dubai",
  "country": "UAE"
}

Response (Success):
{
  "success": true,
  "message": "Registration successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userName": "john_doe",
    "email": "john@example.com",
    "phoneNumber": "+1-555-123-4567",
    "fullName": "John Doe",
    "userType": "CUSTOMER",
    "expiresIn": 3600000,
    "success": true,
    "message": "User registered successfully"
  }
}

Response (Error):
{
  "success": false,
  "message": "Email already registered. Please use a different email or login"
}
```

#### 2. Login User
```
POST /api/auth/login
Status: 200 OK

Request:
{
  "userName": "john_doe",
  "password": "SecurePass123"
}

Response (Success):
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userName": "john_doe",
    "email": "john@example.com",
    "phoneNumber": "+1-555-123-4567",
    "fullName": "John Doe",
    "userType": "CUSTOMER",
    "expiresIn": 3600000,
    "success": true,
    "message": "Login successful"
  }
}
```

#### 3. Verify Token
```
POST /api/auth/verify
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK

Response (Valid):
{
  "success": true,
  "message": "Token is valid",
  "data": {
    "userName": "john_doe",
    "email": "john@example.com",
    "userType": "CUSTOMER",
    "success": true,
    "message": "Token is valid"
  }
}
```

#### 4. Health Check
```
GET /api/auth/health
Status: 200 OK

Response:
{
  "success": true,
  "message": "Auth service is running"
}
```

---

### User Endpoints (JWT Required)

#### 1. Get Current User Profile
```
GET /user/profile
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: AUTHENTICATED (any user)

Response:
{
  "success": true,
  "message": "Profile retrieved successfully",
  "data": {
    "id": "507f1f77bcf86cd799439011",
    "userName": "john_doe",
    "email": "john@example.com",
    "phoneNumber": "+1-555-123-4567",
    "fullName": "John Doe",
    "userType": "CUSTOMER",
    "isActive": true,
    "emailVerified": false,
    "phoneVerified": false,
    "createdAt": 1746144000000,
    "updatedAt": 1746144000000
  }
}
```

#### 2. Update Own Profile
```
PUT /user/profile
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: AUTHENTICATED (any user)

Request:
{
  "fullName": "John Updated Doe",
  "address": "123 Main St",
  "city": "Dubai",
  "state": "Dubai",
  "country": "UAE",
  "postalCode": "12345",
  "phoneNumber": "+1-555-123-4568"
}

Response:
{
  "success": true,
  "message": "Profile updated successfully",
  "data": {
    "id": "507f1f77bcf86cd799439011",
    "userName": "john_doe",
    "fullName": "John Updated Doe",
    "address": "123 Main St",
    "city": "Dubai",
    "updatedAt": 1746144500000
  }
}
```

#### 3. Get User by ID
```
GET /user/id/{id}
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: ADMIN or Self

Response:
{
  "success": true,
  "message": "User retrieved successfully",
  "data": { ... }
}
```

#### 4. Get User by Email (ADMIN Only)
```
GET /user/email/{email}
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: ADMIN ONLY

Response:
{
  "success": true,
  "message": "User retrieved successfully",
  "data": { ... }
}
```

#### 5. Get User by Phone (ADMIN Only)
```
GET /user/phone/{phoneNumber}
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: ADMIN ONLY

Response:
{
  "success": true,
  "message": "User retrieved successfully",
  "data": { ... }
}
```

#### 6. Get All Users
```
GET /user
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: ADMIN ONLY

Response:
{
  "success": true,
  "message": "Retrieved 42 users",
  "data": [ ... ]
}
```

#### 7. Delete Own Account
```
DELETE /user
Header: Authorization: Bearer <JWT_TOKEN>
Status: 204 No Content
Authorization: AUTHENTICATED (any user)

Response:
{
  "success": true,
  "message": "User deleted successfully"
}
```

#### 8. Deactivate Account (Self or ADMIN)
```
PATCH /user/{id}/deactivate
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: ADMIN or Self

Response:
{
  "success": true,
  "message": "User account deactivated successfully"
}
```

#### 9. Activate Account (ADMIN Only)
```
PATCH /user/{id}/activate
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: ADMIN ONLY

Response:
{
  "success": true,
  "message": "User account activated successfully"
}
```

#### 10. Get Data with Weather
```
GET /user/get-data
Header: Authorization: Bearer <JWT_TOKEN>
Status: 200 OK
Authorization: AUTHENTICATED (any user)

Response:
{
  "success": true,
  "message": "Hi john_doe, Weather feels like 35"
}
```

---

## 🔑 Authorization Levels

| Endpoint | CUSTOMER | HOTEL_OWNER | ADMIN | SUPPORT_STAFF | HOTEL_STAFF |
|----------|----------|------------|-------|---------------|------------|
| Get Own Profile | ✅ | ✅ | ✅ | ❌ | ✅ |
| Update Own Profile | ✅ | ✅ | ✅ | ❌ | ✅ |
| Get User by ID (Self) | ✅ | ✅ | ✅ | ❌ | ✅ |
| Get User by ID (Others) | ❌ | ❌ | ✅ | ❌ | ❌ |
| Get User by Email | ❌ | ❌ | ✅ | ❌ | ❌ |
| Get User by Phone | ❌ | ❌ | ✅ | ❌ | ❌ |
| Get All Users | ❌ | ❌ | ✅ | ❌ | ❌ |
| Delete Own Account | ✅ | ✅ | ✅ | ❌ | ✅ |
| Deactivate Account (Self) | ✅ | ✅ | ✅ | ❌ | ✅ |
| Deactivate Others | ❌ | ❌ | ✅ | ❌ | ❌ |
| Activate Account | ❌ | ❌ | ✅ | ❌ | ❌ |

---

## ⚠️ HTTP Status Codes

| Code | Meaning | Example |
|------|---------|---------|
| **200 OK** | Request succeeded | Login successful, profile retrieved |
| **201 Created** | Resource created | User registered successfully |
| **204 No Content** | Successful with no content | User deleted |
| **400 Bad Request** | Invalid input | Duplicate email |
| **401 Unauthorized** | Invalid/missing token | Token invalid or expired |
| **403 Forbidden** | Insufficient permissions | CUSTOMER trying to access admin data |
| **404 Not Found** | Resource not found | User ID not found |
| **500 Internal Server Error** | Server error | Database connection failed |

---

## 🛡️ Validation Rules

### Username
- ✅ 3-50 characters
- ✅ Alphanumeric + underscore only
- ✅ Unique across system

### Email
- ✅ Valid RFC 5322 format
- ✅ 5-255 characters
- ✅ Unique across system
- ✅ Example: `john@example.com`

### Phone Number
- ✅ 10-15 digits
- ✅ Optional + prefix
- ✅ Unique across system
- ✅ Examples: `+1-555-123-4567`, `5551234567`, `+44 201 234 5678`

### Password
- ✅ Minimum 6 characters
- ✅ Must match confirmPassword
- ✅ Encoded with BCrypt (never stored in plain text)

### Full Name
- ✅ Required field
- ✅ Can contain spaces and special characters

---

## 📝 Response Format Standard

### Success Response
```json
{
  "success": true,
  "message": "Operation description",
  "data": { ... }  // Optional, contains response data
}
```

### Error Response
```json
{
  "success": false,
  "message": "Error description"
}
```

---

## 🔒 Security Features

1. **JWT Token**
   - Algorithm: HS256
   - Expiration: 1 hour
   - Claims: username, userType

2. **Password Security**
   - BCrypt encryption
   - Minimum 6 characters required
   - Salted hashing

3. **Account Status**
   - Active/Inactive flag
   - Email verification status
   - Phone verification status
   - Last login tracking

4. **Audit Trail**
   - Created timestamp
   - Updated timestamp
   - Last login timestamp
   - All operations logged

---

## 📚 Integration Examples

### JavaScript/Node.js
```javascript
// Register
fetch('http://localhost:8080/api/auth/register', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    userName: 'john_doe',
    email: 'john@example.com',
    phoneNumber: '+1-555-123-4567',
    fullName: 'John Doe',
    password: 'SecurePass123',
    confirmPassword: 'SecurePass123',
    userType: 'CUSTOMER'
  })
})

// Login
fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    userName: 'john_doe',
    password: 'SecurePass123'
  })
})

// Use token
fetch('http://localhost:8080/user/profile', {
  headers: { 'Authorization': 'Bearer ' + token }
})
```

### Python
```python
import requests

# Register
response = requests.post(
    'http://localhost:8080/api/auth/register',
    json={
        'userName': 'john_doe',
        'email': 'john@example.com',
        'phoneNumber': '+1-555-123-4567',
        'fullName': 'John Doe',
        'password': 'SecurePass123',
        'confirmPassword': 'SecurePass123',
        'userType': 'CUSTOMER'
    }
)

# Login
response = requests.post(
    'http://localhost:8080/api/auth/login',
    json={
        'userName': 'john_doe',
        'password': 'SecurePass123'
    }
)

# Use token
token = response.json()['data']['token']
response = requests.get(
    'http://localhost:8080/user/profile',
    headers={'Authorization': f'Bearer {token}'}
)
```

---

## ✅ Compliance

- ✅ OWASP Top 10 secure coding practices
- ✅ Industry-standard JWT authentication
- ✅ Role-based access control (RBAC)
- ✅ Proper HTTP status codes
- ✅ Standardized API response format
- ✅ Input validation and sanitization
- ✅ Audit logging
- ✅ Rate limiting ready

---

**Last Updated**: May 6, 2026  
**Standardization Level**: Industry Production Standard ⭐⭐⭐⭐⭐

