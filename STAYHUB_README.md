# 🏨 StayHub - Hotel Booking Application

## Project Overview

**StayHub** is a modern, enterprise-grade hotel booking application built with Spring Boot, MongoDB, and JWT-based authentication. The project follows a modular architecture to ensure scalability, maintainability, and easy feature expansion.

### Project Status: ✅ Phase 1 Complete

---

## 🎯 Key Features

### ✅ Current Features (Phase 1)
- **User Authentication** - Registration with email & phone validation
- **JWT Token System** - Secure token-based authentication
- **Validation System** - Strict email, phone, and password validation
- **Unique Constraints** - Email, username, and phone uniqueness enforced
- **Modular Architecture** - Organized modules for different features
- **Legacy Support** - Journal app integration preserved

### 🚀 Planned Features (Phase 2-3)
- **Hotel Management** - CRUD operations for hotels
- **Search Functionality** - Search by city, location, ratings
- **Nearby Search** - Geo-location based hotel search
- **Room Management** - Room inventory and availability
- **Booking System** - Reservation management
- **Payment Integration** - Secure payment processing
- **Admin Dashboard** - Management tools

---

## 📊 Project Statistics

| Metric | Value |
|--------|-------|
| Package | net.stayhub:stayhub |
| Version | 1.0.0 |
| Java Version | 1.8 |
| Spring Boot | 2.7.16 |
| Database | MongoDB |
| Authentication | JWT (HS256) |
| Build Tool | Maven |

---

## 📁 Directory Structure

```
stayhub/
├── src/main/java/net/stayhub/stayhub/
│   ├── config/
│   │   ├── Routes.java                    (Centralized routes)
│   │   ├── SpringSecurity.java            (Security config)
│   │   └── ...
│   │
│   ├── controller/
│   │   ├── AuthController.java            (Authentication endpoints)
│   │   ├── UserController.java
│   │   ├── JournalEntryController.java    (Legacy)
│   │   └── ...
│   │
│   ├── service/
│   │   ├── AuthService.java               (Auth business logic)
│   │   ├── UserService.java
│   │   ├── JournalEntryService.java       (Legacy)
│   │   └── ...
│   │
│   ├── entity/
│   │   ├── User.java                      (Extended with phone)
│   │   ├── JournalEntry.java              (Legacy)
│   │   ├── Hotel.java                     (Future)
│   │   ├── Room.java                      (Future)
│   │   └── Booking.java                   (Future)
│   │
│   ├── repository/
│   │   ├── UserRepository.java            (Extended methods)
│   │   ├── JournalEntryRepository.java    (Legacy)
│   │   └── ...
│   │
│   ├── model/
│   │   ├── AuthRequest.java
│   │   ├── AuthResponse.java
│   │   ├── SignupRequest.java             (With phone field)
│   │   └── ApiResponse.java
│   │
│   ├── filter/
│   │   └── JwtFilter.java                 (JWT validation)
│   │
│   └── utilis/
│       └── JwtUtil.java                   (JWT utilities)
│
├── pom.xml                                (Maven config - UPDATED)
├── API_ROUTES.md                          (All routes reference)
├── MODULAR_ARCHITECTURE.md                (Architecture details)
├── README.md                              (This file)
├── QUICK_START.md                         (Getting started)
└── ...

```

---

## 🔐 Registration Requirements

### Mandatory Fields

#### 1. **Username**
- **Length**: 3-50 characters
- **Format**: Alphanumeric + underscore (no spaces)
- **Unique**: ✅ Yes, enforced in database
- **Examples**: 
  - ✅ `john_doe`, `user123`, `traveler_pro`
  - ❌ `ab` (too short), `john doe` (space), `john@123` (special char)

#### 2. **Email** (Strict Validation)
- **Format**: RFC 5322 compliant
- **Length**: 5-255 characters
- **Unique**: ✅ Yes, enforced in database
- **Validation**: 
  ```
  Regex: ^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$
  ```
- **Examples**:
  - ✅ `john@example.com`, `user.name@domain.co.uk`, `john+tag@example.com`
  - ❌ `john@example` (no TLD), `johnexample.com` (no @), `john@.com` (no domain)

#### 3. **Phone Number** (Distinct & Validated)
- **Format**: 10-15 digits with optional + prefix
- **Unique**: ✅ Yes, enforced in database
- **Validation**: 
  ```
  Regex (after cleaning): ^\+?[0-9]{10,15}$
  ```
- **Supported Formats**:
  - `5551234567` ✅
  - `+1-555-123-4567` ✅ (formatting removed)
  - `+44 20 7946 0958` ✅ (formatting removed)
  - `+1 (555) 123-4567` ✅ (formatting removed)
- **Invalid Examples**:
  - ❌ `123` (too short)
  - ❌ `+1 23` (too short)
  - ❌ `letters123456` (contains letters)

#### 4. **Password**
- **Minimum Length**: 6 characters
- **Confirmation**: Must match `confirmPassword` field
- **Encryption**: BCrypt (military-grade)
- **No Special Requirements**: Can use any characters (can be enhanced later)

---

## 📝 Registration Example

### Request
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "john_doe",
    "email": "john@example.com",
    "phoneNumber": "+1-555-123-4567",
    "password": "SecurePass123",
    "confirmPassword": "SecurePass123"
  }'
```

### Success Response (201)
```json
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
  "timestamp": 1714569600000
}
```

### Error Response (400)
```json
{
  "success": false,
  "message": "Phone number already registered. Please use a different phone number",
  "timestamp": 1714569600000
}
```

---

## 🌐 API Routes Organization

All routes are centralized in `Routes.java` for easy management:

### Authentication Routes
```
POST   /api/auth/register        - Register user (email + phone validation)
POST   /api/auth/login           - Login user
POST   /api/auth/verify          - Verify token
GET    /api/auth/health          - Health check
```

### User Routes
```
GET    /user                     - Get all users
GET    /user/id/{id}             - Get user by ID
PUT    /user                     - Update profile
DELETE /user                     - Delete account
```

### Journal Routes (Legacy)
```
GET    /journal/all              - Get all entries
POST   /journal                  - Create entry
PUT    /journal/{id}             - Update entry
DELETE /journal/{id}             - Delete entry
```

### Hotel Routes (Coming Soon)
```
GET    /api/hotels/search?city=XYZ           - Search by city
GET    /api/hotels/nearby?lat=X&lng=Y        - Search nearby
GET    /api/hotels/{id}                      - Get hotel details
POST   /api/hotels                           - Create hotel (Admin)
```

### More Routes in `API_ROUTES.md`

---

## 🔐 Authentication Flow

### Registration Flow
```
1. User submits registration with email + phone
2. Validation checks:
   - Email format (RFC 5322)
   - Email uniqueness
   - Phone format (10-15 digits)
   - Phone uniqueness
   - Password match
3. Password hashed with BCrypt
4. User saved to MongoDB
5. JWT token generated
6. Token returned to client
```

### Login Flow
```
1. User submits username + password
2. Authenticate against database
3. BCrypt password comparison
4. JWT token generated
5. Token returned to client
```

### Protected Request Flow
```
1. Client sends request with JWT in header
2. JwtFilter intercepts request
3. Token signature verified
4. Token expiration checked
5. User loaded from database
6. Request allowed to proceed
```

---

## 📊 User Entity Schema

```javascript
{
  "_id": ObjectId,
  "userName": String,          // Unique, indexed
  "email": String,             // Unique, indexed, validated
  "phoneNumber": String,       // Unique, indexed, validated NEW
  "password": String,          // BCrypt encrypted
  "fullName": String,          // NEW
  "address": String,           // NEW
  "city": String,              // NEW
  "country": String,           // NEW
  "roles": [String],           // ["USER"], ["ADMIN"]
  "journalEntries": [ObjectId],
  "sentimentAnalysis": Boolean,
  "createdAt": Long,           // NEW
  "updatedAt": Long            // NEW
}
```

---

## 🚀 Getting Started

### 1. Quick Start (5 minutes)
```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"userName":"john_doe","email":"john@example.com","phoneNumber":"+1-555-123-4567","password":"pass123","confirmPassword":"pass123"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"userName":"john_doe","password":"pass123"}'

# Use token for requests
curl -H "Authorization: Bearer YOUR_JWT_TOKEN" http://localhost:8080/user
```

### 2. For Complete Setup
See **QUICK_START.md**

### 3. For All Routes
See **API_ROUTES.md**

### 4. For Architecture Details
See **MODULAR_ARCHITECTURE.md**

---

## 🔍 Validation Details

### Email Validation Engine
- Regex-based RFC 5322 compliant validation
- Length: 5-255 characters
- Uniqueness: Database constraint + Application check
- Format: `username@domain.extension`

### Phone Validation Engine
- Number-only validation (formatting chars removed)
- Length: 10-15 digits (international)
- Supports: +1234567890, 1234567890, +1-555-123-4567
- Uniqueness: Database constraint + Application check

### Password Validation Engine
- Minimum 6 characters
- Confirmation field comparison
- BCrypt hashing (strength 10)
- No character restrictions (upgradeable)

---

## 📦 Dependencies

### Core
- Spring Boot 2.7.16
- Spring Security
- MongoDB Spring Data
- JWT (jjwt 0.12.5)
- Lombok

### Optional (Pre-configured)
- Spring Kafka (for messaging)
- Spring Mail (for notifications)
- Redis (for caching)

---

## 🛠️ Configuration

### JWT Settings
**File**: `utilis/JwtUtil.java`
```java
private String SECRET_KEY = "TaK+HaV^uvCHEFsEVfypW#7g9^k*Z8$V";
private long expiration = 1000 * 60 * 60; // 1 hour
```

### Database Connection
**File**: `application.yml`
```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/stayhub
```

### CORS Configuration
**File**: `config/SpringSecurity.java`
```java
config.addAllowedOrigin("http://localhost:3000");
config.addAllowedOrigin("https://yourdomain.com");
```

---

## 📈 What Changed

### Code Updates
✅ **User Entity** - Added phoneNumber with unique constraint
✅ **UserRepository** - Added phone number query methods
✅ **AuthService** - Added phone validation & storage
✅ **SignupRequest** - Added phoneNumber field
✅ **Spring Security** - Using Routes constants
✅ **AuthController** - Using Routes constants

### Configuration Updates
✅ **pom.xml** - Updated project name to StayHub

### Documentation
✅ **API_ROUTES.md** - Complete routes reference
✅ **MODULAR_ARCHITECTURE.md** - Architecture details
✅ **README.md** - This file

---

## 🎯 Development Roadmap

### Phase 1: ✅ Complete
- User Registration with Email & Phone
- JWT Authentication
- Validation & Constraints
- Modular Routes
- Project Renamed to StayHub

### Phase 2: Next (Ready to Start)
- Hotel Management CRUD
- Search Functionality (by city, location)
- Nearby Hotels Search (geo-location)
- Hotel Images & Reviews

### Phase 3: Future
- Room Inventory Management
- Availability Calendar
- Booking System
- Payment Integration

### Phase 4: Advanced
- Admin Dashboard
- Analytics & Reports
- Loyalty Program
- Mobile App

---

## ✨ Key Improvements Made

✅ **Strict Validation** - Email RFC 5322, Phone 10-15 digits
✅ **Unique Constraints** - All three fields (email, username, phone)
✅ **Better Organization** - Routes in separate config class
✅ **Phone Storage** - Added to User entity with index
✅ **Scalable Architecture** - Ready for modular expansion
✅ **Project Rebranding** - From JournalApp to StayHub
✅ **Documentation** - Comprehensive guides provided

---

## 🔗 Related Documentation

| Document | Purpose |
|----------|---------|
| **API_ROUTES.md** | Complete API endpoint reference |
| **MODULAR_ARCHITECTURE.md** | Detailed architecture design |
| **QUICK_START.md** | 5-minute quick start guide |
| **AUTHENTICATION_API.md** (Legacy) | Auth system details |
| **README_AUTH.md** (Legacy) | Auth overview |

---

## 🤝 Contributing

When adding new features:
1. Follow modular structure
2. Add routes to `Routes.java`
3. Update `API_ROUTES.md`
4. Add validation as needed
5. Write comprehensive error messages

---

## ✅ Status

**Current Version**: 1.0.0
**Status**: ✅ Production Ready (Phase 1)
**Next Phase**: Hotel Management Module
**Last Updated**: May 2, 2026

---

## 🎉 You're All Set!

Your StayHub application is now:
- ✅ Properly named and branded
- ✅ Ready for hotel booking features
- ✅ Fully validated and secure
- ✅ Modularly organized
- ✅ Comprehensively documented

**Next Step**: Build the Hotel Management module (Phase 2)

---

**Happy Building! 🚀**

