# 🏨 StayHub - Hotel Booking Application

## Project Overview

**StayHub** is a modern, scalable hotel booking application built with Spring Boot, MongoDB, and JWT authentication. It provides multiple modules for managing users, hotels, bookings, and more.

---

## 📚 API Routes & Endpoints

All routes are centralized and organized by module for easy management and scalability.

### **Authentication Routes** (`/api/auth`)

| HTTP | Endpoint | Description | Auth |
|------|----------|-------------|------|
| POST | `/api/auth/register` | Register new user with email & phone | ❌ |
| POST | `/api/auth/login` | Login with username/password | ❌ |
| POST | `/api/auth/verify` | Verify JWT token validity | ✅ |
| GET | `/api/auth/health` | Check auth service status | ❌ |
| POST | `/api/auth/refresh` | Refresh JWT token (Future) | ✅ |
| POST | `/api/auth/logout` | Logout user (Future) | ✅ |

---

### **Journal Routes** (`/journal`)

Existing journal app functionality - preserved for reference.

| HTTP | Endpoint | Description | Auth |
|------|----------|-------------|------|
| GET | `/journal/all` | Get all journal entries | ✅ |
| POST | `/journal` | Create new entry | ✅ |
| GET | `/journal/{id}` | Get entry by ID | ✅ |
| PUT | `/journal/{id}` | Update entry | ✅ |
| DELETE | `/journal/{id}` | Delete entry | ✅ |
| GET | `/journal/date/{date}` | Get entries by date | ✅ |

---

### **User Routes** (`/user`)

| HTTP | Endpoint | Description | Auth |
|------|----------|-------------|------|
| GET | `/user` | Get all users | ✅ |
| GET | `/user/id/{id}` | Get user by ID | ✅ |
| PUT | `/user` | Update user profile | ✅ |
| DELETE | `/user` | Delete user account | ✅ |
| GET | `/user/profile` | Get user profile (Future) | ✅ |
| PUT | `/user/profile` | Update user profile (Future) | ✅ |

---

### **Hotel Routes** (`/api/hotels`) - UPCOMING

| HTTP | Endpoint | Description | Auth | Query Params |
|------|----------|-------------|------|--------------|
| GET | `/api/hotels/search` | Search hotels | ❌ | `city`, `country`, `rating` |
| GET | `/api/hotels` | Get all hotels | ❌ | - |
| GET | `/api/hotels/{id}` | Get hotel details | ❌ | - |
| POST | `/api/hotels` | Create hotel (Admin) | ✅ | - |
| PUT | `/api/hotels/{id}` | Update hotel (Admin) | ✅ | - |
| DELETE | `/api/hotels/{id}` | Delete hotel (Admin) | ✅ | - |
| GET | `/api/hotels/my-hotels` | Get user's hotels | ✅ | - |
| GET | `/api/hotels/{id}/reviews` | Get hotel reviews | ❌ | - |
| GET | `/api/hotels/nearby` | Search nearby hotels | ❌ | `lat`, `lng`, `radius` |
| GET | `/api/hotels/city/{city}` | Get hotels by city | ❌ | - |

---

### **Room Routes** (`/api/rooms`) - UPCOMING

| HTTP | Endpoint | Description | Auth |
|------|----------|-------------|------|
| GET | `/api/rooms` | Get all rooms | ❌ |
| GET | `/api/rooms/{id}` | Get room details | ❌ |
| POST | `/api/rooms` | Create room (Admin) | ✅ |
| PUT | `/api/rooms/{id}` | Update room (Admin) | ✅ |
| DELETE | `/api/rooms/{id}` | Delete room (Admin) | ✅ |
| GET | `/api/rooms/available` | Get available rooms | ❌ |
| GET | `/api/rooms/hotel/{hotelId}` | Get rooms by hotel | ❌ |

---

### **Booking Routes** (`/api/bookings`) - UPCOMING

| HTTP | Endpoint | Description | Auth |
|------|----------|-------------|------|
| POST | `/api/bookings` | Create booking | ✅ |
| GET | `/api/bookings` | Get all bookings (Admin) | ✅ |
| GET | `/api/bookings/{id}` | Get booking details | ✅ |
| GET | `/api/bookings/my-bookings` | Get user's bookings | ✅ |
| PUT | `/api/bookings/{id}` | Update booking | ✅ |
| PUT | `/api/bookings/{id}/cancel` | Cancel booking | ✅ |
| PUT | `/api/bookings/{id}/confirm` | Confirm booking | ✅ |

---

### **Admin Routes** (`/admin`) - FUTURE

| HTTP | Endpoint | Description | Auth | Role |
|------|----------|-------------|------|------|
| GET | `/admin/users` | Get all users | ✅ | ADMIN |
| GET | `/admin/users/{id}` | Get user details | ✅ | ADMIN |
| DELETE | `/admin/users/{id}` | Delete user | ✅ | ADMIN |
| GET | `/admin/analytics` | Get analytics | ✅ | ADMIN |
| GET | `/admin/logs` | Get logs | ✅ | ADMIN |

---

### **Public Routes**

| HTTP | Endpoint | Description | Auth |
|------|----------|-------------|------|
| GET | `/api/health` | API health check | ❌ |
| GET | `/api/info` | API information | ❌ |

---

## 📝 Registration Requirements

### Mandatory Fields:
1. **Username** (3-50 characters, alphanumeric + underscore)
   - Must be unique
   - No spaces allowed
   - Example: `john_doe`, `user123`

2. **Email** (Valid email format)
   - Must follow RFC 5322 format
   - Must be unique across system
   - Must be 5-255 characters
   - Example: `john@example.com`, `user.name@domain.co.uk`
   - **Invalid examples**: `john@example`, `johnexample.com`, `@example.com`

3. **Phone Number** (10-15 digits, distinct)
   - Must contain only digits and optional + prefix
   - Must be unique across system
   - Allows formatting characters (hyphens, spaces) which are removed for validation
   - Example: `5551234567`, `+1-555-123-4567`, `+44 20 7946 0958`
   - **Invalid examples**: `123`, `+1 23`, `12345678901234567`

4. **Password** (6+ characters)
   - Must match confirmation password
   - No special requirements (can be enhanced later)
   - Example: `MyPassword123`, `SecurePass!`

---

## 🔐 Validation Rules

### Email Validation
```
Regex: ^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$
Length: 5-255 characters
Uniqueness: ✅ Enforced in database
```

### Phone Number Validation
```
Regex: ^\+?[0-9]{10,15}$
(After removing formatting characters)
Format: +1234567890 or 1234567890
Uniqueness: ✅ Enforced in database
```

### Username Validation
```
Length: 3-50 characters
Pattern: Alphanumeric + underscore
Uniqueness: ✅ Enforced in database
No spaces allowed
```

### Password Validation
```
Minimum length: 6 characters
Confirmation: Must match confirmPassword field
Hashing: BCrypt encryption
```

---

## 📊 User Entity Schema

```javascript
{
  "_id": ObjectId,
  "userName": String,        // Unique, indexed
  "email": String,           // Unique, indexed, validated
  "phoneNumber": String,     // Unique, indexed, validated
  "password": String,        // BCrypt hashed
  "fullName": String,
  "address": String,
  "city": String,
  "country": String,
  "roles": [String],         // ["USER"], ["ADMIN"], etc
  "journalEntries": [ObjectId],
  "sentimentAnalysis": Boolean,
  "createdAt": Long,
  "updatedAt": Long
}
```

---

## 🛣️ Hotel Search Filters

### By City
```bash
GET /api/hotels/search?city=New%20York
```

### By Location (Nearby)
```bash
GET /api/hotels/search?city=London&country=UK
```

### By Rating
```bash
GET /api/hotels/search?rating=4.5
```

### By Multiple Filters
```bash
GET /api/hotels/search?city=Dubai&country=UAE&rating=4&available=true
```

---

## 📋 API Response Format

### Success Response
```json
{
  "success": true,
  "message": "Operation successful",
  "data": {
    // Response data here
  },
  "timestamp": 1714569600000
}
```

### Error Response
```json
{
  "success": false,
  "message": "Invalid email format",
  "data": null,
  "timestamp": 1714569600000
}
```

---

## 🔑 Authentication

All protected endpoints require JWT token in Authorization header:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Token Details:**
- Algorithm: HS256
- Expiration: 1 hour
- Refresh: Manual re-login required
- Format: JWT

---

## 🧪 Example API Calls

### Register User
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

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "john_doe",
    "password": "SecurePass123"
  }'
```

### Search Hotels by City
```bash
curl "http://localhost:8080/api/hotels/search?city=Dubai" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Search Nearby Hotels
```bash
curl "http://localhost:8080/api/hotels/nearby?lat=25.2048&lng=55.2708&radius=5" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

---

## 📦 Module Structure

```
stayhub/
├── auth-service/
│   ├── AuthController
│   ├── AuthService
│   ├── AuthRequest/Response
│   └── SignupRequest
│
├── user-module/
│   ├── UserController
│   ├── UserService
│   └── User Entity
│
├── journal-module/ (Legacy)
│   ├── JournalController
│   ├── JournalService
│   └── JournalEntry Entity
│
├── hotel-module/ (Coming Soon)
│   ├── HotelController
│   ├── HotelService
│   ├── Hotel Entity
│   └── HotelRepository
│
├── room-module/ (Coming Soon)
│   ├── RoomController
│   ├── RoomService
│   ├── Room Entity
│   └── RoomRepository
│
└── booking-module/ (Coming Soon)
    ├── BookingController
    ├── BookingService
    ├── Booking Entity
    └── BookingRepository
```

---

## 🚀 Implementation Timeline

### Phase 1: ✅ Complete
- [x] User Authentication (Register/Login)
- [x] JWT Token Management
- [x] Email & Phone Validation
- [x] Routes Configuration
- [x] User Entity with Phone Number

### Phase 2: Coming Soon
- [ ] Hotel Management System
- [ ] Search & Filter Functionality
- [ ] Nearby Hotels Search (Geo-location)

### Phase 3: Future
- [ ] Room Management
- [ ] Booking System
- [ ] Payment Processing
- [ ] Admin Dashboard

---

## 🔒 Security Features

✅ **Authentication**
- JWT Token-based (HS256)
- BCrypt password hashing
- Email & Phone uniqueness

✅ **Validation**
- Strict email validation (RFC 5322)
- Phone number format validation
- Input sanitization
- Duplicate prevention

✅ **Authorization**
- Role-based access control (USER, ADMIN)
- Protected endpoints
- Token expiration

✅ **Database**
- Unique indexes on email, username, phone
- Encrypted passwords
- Audit timestamps

---

## 📞 Error Codes & Messages

| Error | HTTP | Message |
|-------|------|---------|
| Invalid Email | 400 | "Invalid email format. Please use a valid email address" |
| Email Exists | 400 | "Email already registered. Please use a different email" |
| Phone Exists | 400 | "Phone number already registered" |
| Invalid Phone | 400 | "Invalid phone number. Please use 10-15 digits" |
| Password Mismatch | 400 | "Passwords do not match" |
| Invalid Login | 401 | "Invalid username or password" |
| Expired Token | 401 | "Token is invalid or expired" |
| Missing Token | 401 | "Authorization header missing" |
| Server Error | 500 | "Internal server error" |

---

## 📖 Documentation Files

- **MODULAR_ARCHITECTURE.md** - Detailed project structure
- **AUTHENTICATION_API.md** - Authentication system docs
- **API_ROUTES.md** - This file - All routes reference
- **README_AUTH.md** - Auth system overview
- **QUICK_START.md** - Getting started guide

---

## ✨ Key Features

- ✅ **Strict Validation** - Email, phone, password validation
- ✅ **Unique Constraints** - Email, username, phone number uniqueness
- ✅ **Scalable Architecture** - Modular design for easy expansion
- ✅ **Comprehensive Routes** - Centralized route management
- ✅ **Future Ready** - Designed for hotel, room, and booking modules
- ✅ **Production Ready** - Security best practices implemented

---

**Status**: ✅ Phase 1 Complete - Ready for Phase 2

**Next**: Hotel Management Module

