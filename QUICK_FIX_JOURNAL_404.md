# 🚀 **Quick Fix: 404 Error on `/journal` Endpoint**

## 📌 **The Problem Summary**

You're getting `404 Not Found` when accessing `localhost:8081/journal` with a Bearer token.

**Possible Causes:**
1. ✗ Invalid or expired JWT token
2. ✗ Token format is incorrect (missing "Bearer " prefix)
3. ✗ Application not running properly
4. ✗ MongoDB connection issues
5. ✗ Token validation failing

---

## 🔧 **Quick Fixes to Try (In Order)**

### Fix #1: Run the Diagnostic Script
```bash
cd /Users/siddheshwarsanap/Desktop/Java/journalApp
./diagnose.sh
```

This will:
- ✅ Check if application is running
- ✅ Register a test user
- ✅ Login and generate JWT token
- ✅ Verify token is valid
- ✅ Test `/journal` endpoint access

---

### Fix #2: Complete Manual Test Flow

**Step 1:** Register a user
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

**Step 2:** Login and get token
```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "testuser",
    "password": "password123"
  }'
```

**Step 3:** Copy the token from response (from `data.token` field)

**Step 4:** Test journal endpoint with EXACT token format
```bash
# Replace YOUR_TOKEN with actual token from login response
curl -H "Authorization: Bearer YOUR_TOKEN" \
  http://localhost:8081/journal
```

---

## ⚠️ **Common Token Mistakes**

### ❌ **WRONG:**
```bash
# Missing "Bearer " prefix - WRONG
curl -H "Authorization: eyJhbGciOiJIUzI..." http://localhost:8081/journal

# With quotes around token - WRONG
curl -H "Authorization: Bearer \"eyJhbGci...\"" http://localhost:8081/journal

# Partial token - WRONG
curl -H "Authorization: Bearer eyJhbGc" http://localhost:8081/journal
```

### ✅ **CORRECT:**
```bash
# Full token with "Bearer " prefix - CORRECT
curl -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." \
  http://localhost:8081/journal
```

---

## 🧪 **Test Different Scenarios**

### Test 1: Health Check (No Auth Required)
```bash
curl http://localhost:8081/api/auth/health
# Should return: {"success": true, "message": "Auth service is running"}
```

### Test 2: Access Journal WITHOUT Token
```bash
curl http://localhost:8081/journal
# Should return: 401 Unauthorized (proves security is working)
```

### Test 3: Access Journal WITH Token
```bash
curl -H "Authorization: Bearer YOUR_TOKEN" http://localhost:8081/journal
# Should return: 200 or empty array (journal entries not found)
# NOT 404 if authentication works
```

---

## 🐛 **If You Still Get 404**

This means the request is NOT reaching the controller. Debug with verbose output:

```bash
# Test with verbose output to see all details
curl -v -H "Authorization: Bearer YOUR_TOKEN" http://localhost:8081/journal
```

**Look for:**
- `< HTTP/1.1 404` → Endpoint not found
- `< HTTP/1.1 401` → Token invalid/expired
- `< HTTP/1.1 403` → Permission denied
- `< HTTP/1.1 200` → Success!

---

## 📋 **Endpoint Status**

| Endpoint | Port | Auth Required | Status |
|----------|------|--------------|--------|
| `/api/auth/health` | 8081 | ❌ No | ✅ Public |
| `/api/auth/login` | 8081 | ❌ No | ✅ Public |
| `/api/auth/register` | 8081 | ❌ No | ✅ Public |
| `/journal` | 8081 | ✅ Yes | ✅ Protected |
| `/user` | 8081 | ✅ Yes | ✅ Protected |
| `/polls` | 8081 | ✅ Yes | ✅ Protected |

---

## 📞 **Debugging Information**

### Check if Application is Running
```bash
# Check port 8081
lsof -i :8081

# See recent logs
tail -50 logs/journalApp.log
```

### Restart Application (if needed)
```bash
cd /Users/siddheshwarsanap/Desktop/Java/journalApp

# Stop any running instance
pkill -f "java.*journalApp"

# Start fresh
mvn clean compile spring-boot:run
```

---

## 📚 **Related Documentation**

- **Full Guide**: `JOURNAL_404_TROUBLESHOOTING.md`
- **Authentication**: `AUTHENTICATION_REQUIREMENTS.md`
- **API Routes**: `API_ROUTES.md`
- **Quick Start**: `QUICK_START.md`

---

## ✅ **Checklist Before Asking for Help**

- [ ] Running `./diagnose.sh` shows all tests passing
- [ ] Token is copied exactly from login response
- [ ] Using correct format: `Authorization: Bearer <token>`
- [ ] Port is 8081 (not 8080)
- [ ] Application is actually running
- [ ] MongoDB is connected
- [ ] Token is not older than 60 minutes

---

**If issue persists after trying these fixes, please provide:**
1. Output of `./diagnose.sh`
2. Full curl command used
3. Exact error response with `-v` flag
4. Last 50 lines of `logs/journalApp.log`

---

**Updated**: May 11, 2026
**Version**: 1.0
