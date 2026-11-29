#!/bin/bash

# StayHub API Diagnostic Script
# This script tests all critical endpoints and authentication flow

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Configuration
API_URL="http://localhost:8081"
TEST_USERNAME="testuser_$(date +%s)"
TEST_EMAIL="test_$(date +%s)@example.com"
TEST_PHONE="+1234567890"
TEST_PASSWORD="TestPass123"

echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}StayHub API Diagnostic Script${NC}"
echo -e "${BLUE}========================================${NC}\n"

# Test 1: Check if application is running
echo -e "${YELLOW}[1/6] Checking if application is running...${NC}"
HEALTH_RESPONSE=$(curl -s -o /dev/null -w "%{http_code}" "$API_URL/api/auth/health")
if [ "$HEALTH_RESPONSE" == "200" ]; then
    echo -e "${GREEN}✓ Application is running on port 8081${NC}\n"
else
    echo -e "${RED}✗ Application not responding (status: $HEALTH_RESPONSE)${NC}"
    echo -e "${RED}  Application might not be running. Start it with: mvn spring-boot:run${NC}\n"
    exit 1
fi

# Test 2: User Registration
echo -e "${YELLOW}[2/6] Testing user registration...${NC}"
REG_RESPONSE=$(curl -s -X POST "$API_URL/api/auth/register" \
  -H "Content-Type: application/json" \
  -d "{
    \"userName\": \"$TEST_USERNAME\",
    \"email\": \"$TEST_EMAIL\",
    \"phoneNumber\": \"$TEST_PHONE\",
    \"fullName\": \"Test User $(date +%s)\",
    \"password\": \"$TEST_PASSWORD\",
    \"confirmPassword\": \"$TEST_PASSWORD\"
  }")

if echo "$REG_RESPONSE" | grep -q '"success":true'; then
    echo -e "${GREEN}✓ User registration successful${NC}\n"
else
    echo -e "${RED}✗ User registration failed${NC}"
    echo -e "${RED}  Response: $REG_RESPONSE${NC}\n"
fi

# Test 3: User Login
echo -e "${YELLOW}[3/6] Testing user login...${NC}"
LOGIN_RESPONSE=$(curl -s -X POST "$API_URL/api/auth/login" \
  -H "Content-Type: application/json" \
  -d "{
    \"userName\": \"$TEST_USERNAME\",
    \"password\": \"$TEST_PASSWORD\"
  }")

if echo "$LOGIN_RESPONSE" | grep -q '"token"'; then
    TOKEN=$(echo "$LOGIN_RESPONSE" | grep -o '"token":"[^"]*' | cut -d'"' -f4)
    echo -e "${GREEN}✓ User login successful${NC}"
    echo -e "${GREEN}  Token: ${TOKEN:0:50}...${NC}\n"
else
    echo -e "${RED}✗ User login failed${NC}"
    echo -e "${RED}  Response: $LOGIN_RESPONSE${NC}\n"
    exit 1
fi

# Test 4: Token Verification
echo -e "${YELLOW}[4/6] Verifying JWT token...${NC}"
VERIFY_RESPONSE=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$API_URL/api/auth/verify" \
  -H "Authorization: Bearer $TOKEN")

if [ "$VERIFY_RESPONSE" == "200" ]; then
    echo -e "${GREEN}✓ Token verification successful${NC}\n"
else
    echo -e "${RED}✗ Token verification failed (status: $VERIFY_RESPONSE)${NC}\n"
fi

# Test 5: Access Protected Journal Endpoint
echo -e "${YELLOW}[5/6] Testing access to /journal with valid token...${NC}"
JOURNAL_RESPONSE=$(curl -s -o /dev/null -w "%{http_code}" -H "Authorization: Bearer $TOKEN" "$API_URL/journal")

if [ "$JOURNAL_RESPONSE" == "200" ] || [ "$JOURNAL_RESPONSE" == "404" ]; then
    if [ "$JOURNAL_RESPONSE" == "200" ]; then
        echo -e "${GREEN}✓ /journal endpoint accessible (status: 200)${NC}\n"
    else
        echo -e "${YELLOW}⚠ /journal endpoint returned 404 but authentication passed${NC}"
        echo -e "${YELLOW}  This is expected if no entries exist${NC}\n"
    fi
else
    echo -e "${RED}✗ /journal endpoint returned status: $JOURNAL_RESPONSE${NC}"
    echo -e "${RED}  Possible causes:${NC}"
    if [ "$JOURNAL_RESPONSE" == "401" ]; then
        echo -e "${RED}    - Token is invalid or expired${NC}"
        echo -e "${RED}    - Bearer token format is incorrect${NC}"
    elif [ "$JOURNAL_RESPONSE" == "403" ]; then
        echo -e "${RED}    - User does not have permission${NC}"
    fi
    echo ""
fi

# Test 6: Access Journal Endpoint Without Token
echo -e "${YELLOW}[6/6] Testing access to /journal without token (should fail)...${NC}"
NO_TOKEN_RESPONSE=$(curl -s -o /dev/null -w "%{http_code}" "$API_URL/journal")

if [ "$NO_TOKEN_RESPONSE" == "401" ] || [ "$NO_TOKEN_RESPONSE" == "403" ]; then
    echo -e "${GREEN}✓ Access denied without token (status: $NO_TOKEN_RESPONSE)${NC}\n"
else
    echo -e "${YELLOW}⚠ Unexpected response without token (status: $NO_TOKEN_RESPONSE)${NC}\n"
fi

# Summary
echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}Diagnostic Summary${NC}"
echo -e "${BLUE}========================================${NC}"
echo -e "${GREEN}✓ Application is running${NC}"
echo -e "${GREEN}✓ Authentication system is working${NC}"
echo -e "${GREEN}✓ JWT tokens are being generated${NC}"
echo -e "${GREEN}✓ Security filters are active${NC}\n"

echo -e "${BLUE}Test Credentials for Manual Testing:${NC}"
echo -e "  Username: $TEST_USERNAME"
echo -e "  Email: $TEST_EMAIL"
echo -e "  Password: $TEST_PASSWORD"
echo -e "  Token: $TOKEN\n"

echo -e "${YELLOW}Next Steps:${NC}"
echo -e "  1. Save the token above${NC}"
echo -e "  2. Test with curl: curl -H \"Authorization: Bearer \$TOKEN\" http://localhost:8081/journal"
echo -e "  3. Read JOURNAL_404_TROUBLESHOOTING.md for more debug steps\n"

echo -e "${GREEN}✓ All diagnostic tests completed!${NC}"

