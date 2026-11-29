# 📝 StayHub Registration Guide & Testing

## Complete Registration Flow

---

## 📋 Registration Endpoint

### Basic Info
- **URL**: `POST http://localhost:8080/api/auth/register`
- **Content-Type**: `application/json`
- **Authentication**: Not required
- **Response Code**: 
  - 201 Created (Success)
  - 400 Bad Request (Validation Error)
  - 500 Internal Server Error (Server Error)

---

## ✅ Complete Registration Workflow

### Step 1: Prepare User Data

```json
{
  "userName": "john_doe",
  "email": "john@example.com",
  "phoneNumber": "+1-555-123-4567",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

### Step 2: Send Registration Request

#### Using cURL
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

#### Using Postman
1. **Method**: POST
2. **URL**: `http://localhost:8080/api/auth/register`
3. **Body** (Raw JSON):
```json
{
  "userName": "john_doe",
  "email": "john@example.com",
  "phoneNumber": "+1-555-123-4567",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

#### Using JavaScript/Frontend
```javascript
const registerUser = async (userData) => {
  const response = await fetch('http://localhost:8080/api/auth/register', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(userData)
  });
  
  const result = await response.json();
  
  if (result.success) {
    const token = result.data.token;
    localStorage.setItem('token', token);
    console.log('Registration successful!');
  } else {
    console.error('Error:', result.message);
  }
};

// Usage
registerUser({
  userName: "john_doe",
  email: "john@example.com",
  phoneNumber: "+1-555-123-4567",
  password: "SecurePass123",
  confirmPassword: "SecurePass123"
});
```

### Step 3: Handle Response

#### Success Response (201 Created)
```json
{
  "success": true,
  "message": "Registration successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huX2RvZSIsImlhdCI6MTcxNDU2OTYwMCwiZXhwIjoxNzE0NTczMjAwLCJ0eXAiOiJKV1QifQ.dGVzdHNpZ25hdHVyZQ",
    "userName": "john_doe",
    "email": "john@example.com",
    "message": "User registered successfully",
    "success": true
  },
  "timestamp": 1714569600000
}
```

**What to do**:
- Store the `token` in localStorage or sessionStorage
- Save user info for display
- Redirect to dashboard

#### Error Response (400 Bad Request)
```json
{
  "success": false,
  "message": "Email already registered. Please use a different email or login",
  "timestamp": 1714569600000
}
```

**What to do**:
- Show error message to user
- Check which field caused the error
- Suggest user to use different value or login

---

## 🧪 Test Cases & Examples

### Test Case 1: Valid Registration

**Input**:
```json
{
  "userName": "alice_smith",
  "email": "alice@example.com",
  "phoneNumber": "5551234567",
  "password": "MyPassword123",
  "confirmPassword": "MyPassword123"
}
```

**Expected Output**: 201 Created
```json
{
  "success": true,
  "message": "Registration successful",
  "data": {
    "token": "...",
    "userName": "alice_smith",
    "email": "alice@example.com"
  }
}
```

---

### Test Case 2: Invalid Email Format

**Input**:
```json
{
  "userName": "bob_jones",
  "email": "bob@invalid",
  "phoneNumber": "+1-555-987-6543",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Invalid email format. Please use a valid email address (example@domain.com)",
  "timestamp": 1714569600000
}
```

---

### Test Case 3: Duplicate Email

**Input** (assuming john@example.com already registered):
```json
{
  "userName": "bob_jones",
  "email": "john@example.com",
  "phoneNumber": "+1-555-987-6543",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Email already registered. Please use a different email or login",
  "timestamp": 1714569600000
}
```

---

### Test Case 4: Invalid Phone Number

**Input**:
```json
{
  "userName": "carol_white",
  "email": "carol@example.com",
  "phoneNumber": "123",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Invalid phone number. Please use 10-15 digits (e.g., +1234567890 or 1234567890)",
  "timestamp": 1714569600000
}
```

---

### Test Case 5: Duplicate Phone Number

**Input** (assuming +15551234567 already registered):
```json
{
  "userName": "dave_brown",
  "email": "dave@example.com",
  "phoneNumber": "+1-555-123-4567",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Phone number already registered. Please use a different phone number",
  "timestamp": 1714569600000
}
```

---

### Test Case 6: Passwords Don't Match

**Input**:
```json
{
  "userName": "eve_davis",
  "email": "eve@example.com",
  "phoneNumber": "+1-555-111-2222",
  "password": "SecurePass123",
  "confirmPassword": "DifferentPass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Passwords do not match",
  "timestamp": 1714569600000
}
```

---

### Test Case 7: Short Password

**Input**:
```json
{
  "userName": "frank_miller",
  "email": "frank@example.com",
  "phoneNumber": "+1-555-333-4444",
  "password": "Pass1",
  "confirmPassword": "Pass1"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Password must be at least 6 characters long",
  "timestamp": 1714569600000
}
```

---

### Test Case 8: Missing Phone Number

**Input**:
```json
{
  "userName": "grace_lee",
  "email": "grace@example.com",
  "phoneNumber": "",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Phone number is required",
  "timestamp": 1714569600000
}
```

---

### Test Case 9: Short Username

**Input**:
```json
{
  "userName": "ab",
  "email": "hank@example.com",
  "phoneNumber": "+1-555-555-6666",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Username must be at least 3 characters",
  "timestamp": 1714569600000
}
```

---

### Test Case 10: Duplicate Username

**Input** (assuming john_doe already registered):
```json
{
  "userName": "john_doe",
  "email": "hank@example.com",
  "phoneNumber": "+1-555-555-6666",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123"
}
```

**Expected Output**: 400 Bad Request
```json
{
  "success": false,
  "message": "Username already exists. Please choose a different username",
  "timestamp": 1714569600000
}
```

---

## 📊 Valid Email Examples (✅ PASS)

```
john@example.com
alice.smith@example.com
user+tag@example.co.uk
professional_name@company.org
test_123@mydomain.com
a@example.co
contact@sub.example.com
```

---

## 📊 Invalid Email Examples (❌ FAIL)

```
john                          (no @)
john@example                  (no TLD)
@example.com                  (no username)
john.example.com              (no @)
john@@example.com             (double @)
john @example.com             (space)
john@exam ple.com             (space in domain)
john@.example.com             (leading dot after @)
```

---

## 📊 Valid Phone Examples (✅ PASS)

```
5551234567                    (10 digits US)
15551234567                   (11 digits US with country code)
+15551234567                  (international format)
+1-555-123-4567               (formatted with hyphens)
+1 (555) 123-4567             (formatted with parentheses)
+44 20 7946 0958              (UK format)
+33 1 42 68 53 00             (France format)
+81 3-1234-5678               (Japan format)
9876543210                    (10 digits without + )
12345678901234                (14 digits)
```

---

## 📊 Invalid Phone Examples (❌ FAIL)

```
123                           (too short)
+1 23                         (too short)
5551234567890123456           (too long)
letters123456                 (contains letters)
555-123ABC7                   (contains letters)
555*123*4567                  (contains special chars)
+1-555-123-45678901           (exceeds 15 digits)
```

---

## 🚀 Flow Diagram

```
┌─────────────────────────┐
│   User Enters Data      │
│ - Username (3-50 chars) │
│ - Email (RFC 5322)      │
│ - Phone (10-15 digits)  │
│ - Password (6+ chars)   │
└────────────┬────────────┘
             │
             ↓
┌─────────────────────────┐
│   Validation Step 1     │
│ - Username required?    │
│ - Email required?       │
│ - Phone required?       │
│ - Password required?    │
└────────────┬────────────┘
             │
             ↓
┌─────────────────────────┐
│   Validation Step 2     │
│ - Email format valid?   │
│ - Phone format valid?   │
│ - Password length OK?   │
│ - Passwords match?      │
└────────────┬────────────┘
             │
             ↓
┌─────────────────────────┐
│   Validation Step 3     │
│ - Username unique?      │
│ - Email unique?         │
│ - Phone unique?         │
└────────────┬────────────┘
             │
      ┌──────┴──────┐
      │ FAIL?       │
      ├─────────────┤
      │ YES → Error │
      │ NO → Next   │
      └──────┬──────┘
             │
             ↓
┌─────────────────────────┐
│   Password Encryption   │
│ - Hash with BCrypt      │
│ - Strength: 10          │
└────────────┬────────────┘
             │
             ↓
┌─────────────────────────┐
│   Save to Database      │
│ - Create User record    │
│ - Set timestamps        │
│ - Assign USER role      │
└────────────┬────────────┘
             │
             ↓
┌─────────────────────────┐
│   Generate JWT Token    │
│ - Algorithm: HS256      │
│ - Expiry: 1 hour        │
└────────────┬────────────┘
             │
             ↓
┌─────────────────────────┐
│   Return Success        │
│ - Token                 │
│ - Username              │
│ - Email                 │
│ - HTTP 201              │
└─────────────────────────┘
```

---

## 🧪 Automated Test Script (JavaScript)

```javascript
async function testRegistration() {
  const testCases = [
    {
      name: "Valid Registration",
      data: {
        userName: "test_user_1",
        email: "test1@example.com",
        phoneNumber: "+1-555-123-4567",
        password: "TestPass123",
        confirmPassword: "TestPass123"
      },
      expectedStatus: 201
    },
    {
      name: "Invalid Email",
      data: {
        userName: "test_user_2",
        email: "invalid@email",
        phoneNumber: "+1-555-234-5678",
        password: "TestPass123",
        confirmPassword: "TestPass123"
      },
      expectedStatus: 400
    },
    {
      name: "Duplicate Email",
      data: {
        userName: "test_user_3",
        email: "test1@example.com",  // Same as first test
        phoneNumber: "+1-555-345-6789",
        password: "TestPass123",
        confirmPassword: "TestPass123"
      },
      expectedStatus: 400
    }
  ];

  for (const testCase of testCases) {
    try {
      const response = await fetch('http://localhost:8080/api/auth/register', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(testCase.data)
      });

      console.log(`Test: ${testCase.name}`);
      console.log(`Expected Status: ${testCase.expectedStatus}`);
      console.log(`Actual Status: ${response.status}`);
      
      const result = await response.json();
      console.log(`Result: ${result.success ? 'SUCCESS' : 'FAILED'}`);
      console.log(`Message: ${result.message}`);
      console.log('---');

    } catch (error) {
      console.error(`Test Error: ${testCase.name}`, error);
    }
  }
}

// Run tests
testRegistration();
```

---

## ✅ Checklist Before Going to Production

- [ ] Run all 10 test cases
- [ ] Verify email validation works
- [ ] Verify phone validation works
- [ ] Verify unique constraints work
- [ ] Test password hashing
- [ ] Test JWT token generation
- [ ] Test error messages
- [ ] Verify database constraints
- [ ] Load test registration endpoint
- [ ] Monitor password storage

---

## 🎯 Next Steps

1. **Test Locally** - Run all test cases above
2. **Deploy to Dev** - Deploy to development server
3. **User Testing** - Have users test registration
4. **Monitor Errors** - Track registration failures
5. **Optimize** - Improve based on feedback

---

**Happy Testing! ✅**

