#!/bin/bash

# StayHub Complete Integration Test
# This script demonstrates the complete flow from registration to journal access

echo "🚀 StayHub Complete Integration Test"
echo "===================================="
echo ""

# Step 1: Register User
echo "📝 Step 1: Registering new user..."
REGISTER=$(curl -s -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "demo_user",
    "email": "demo@example.com",
    "phoneNumber": "+1-555-123-4567",
    "fullName": "Demo User",
    "password": "DemoPass123",
    "confirmPassword": "DemoPass123"
  }')

echo "Response: $REGISTER"
echo ""

# Step 2: Login User
echo "🔐 Step 2: Logging in user..."
LOGIN=$(curl -s -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "demo_user",
    "password": "DemoPass123"
  }')

echo "Login Response: $LOGIN"

# Extract token
TOKEN=$(echo "$LOGIN" | grep -o '"token":"[^"]*' | cut -d'"' -f4)
echo "Token extracted: ${TOKEN:0:50}..."
echo ""

# Step 3: Verify Token
echo "✅ Step 3: Verifying token..."
VERIFY=$(curl -s -o /dev/null -w "Status: %{http_code}" -X POST http://localhost:8081/api/auth/verify \
  -H "Authorization: Bearer $TOKEN")

echo "$VERIFY"
echo ""

# Step 4: Create Journal Entry
echo "📔 Step 4: Creating journal entry..."
ENTRY=$(curl -s -X POST http://localhost:8081/journal \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "My First Journal Entry",
    "content": "This is my first journal entry using the authenticated API!"
  }')

echo "Journal Entry Response: $ENTRY"
echo ""

# Step 5: Get All Journal Entries
echo "📖 Step 5: Fetching all journal entries..."
ENTRIES=$(curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8081/journal)

echo "Journal Entries: $ENTRIES"
echo ""

# Step 6: Get Poll Data
echo "🗳️ Step 6: Accessing polls (now secured)..."
POLLS=$(curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8081/polls)

echo "Polls Response: $POLLS"
echo ""

# Step 7: Test without token (should fail)
echo "🚫 Step 7: Trying to access /journal without token (should fail)..."
NO_TOKEN=$(curl -s -o /dev/null -w "Status: %{http_code}" http://localhost:8081/journal)

echo "Status without token: $NO_TOKEN (401 or 403 = expected)"
echo ""

echo "✅ Integration test complete!"
echo ""
echo "Saved credentials for manual testing:"
echo "  Username: demo_user"
echo "  Email: demo@example.com"
echo "  Password: DemoPass123"
echo "  Token: $TOKEN"

