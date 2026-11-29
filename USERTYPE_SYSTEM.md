# 🎭 UserType System - Hotel Business Classification

## Overview
The UserType system provides role-based classification for different participants in the hotel booking ecosystem. Each UserType has specific permissions, capabilities, and dashboard access.

---

## 📊 UserType Classification

### 1. CUSTOMER (Default)
**Code**: `customer`  
**Description**: Regular customer for hotel bookings

#### Capabilities
- ✅ Create account
- ✅ Search and browse hotels
- ✅ Make hotel bookings
- ✅ View own bookings
- ✅ Cancel own bookings
- ✅ Update own profile
- ✅ Leave reviews
- ✅ Save favorite hotels
- ✅ View booking history

#### Access Restrictions
- ❌ Cannot access admin panel
- ❌ Cannot manage hotel listings
- ❌ Cannot access other user profiles
- ❌ Cannot view analytics
- ❌ Cannot manage payment methods directly
- ❌ Cannot view system logs

#### Dashboard Access
- Personal bookings
- Saved favorites
- My reviews
- Payment history
- Account settings

#### Typical Workflow
```
Register → Search Hotels → Book Room → Pay → Receive Confirmation
                                ↓
                         Check-in → Check-out → Leave Review
```

---

### 2. HOTEL_OWNER (Hotel Manager)
**Code**: `hotel_owner`  
**Description**: Hotel owner or manager

#### Capabilities
- ✅ Create hotel listing
- ✅ Manage room inventory
- ✅ Set pricing and availability
- ✅ Accept/reject bookings
- ✅ Track occupancy rates
- ✅ Manage staff members
- ✅ View revenue reports
- ✅ Update hotel information
- ✅ Manage amenities
- ✅ View customer reviews

#### Access Restrictions
- ❌ Cannot access other owners' hotels
- ❌ Cannot access system-level analytics
- ❌ Cannot modify user accounts
- ❌ Cannot access payment processing (limited)
- ❌ Cannot delete customer data
- ❌ Cannot access admin settings

#### Dashboard Access
- My Hotels (listings)
- Room Management
- Booking Calendar
- Revenue Dashboard
- Staff Management
- Guest Reviews
- Performance Metrics
- Occupancy Analytics

#### Typical Workflow
```
Register as HOTEL_OWNER → Create Hotel → Add Rooms → Set Prices
                                ↓
                    Receive Booked Reservations → Confirm → Manage Check-in
                                ↓
                              Collect Payments → Track Revenue
```

#### Business Metrics Available
- Total bookings (monthly/yearly)
- Revenue (monthly/yearly)
- Occupancy rate
- Average rating
- Cancellation rate
- Peak seasons analysis

---

### 3. HOTEL_STAFF
**Code**: `hotel_staff`  
**Description**: Hotel staff member

#### Capabilities
- ✅ View assigned bookings
- ✅ Check guest details
- ✅ Update room status
- ✅ Record guest feedback
- ✅ Generate check-in/check-out reports
- ✅ View daily schedules
- ✅ Report maintenance issues
- ✅ Access guest communication
- ✅ Update inventory
- ✅ Process refund requests (limited)

#### Access Restrictions
- ❌ Cannot modify pricing
- ❌ Cannot delete bookings
- ❌ Cannot access financial reports
- ❌ Cannot manage staff directory
- ❌ Cannot create new rooms
- ❌ Cannot access other hotels
- ❌ Cannot permanently delete data

#### Dashboard Access
- Today's Bookings
- Check-in/Check-out List
- Room Status
- Guest Communication
- Task Management
- Maintenance Reports
- Attendance/Shift Management

#### Typical Workflow
```
View Today's Bookings → Welcome Guests → Update Room Status
        ↓
Process Check-out → Collect Feedback → Update Maintenance
```

#### Role Variants
- **Front Desk Staff**: Check-in/check-out, guest services
- **Housekeeping Staff**: Room status, maintenance
- **Concierge**: Guest requests, information services
- **Manager on Duty**: Booking modifications, guest issues

---

### 4. ADMIN (System Administrator)
**Code**: `admin`  
**Description**: System administrator

#### Capabilities
- ✅ Full system access
- ✅ Manage all users
- ✅ Manage all hotels
- ✅ View all bookings
- ✅ Access system logs
- ✅ Generate reports
- ✅ Manage transactions
- ✅ Modify configurations
- ✅ Handle disputes
- ✅ Monitor system health
- ✅ Backup/restore data
- ✅ Manage API keys

#### Access Restrictions
- ⚠️ Can perform any action (with audit trail)
- ⚠️ Responsibility for system security

#### Dashboard Access
- User Management
- Hotel Management
- Booking Analytics
- System Analytics
- Transaction Reports
- System Logs & Audit Trail
- User Support
- Configuration Panel
- Payment Management
- Performance Metrics

#### Typical Workflow
```
Monitor System → Handle Escalations → Manage Users → View Analytics
        ↓
Resolve Issues → Update System → Maintain Security
```

#### Administrative Functions
- Deactivate/Activate user accounts
- Ban/Unban hotels
- Dispute resolution
- Refund authorization
- User support escalation
- System configuration
- Security management

---

### 5. SUPPORT_STAFF
**Code**: `support_staff`  
**Description**: Customer support representative

#### Capabilities
- ✅ View user details (read-only)
- ✅ Access customer bookings
- ✅ View customer communication history
- ✅ Create support tickets
- ✅ Send notifications
- ✅ Provide assistance
- ✅ Escalate to admin
- ✅ View FAQ and help articles
- ✅ Track support tickets
- ✅ Generate support reports

#### Access Restrictions
- ❌ Cannot modify user data
- ❌ Cannot access financial data
- ❌ Cannot delete bookings
- ❌ Cannot modify pricing
- ❌ Cannot access system logs
- ❌ Cannot manage other support staff
- ❌ Cannot view sensitive data

#### Dashboard Access
- Support Tickets
- Customer Queries
- Communication Logs
- Knowledge Base
- My Tickets
- Resolution Tracker
- Customer Feedback
- Escalation Queue

#### Typical Workflow
```
Receive Support Ticket → Research Issue → Respond to Customer
        ↓
Resolve → Close Ticket → Follow-up (if needed)
```

#### Support Categories
- Booking issues
- Payment problems
- Account access
- Cancellation requests
- Refund inquiries
- Technical issues
- General inquiries

---

## 🔄 User Type Transitions

### Upgrade Path: CUSTOMER → HOTEL_OWNER
```
Application → Verification → Approval → Upgrade
     ↓
  Admin review required + Document verification
```

#### Requirements
- Verified email & phone
- Valid hotel business documents
- Bank account verification
- Identity verification
- 5+ days in system (optional)

### Downgrade Path: HOTEL_OWNER → CUSTOMER
```
Request Removal → Deactivate Hotels → Confirm → Downgrade
    ↓
  All hotels moved to inactive
  Active bookings transferred to support
  Refunds processed
```

### Admin Assignment: CUSTOMER → SUPPORT_STAFF/HOTEL_STAFF
```
Admin selects user → Assign role → Confirm → Send credentials
```

---

## 📈 Permission Matrix

| Permission | CUSTOMER | HOTEL_OWNER | HOTEL_STAFF | SUPPORT_STAFF | ADMIN |
|-----------|----------|------------|------------|---------------|--------|
| **Profile Management** |
| View own profile | ✅ | ✅ | ✅ | ✅ | ✅ |
| Update own profile | ✅ | ✅ | ✅ | ✅ | ✅ |
| View other profiles | ❌ | ❌ | ❌ | ✅(Read) | ✅ |
| Delete account | ✅ | ✅ | ❌ | ❌ | ✅ |
| **Booking Management** |
| Create booking | ✅ | ❌ | ❌ | ❌ | ✅ |
| View own bookings | ✅ | ✅ | ✅ | ✅ | ✅ |
| View all bookings | ❌ | ✅ | ✅ | ✅ | ✅ |
| Cancel booking | ✅ | ✅ | ❌ | ❌ | ✅ |
| Modify booking | ✅ | ✅ | ❌ | ✅(Limited) | ✅ |
| **Hotel Management** |
| Create hotel listing | ❌ | ✅ | ❌ | ❌ | ✅ |
| Update hotel info | ❌ | ✅ | ❌ | ❌ | ✅ |
| Delete hotel | ❌ | ✅ | ❌ | ❌ | ✅ |
| Manage rooms | ❌ | ✅ | ✅ | ❌ | ✅ |
| Set pricing | ❌ | ✅ | ❌ | ❌ | ✅ |
| **Financial** |
| View own transactions | ✅ | ✅ | ❌ | ❌ | ✅ |
| View all transactions | ❌ | ❌ | ❌ | ❌ | ✅ |
| Process refund | ❌ | ❌ | ❌ | ✅(Limited) | ✅ |
| View analytics | ❌ | ✅ | ❌ | ❌ | ✅ |
| **System Management** |
| Manage users | ❌ | ❌ | ❌ | ❌ | ✅ |
| View system logs | ❌ | ❌ | ❌ | ❌ | ✅ |
| Configure system | ❌ | ❌ | ❌ | ❌ | ✅ |
| Manage support staff | ❌ | ❌ | ❌ | ❌ | ✅ |
| Access API | ❌ | ✅ | ❌ | ❌ | ✅ |

---

## 🔐 Token Claims for UserType

### JWT Payload Example
```json
{
  "sub": "john_doe",
  "userType": "customer",
  "roles": ["USER"],
  "iat": 1746144000,
  "exp": 1746147600,
  "aud": "stayhub",
  "iss": "stayhub-auth"
}
```

### Token with Multiple Roles
```json
{
  "sub": "hotel_manager",
  "userType": "hotel_owner",
  "roles": ["HOTEL_OWNER", "USER"],
  "hotelId": "507f1f77bcf86cd799439011",
  "iat": 1746144000,
  "exp": 1746147600
}
```

---

## 📋 Registration by UserType

### Customer Registration
```
POST /api/auth/register
{
  "userName": "john_customer",
  "email": "john@gmail.com",
  "phoneNumber": "+1-555-123-4567",
  "fullName": "John Customer",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123",
  "userType": "CUSTOMER"  // default
}
```

### Hotel Owner Registration (with verification)
```
POST /api/auth/register
{
  "userName": "raj_hotel",
  "email": "raj@hotelmail.com",
  "phoneNumber": "+971-4-123-4567",
  "fullName": "Raj Hotels Manager",
  "password": "SecurePass123",
  "confirmPassword": "SecurePass123",
  "userType": "HOTEL_OWNER",
  "businessRegistration": "AB-12345",
  "city": "Dubai",
  "country": "UAE"
}
```

---

## 📊 Analytics by UserType

### CUSTOMER Analytics
- Total bookings made
- Average spending
- Favorite hotels
- Cancellation rate
- Review activity

### HOTEL_OWNER Analytics
- Monthly revenue
- Occupancy rate
- Average rating
- Guest arrival patterns
- Revenue trends
- Booking sources
- Seasonal analysis

### ADMIN Analytics
- System-wide statistics
- User growth
- Revenue trends
- Fraud detection
- Platform health
- Performance metrics

---

## 🛡️ Security by UserType

| UserType | Account Deactivation | Email Verification | Phone Verification | 2FA Eligible |
|----------|-------------------|------------------|------------------|-------------|
| CUSTOMER | Self | Yes | No | ⭐⭐ |
| HOTEL_OWNER | Self (with confirmation) | Yes | Yes | ⭐⭐⭐⭐ |
| HOTEL_STAFF | Admin only | Yes | Yes | ⭐⭐⭐ |
| SUPPORT_STAFF | Admin only | Yes | Yes | ⭐⭐⭐ |
| ADMIN | Admin only | Yes | Yes | ⭐⭐⭐⭐⭐ |

---

## 📞 Support by UserType

### CUSTOMER Support
- Booking assistance
- Payment issues
- Account problems
- Refund requests
- Technical support

### HOTEL_OWNER Support
- Listing management
- Revenue questions
- Booking management
- System features
- Business inquiries

### HOTEL_STAFF Support
- Day-to-day operations
- Guest services
- Maintenance coordination
- System navigation

---

## 🎯 Future UserType Additions

Planned for future releases:
- `TRAVEL_AGENT` - Corporate travel management
- `CORPORATE_ADMIN` - Company booking management
- `PAYMENT_AGENT` - Payment processing
- `REVIEWER` - Professional reviewers
- `AFFILIATE` - Marketing partners

---

**Last Updated**: May 6, 2026  
**UserType System Version**: 1.0  
**Status**: Production Ready ✅

