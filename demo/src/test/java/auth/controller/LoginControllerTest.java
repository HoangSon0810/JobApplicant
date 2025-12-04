package auth.controller;

import auth.dto.ErrorResponse;
import auth.dto.LoginRequest;
import auth.dto.LoginResponse;
import auth.service.LoginService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LoginControllerTest {

    @Mock
    private LoginService loginService;

    private LoginController loginController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        loginController = new LoginController(loginService);
    }

    @Test
    void testLogin_Success() {
        // Arrange
        LoginRequest request = new LoginRequest("test@example.com", "password123");
        LoginResponse expectedResponse = LoginResponse.builder()
                .token("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
                .tokenType("Bearer")
                .expiresIn(86400)
                .userId("user123")
                .role("USER")
                .build();
        
        when(loginService.login(any(LoginRequest.class))).thenReturn(expectedResponse);

        // Act
        ResponseEntity<?> response = loginController.login(request);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof LoginResponse);
        LoginResponse loginResponse = (LoginResponse) response.getBody();
        assertEquals("Bearer", loginResponse.getTokenType());
        assertEquals("user123", loginResponse.getUserId());
        assertEquals("USER", loginResponse.getRole());
        verify(loginService, times(1)).login(any(LoginRequest.class));
    }

    @Test
    void testLogin_InvalidCredentials() {
        // Arrange
        LoginRequest request = new LoginRequest("test@example.com", "wrongpassword");
        when(loginService.login(any(LoginRequest.class)))
                .thenThrow(new BadCredentialsException("Invalid email or password"));

        // Act
        ResponseEntity<?> response = loginController.login(request);

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof ErrorResponse);
        ErrorResponse errorResponse = (ErrorResponse) response.getBody();
        assertEquals("invalid_credentials", errorResponse.getError());
    }

    @Test
    void testLogin_AccountNotActivated() {
        // Arrange
        LoginRequest request = new LoginRequest("test@example.com", "password123");
        when(loginService.login(any(LoginRequest.class)))
                .thenThrow(new DisabledException("Account is not activated"));

        // Act
        ResponseEntity<?> response = loginController.login(request);

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof ErrorResponse);
        ErrorResponse errorResponse = (ErrorResponse) response.getBody();
        assertEquals("account_not_activated", errorResponse.getError());
    }

    @Test
    void testLogin_UnexpectedError() {
        // Arrange
        LoginRequest request = new LoginRequest("test@example.com", "password123");
        when(loginService.login(any(LoginRequest.class)))
                .thenThrow(new RuntimeException("Unexpected error"));

        // Act
        ResponseEntity<?> response = loginController.login(request);

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof ErrorResponse);
        ErrorResponse errorResponse = (ErrorResponse) response.getBody();
        assertEquals("invalid_credentials", errorResponse.getError());
    }
}
