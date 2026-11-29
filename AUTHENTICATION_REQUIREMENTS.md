# 🔐 **Authentication Requirements - StayHub API**

## 📋 **Overview**

StayHub uses **JWT (JSON Web Token)** authentication for secure API access. All protected endpoints require a valid JWT token obtained from the `/api/auth/login` endpoint.

---

## 🎫 **Token Types**

### 1. **Auth API Token** (RECOMMENDED)
- **Source**: `POST /api/auth/login`
- **Format**: `Bearer eyJhbGciOiJIUzI1NiIs...`
- **Validity**: 1 hour
- **Usage**: Modern authentication system

### 2. **Public API Token** (LEGACY)
- **Source**: `POST /public/login`
- **Format**: Raw JWT string
- **Validity**: Configurable
- **Usage**: Legacy support (deprecated)

---

## 🛡️ **Protected Endpoints & Required Tokens**

### ✅ **Journal Entry Controller** (`/journal/**`)
**Token Required**: Auth API Token (`/api/auth/login`)

| Method | Endpoint | Authentication | Description |
|--------|----------|----------------|-------------|
| `GET` | `/journal` | ✅ Required | Get user's journal entries |
| `POST` | `/journal` | ✅ Required | Create new journal entry |
| `GET` | `/journal/id/{id}` | ✅ Required | Get specific journal entry |
| `PUT` | `/journal/id/{id}` | ✅ Required | Update journal entry |
| `DELETE` | `/journal/id/{id}` | ✅ Required | Delete journal entry |

### ✅ **Poll Controller** (`/polls/**`) - **NOW SECURED**
**Token Required**: Auth API Token (`/api/auth/login`)

| Method | Endpoint | Authentication | Description |
|--------|----------|----------------|-------------|
| `GET` | `/polls` | ✅ Required | Get all polls |
| `POST` | `/polls` | ✅ Required | Create new poll |
| `POST` | `/polls/vote` | ✅ Required | Cast vote on poll |
| `GET` | `/polls/results` | ✅ Required | Get poll results |

### ✅ **User Controller** (`/user/**`)
**Token Required**: Auth API Token (`/api/auth/login`)

| Method | Endpoint | Authentication | Description |
|--------|----------|----------------|-------------|
| `GET` | `/user` | ✅ Required | Get user profile |
| `PUT` | `/user` | ✅ Required | Update user profile |
| `DELETE` | `/user` | ✅ Required | Delete user account |

### ✅ **Admin Controller** (`/admin/**`)
**Token Required**: Auth API Token + ADMIN Role

| Method | Endpoint | Authentication | Description |
|--------|----------|----------------|-------------|
| `GET` | `/admin/users` | ✅ Required + ADMIN | Get all users |
| `DELETE` | `/admin/users/{id}` | ✅ Required + ADMIN | Delete user |

---

## 🚫 **Public Endpoints** (No Token Required)

### Auth Endpoints
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login (returns JWT token)
- `POST /api/auth/verify` - Verify JWT token
- `GET /api/auth/health` - Health check

### Legacy Public Endpoints
- `POST /public/sign-up` - Legacy registration
- `POST /public/login` - Legacy login (returns JWT token)

---

## 🔄 **How to Get Auth API Token**

### Step 1: Register User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "testuser",
    "email": "test@example.com",
    "phoneNumber": "+1234567890",
    "password": "password123",
    "confirmPassword": "password123"
  }'
```

### Step 2: Login to Get Token
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "testuser",
    "password": "password123"
  }'
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userName": "testuser",
    "email": "test@example.com"
  }
}
```

### Step 3: Use Token in Requests
```bash
# Access Journal Entries
curl -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIs..." \
  http://localhost:8080/journal

# Access Polls (Now Secured)
curl -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIs..." \
  http://localhost:8080/polls

# Access User Profile
curl -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIs..." \
  http://localhost:8080/user
```

---

## ⚠️ **Important Changes**

### **Poll Controller Security Update**
- **BEFORE**: All poll endpoints were **public** (no authentication required)
- **AFTER**: All poll endpoints now require **Auth API JWT token**
- **Impact**: Existing integrations must include `Authorization: Bearer <token>` header

### **Recommended Migration**
1. ✅ Use `/api/auth/register` and `/api/auth/login` for authentication
2. ✅ Include `Authorization: Bearer <token>` in all protected requests
3. ✅ Avoid legacy `/public/**` endpoints for new implementations

---

## 🔍 **Token Verification**

### Verify Token Validity
```bash
curl -X POST http://localhost:8080/api/auth/verify \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

**Valid Token Response:**
```json
{
  "success": true,
  "message": "Token is valid",
  "data": {
    "userName": "testuser",
    "email": "test@example.com"
  }
}
```

---

## 📊 **Security Summary**

| Feature | Endpoint | Token Type | Status |
|---------|----------|------------|--------|
| **Journal Entries** | `/journal/**` | Auth API JWT | ✅ Always Required |
| **Poll Management** | `/polls/**` | Auth API JWT | ✅ **NOW SECURED** |
| **User Profile** | `/user/**` | Auth API JWT | ✅ Always Required |
| **Admin Functions** | `/admin/**` | Auth API JWT + Role | ✅ Always Required |
| **Authentication** | `/api/auth/**` | None | ✅ Public |

---

## 🚀 **Next Steps**

1. **Test Authentication**: Use the test cases in `REGISTRATION_TESTING_GUIDE.md`
2. **Update Clients**: Ensure all API calls include JWT tokens
3. **Migrate Polls**: Update any existing poll integrations to include authentication
4. **Future Modules**: Hotel and booking features will also use Auth API tokens

---

**Last Updated**: May 10, 2026
**Version**: 1.1.0
