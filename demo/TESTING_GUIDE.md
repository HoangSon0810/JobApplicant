# Authentication Implementation - Testing Guide

## Overview
This guide provides step-by-step instructions for testing the JWT authentication implementation.

## Prerequisites
- Java 17 or later
- Maven 3.6+
- MongoDB Atlas access (credentials configured in application.yml)
- curl or Postman for API testing

## Running the Application

### 1. Build the Application
```bash
cd demo
./mvnw clean package -DskipTests
```

### 2. Start the Application
```bash
java -jar target/JobApplicantDemo-0.0.1-SNAPSHOT.jar
```

The application will:
- Start on port 8080
- Connect to MongoDB Atlas
- Create a test user automatically (if it doesn't exist)

You should see:
```
✓ Test user created:
  Email: test@example.com
  ID: <generated-id>
```

## Unit Tests

### Run All Unit Tests
```bash
./mvnw test -Dtest=LoginControllerTest
```

Expected output:
```
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
```

### Test Scenarios Covered
1. ✅ Successful login with valid credentials
2. ✅ Login failure with invalid password
3. ✅ Login failure for inactive account
4. ✅ Generic error handling

## Manual API Testing

### Test 1: Successful Login

**Request:**
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }' \
  -v
```

**Expected Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJlbWFpbCI6InRlc3RAZXhhbXBsZS5jb20iLCJyb2xlIjoiVVNFUiIsInN1YiI6IjxpZD4iLCJpYXQiOjE3MDE3MDAwMDAsImV4cCI6MTcwMTc4NjQwMCwiaXNzIjoiSm9iQXBwbGljYW50U3lzdGVtIn0.signature",
  "tokenType": "Bearer",
  "expiresIn": 86400,
  "userId": "<user-id>",
  "role": "USER"
}
```

**Verification:**
- HTTP status should be 200
- Response should contain a JWT token
- Token should be a valid JWT (3 parts separated by dots)
- tokenType should be "Bearer"
- expiresIn should be 86400 (24 hours in seconds)

### Test 2: Invalid Credentials

**Request:**
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "wrongpassword"
  }' \
  -v
```

**Expected Response (401 Unauthorized):**
```json
{
  "error": "invalid_credentials"
}
```

**Verification:**
- HTTP status should be 401
- Error message should be "invalid_credentials"

### Test 3: Non-existent User

**Request:**
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "nonexistent@example.com",
    "password": "password123"
  }' \
  -v
```

**Expected Response (401 Unauthorized):**
```json
{
  "error": "invalid_credentials"
}
```

### Test 4: Access Protected Endpoint with Token

**Step 1: Get Token**
```bash
TOKEN=$(curl -s -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "test@example.com", "password": "password123"}' \
  | jq -r '.token')

echo "Token: $TOKEN"
```

**Step 2: Use Token (if protected endpoint exists)**
```bash
curl -X GET http://localhost:8080/applicant/profile \
  -H "Authorization: Bearer $TOKEN" \
  -v
```

**Expected Behavior:**
- Without token: 401 Unauthorized
- With valid token: Access granted (or 404 if endpoint not implemented)
- With invalid token: 401 Unauthorized

### Test 5: Decode and Verify JWT Token

You can decode the JWT token at https://jwt.io to verify:

**Expected Claims:**
```json
{
  "sub": "<user-id>",
  "email": "test@example.com",
  "role": "USER",
  "iat": <timestamp>,
  "exp": <timestamp>,
  "iss": "JobApplicantSystem"
}
```

**Verify:**
- `sub` matches the userId from response
- `email` is correct
- `role` is "USER"
- `iss` is "JobApplicantSystem"
- `exp` (expiration) is 24 hours after `iat` (issued at)
- Token signature is valid (when using the secret from application.yml)

## Testing with Postman

### Import Collection

Create a Postman collection with these requests:

**1. Login**
- Method: POST
- URL: `http://localhost:8080/auth/login`
- Headers: `Content-Type: application/json`
- Body (raw JSON):
  ```json
  {
    "email": "test@example.com",
    "password": "password123"
  }
  ```

**2. Protected Endpoint (example)**
- Method: GET
- URL: `http://localhost:8080/applicant/profile`
- Headers: `Authorization: Bearer {{token}}`

Use Postman's "Tests" tab to extract the token:
```javascript
if (pm.response.code === 200) {
    var jsonData = pm.response.json();
    pm.environment.set("token", jsonData.token);
}
```

## Security Testing

### Test Account Activation Requirement

To test that inactive accounts cannot log in:

1. Create an inactive user in MongoDB:
```javascript
db.applicants.insertOne({
  email: "inactive@example.com",
  password: "$2a$10$...", // BCrypt hash of "password123"
  isActivated: false,
  isArchived: false
})
```

2. Try to login:
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "inactive@example.com",
    "password": "password123"
  }'
```

**Expected Response (401):**
```json
{
  "error": "account_not_activated"
}
```

### Test Token Expiration

1. Generate a token
2. Manually change JWT expiration in application.yml to a short time (e.g., 1 second)
3. Restart the application
4. Get a new token
5. Wait for expiration time to pass
6. Try to access a protected endpoint

**Expected:** 401 Unauthorized (token expired)

### Test Invalid Token Signature

1. Get a valid token
2. Modify a few characters in the token
3. Try to access a protected endpoint

**Expected:** 401 Unauthorized (invalid signature)

## Troubleshooting

### Application Won't Start

**Error:** MongoDB connection failed
- **Solution:** Verify MongoDB Atlas credentials in application.yml
- Check network connectivity to MongoDB Atlas

**Error:** Port 8080 already in use
- **Solution:** Change port in application.yml or stop the process using port 8080

### Login Returns 401 for Valid Credentials

**Possible causes:**
1. Password not hashed correctly in database
2. User isActivated = false
3. Email case mismatch

**Debug steps:**
1. Check MongoDB for user: `db.applicants.findOne({email: "test@example.com"})`
2. Verify isActivated is true
3. Verify password is BCrypt hash (starts with $2a$)

### Token Not Working

**Possible causes:**
1. Token expired
2. Wrong secret key
3. Token format incorrect

**Debug steps:**
1. Decode token at jwt.io
2. Check expiration claim
3. Verify signature with secret from application.yml

## Success Criteria Checklist

- [ ] Application starts successfully
- [ ] Test user is created automatically
- [ ] Login with valid credentials returns 200 and JWT token
- [ ] Login with invalid credentials returns 401 with error
- [ ] Login with non-existent user returns 401
- [ ] Inactive account cannot login
- [ ] JWT token contains correct claims (userId, email, role)
- [ ] Protected endpoints require authentication
- [ ] Unit tests pass (4/4)
- [ ] No security vulnerabilities in dependencies

## Additional Notes

### Creating Additional Test Users

To create additional test users, you can insert directly in MongoDB:

```javascript
// Generate BCrypt hash for "password123"
// Hash: $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy

db.applicants.insertOne({
  email: "newuser@example.com",
  password: "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy",
  phone: "1234567890",
  address: "123 Test St",
  city: "Test City",
  country: "Test Country",
  isActivated: true,
  isArchived: false,
  createdAt: new Date(),
  updatedAt: new Date()
})
```

### Environment Variables for Production

For production deployment, set these environment variables:

```bash
export JWT_SECRET="your-production-secret-key-here"
export JWT_ISSUER="YourProductionIssuer"
export JWT_EXPIRATION_MS="3600000"  # 1 hour
```

## Documentation References

- **API Documentation:** See `AUTH_API_DOCUMENTATION.md`
- **Security Summary:** See `SECURITY_SUMMARY.md`
- **Spring Security:** https://spring.io/projects/spring-security
- **JWT:** https://jwt.io/introduction
- **JJWT Library:** https://github.com/jwtk/jjwt
