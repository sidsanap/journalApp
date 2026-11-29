package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.config.Routes;
import net.engineeringdigest.journalApp.model.ApiResponse;
import net.engineeringdigest.journalApp.model.AuthRequest;
import net.engineeringdigest.journalApp.model.SignupRequest;
import net.engineeringdigest.journalApp.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication Controller - Industry Level Implementation
 * Handles user registration, login, and token verification with JWT authentication
 *
 * All endpoints follow standardized ApiResponse format
 */
@RestController
@RequestMapping(Routes.Auth.BASE)
@CrossOrigin(origins = {"http://localhost:3000", "https://online-study-frontend.vercel.app"})
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Register a new user
     * POST /api/auth/register
     *
     * Request body:
     * {
     *   "userName": "john_doe",
     *   "email": "john@example.com",
     *   "phoneNumber": "+1-555-123-4567",
     *   "fullName": "John Doe",
     *   "password": "SecurePass123",
     *   "confirmPassword": "SecurePass123",
     *   "userType": "CUSTOMER", // optional: CUSTOMER, HOTEL_OWNER, ADMIN
     *   "city": "Dubai",
     *   "country": "UAE"
     * }
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody SignupRequest signupRequest) {
        try {
            ApiResponse response = authService.register(signupRequest);

            if (response.isSuccess()) {
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse(false, "Registration failed: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Login user with username and password
     * POST /api/auth/login
     *
     * Request body:
     * {
     *   "userName": "john_doe",
     *   "password": "SecurePass123"
     * }
     *
     * Returns JWT token with user details and userType
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody AuthRequest authRequest) {
        try {
            ApiResponse response = authService.login(authRequest);

            if (response.isSuccess()) {
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
            }
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse(false, "Login failed: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Verify JWT token validity
     * POST /api/auth/verify
     *
     * Header:
     * Authorization: Bearer YOUR_JWT_TOKEN
     *
     * Returns user details if token is valid
     */
    @PostMapping("/verify")
    public ResponseEntity<ApiResponse> verifyToken(@RequestHeader("Authorization") String token) {
        try {
            // Extract token from Bearer format
            String jwt = null;
            if (token != null && token.startsWith("Bearer ")) {
                jwt = token.substring(7);
            }

            ApiResponse response = authService.verifyToken(jwt);

            if (response.isSuccess()) {
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
            }
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse(false, "Token verification failed: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Health check endpoint - No authentication required
     * GET /api/auth/health
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse> health() {
        ApiResponse response = new ApiResponse(true, "Auth service is running");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

