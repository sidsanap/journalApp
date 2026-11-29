# 🔧 **Troubleshooting: 404 Error on `/journal` Endpoint**

## 🔍 **Problem**
Getting `404 Not Found` error when accessing `/journal` with Bearer token at `localhost:8081/journal`

---

## ✅ **Step 1: Verify Application is Running**

Check if the application is actually running:
```bash
# Check if port 8081 is listening
lsof -i :8081

# Or try to access health endpoint (no auth required)
curl http://localhost:8081/api/auth/health
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Auth service is running"
}
```

---

## ✅ **Step 2: Get Valid JWT Token**

### 2a. Register a user (if not already done)
```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "testuser",
    "email": "test@example.com",
    "phoneNumber": "+1234567890",
    "password": "password123",
    "confirmPassword": "password123"
  }'
```

### 2b. Login to get token
```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "testuser",
    "password": "password123"
  }'
```

**Response should include `token` field:**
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

**⚠️ Important:** Copy the token value exactly (without quotes)

---

## ✅ **Step 3: Test with Correct Token Format**

### ❌ **Wrong Ways (will fail):**
```bash
# WRONG: Missing "Bearer " prefix
curl -H "Authorization: YOUR_TOKEN" http://localhost:8081/journal

# WRONG: Extra quotes
curl -H "Authorization: Bearer \"YOUR_TOKEN\"" http://localhost:8081/journal

# WRONG: Partial token
curl -H "Authorization: Bearer eyJhbGc..." http://localhost:8081/journal
```

### ✅ **Correct Way:**
```bash
TOKEN_FROM_LOGIN="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."

curl -H "Authorization: Bearer ${TOKEN_FROM_LOGIN}" \
  http://localhost:8081/journal
```

**If using Postman/Insomnia:**
1. Go to **Auth** tab
2. Select **Bearer Token**
3. Paste the entire token (from "data.token" in login response)
4. Send request

---

## ✅ **Step 4: Verify Token is Valid**

Test token validation endpoint:
```bash
curl -X POST http://localhost:8081/api/auth/verify \
  -H "Authorization: Bearer YOUR_TOKEN"
```

**Expected Response (if valid):**
```json
{
  "success": true,
  "message": "Token is valid"
}
```

**If you get 401 Unauthorized:**
- ❌ Token is expired
- ❌ Token is malformed
- ❌ Token secret key mismatch
- **Solution**: Generate a new token with login endpoint

---

## ✅ **Step 5: Debug Possible Issues**

### Issue #1: "Invalid Secret Key"
**Error**: Token validation fails even with correct token
**Cause**: `JwtUtil.SECRET_KEY` might have changed
**Solution**: Regenerate token with current key

### Issue #2: "Token Expired"
**Error**: 401 Unauthorized
**Cause**: Token created more than 1 hour ago
**Solution**: Get new token
**Token Validity**: 60 minutes

### Issue #3: "Request Method Not Allowed"
**Error**: 405 Method Not Allowed on `/journal`
**Cause**: Using wrong HTTP method
**Solution**: 
- `GET /journal` → Get all entries
- `POST /journal` → Create entry
- `GET /journal/id/{id}` → Get specific entry

### Issue #4: "Still Getting 404"
**Possible Causes**:
1. Application crashed/not running
2. MongoDB not connected
3. Redis connection issues
4. Port is wrong

**Debug Steps**:
```bash
# Check if application is running
curl -v http://localhost:8081/api/auth/health

# Check application logs
tail -f logs/journalApp.log

# Try without Bearer token (should deny access)
curl -v http://localhost:8081/journal
```

---

## 📋 **Complete Test Sequence**

```bash
# 1. Check health
curl http://localhost:8081/api/auth/health

# 2. Register (or use existing user)
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"userName":"user1","email":"user1@test.com","phoneNumber":"+1234567890","password":"pass123","confirmPassword":"pass123"}'

# 3. Login and capture token
TOKEN=$(curl -s -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"userName":"user1","password":"pass123"}' | grep -o '"token":"[^"]*' | cut -d'"' -f4)

echo "Token: $TOKEN"

# 4. Verify token
curl -X POST http://localhost:8081/api/auth/verify \
  -H "Authorization: Bearer $TOKEN"

# 5. Access journal with token
curl -H "Authorization: Bearer $TOKEN" \
  http://localhost:8081/journal
```

---

## 🛠️ **Quick Fix Checklist**

- [ ] Application is running on port 8081
- [ ] Bearer token is valid and not expired
- [ ] Token format is correct: `Bearer <full_token_string>`
- [ ] Using correct HTTP method (GET for /journal)
- [ ] No typos in endpoint path
- [ ] MongoDB is connected
- [ ] JWT secret key hasn't changed

---

## 🔐 **Spring Security Configuration**

Current security rules:
```
✅ /api/auth/** → No authentication required
✅ /public/** → No authentication required
✅ /journal/** → ✅ REQUIRES Authentication
✅ /user/** → ✅ REQUIRES Authentication
✅ /polls/** → ✅ REQUIRES Authentication
✅ /admin/** → ✅ REQUIRES Authentication + ADMIN Role
```

---

## 📞 **If Issue Persists**

Please provide:
1. **Exact curl command** used
2. **Exact error response** (with headers: `curl -v ...`)
3. **Token validity** (from verify endpoint)
4. **Application logs** (last 50 lines from `logs/journalApp.log`)
5. **Screenshot** of request/response in Postman/Insomnia

---

**Updated**: May 11, 2026
**Version**: 1.0
