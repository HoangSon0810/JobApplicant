# JWT Authentication API Documentation

## Overview
This document describes the JWT-based authentication system implemented for the Job Applicant system.

## Authentication Endpoint

### POST /auth/login

Authenticates a user via email and password and returns a signed JWT token.

**URL:** `POST http://localhost:8080/auth/login`

**Request Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "email": "test@example.com",
  "password": "password123"
}
```

**Success Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 86400,
  "userId": "abc123",
  "role": "USER"
}
```

**Error Responses:**

**401 Unauthorized - Invalid Credentials:**
```json
{
  "error": "invalid_credentials"
}
```

**401 Unauthorized - Account Not Activated:**
```json
{
  "error": "account_not_activated"
}
```

## Using the JWT Token

Once you receive a token, include it in the `Authorization` header for protected endpoints:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## Protected Endpoints

The following endpoint patterns require authentication:
- `/applicant/**`
- `/application/**`
- `/subscription/**`
- `/notification/**`
- `/admin/**`

## Testing with cURL

### 1. Login with valid credentials:
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

### 2. Login with invalid credentials:
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "wrongpassword"
  }'
```

### 3. Access a protected endpoint with token:
```bash
# First, get the token
TOKEN=$(curl -s -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "test@example.com", "password": "password123"}' \
  | jq -r '.token')

# Then use it to access a protected endpoint
curl -X GET http://localhost:8080/applicant/profile \
  -H "Authorization: Bearer $TOKEN"
```

## Test User

A test user is automatically created when the application starts (if it doesn't already exist):

- **Email:** test@example.com
- **Password:** password123
- **Status:** Activated

## JWT Configuration

The JWT configuration can be customized in `application.yml`:

```yaml
jwt:
  secret: "mySecretKeyForJWTTokenGenerationPleaseChangeInProductionThisIsVeryLongSecretKey123456789"
  issuer: "JobApplicantSystem"
  expirationMs: 86400000  # 24 hours
  header: "Authorization"
  prefix: "Bearer "
```

## Security Features

1. **Password Hashing:** All passwords are hashed using BCrypt before storage
2. **JWT Signing:** Tokens are signed using HMAC SHA-256 (HS256)
3. **Token Validation:** All protected endpoints validate the JWT token
4. **Account Activation Check:** Only activated accounts can log in
5. **Stateless Authentication:** No server-side session storage required

## Implementation Details

### Components

1. **LoginController** (`auth/controller/LoginController.java`)
   - Handles POST /auth/login requests
   - Returns appropriate error responses for different failure scenarios

2. **LoginService** (`auth/service/LoginService.java`)
   - Validates user credentials
   - Checks account activation status
   - Generates JWT tokens

3. **JwtTokenProvider** (`common/security/JwtTokenProvider.java`)
   - Generates JWT tokens with user claims
   - Validates JWT tokens
   - Extracts user information from tokens

4. **JwtAuthenticationFilter** (`common/security/JwtAuthenticationFilter.java`)
   - Intercepts requests to protected endpoints
   - Extracts and validates JWT tokens
   - Sets authentication in Spring Security context

5. **WebSecurityConfig** (`common/security/WebSecurityConfig.java`)
   - Configures Spring Security
   - Defines public and protected endpoints
   - Sets up authentication provider

## JWT Token Structure

The JWT token contains the following claims:

```json
{
  "sub": "userId",
  "email": "user@example.com",
  "role": "USER",
  "iat": 1701700000,
  "exp": 1701786400,
  "iss": "JobApplicantSystem"
}
```

- **sub:** User ID (subject)
- **email:** User's email address
- **role:** User's role (e.g., USER, ADMIN)
- **iat:** Issued at (timestamp)
- **exp:** Expiration (timestamp)
- **iss:** Issuer (JobApplicantSystem)
