package net.engineeringdigest.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.enums.UserType;
import net.engineeringdigest.journalApp.model.ApiResponse;
import net.engineeringdigest.journalApp.model.AuthRequest;
import net.engineeringdigest.journalApp.model.AuthResponse;
import net.engineeringdigest.journalApp.model.SignupRequest;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.utilis.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
@Slf4j
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    private static final long TOKEN_EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    /**
     * Register a new user with industry-level validation
     */
    public ApiResponse register(SignupRequest signupRequest) {
        try {
            // Validate input - Username
            if (signupRequest.getUserName() == null || signupRequest.getUserName().trim().isEmpty()) {
                return new ApiResponse(false, "Username is required");
            }

            if (signupRequest.getUserName().length() < 3) {
                return new ApiResponse(false, "Username must be at least 3 characters");
            }

            if (!signupRequest.getUserName().matches("^[a-zA-Z0-9_]+$")) {
                return new ApiResponse(false, "Username can only contain letters, numbers, and underscores");
            }

            // Validate input - Full Name
            if (signupRequest.getFullName() == null || signupRequest.getFullName().trim().isEmpty()) {
                return new ApiResponse(false, "Full name is required");
            }

            // Validate input - Email
            if (signupRequest.getEmail() == null || signupRequest.getEmail().trim().isEmpty()) {
                return new ApiResponse(false, "Email is required");
            }

            // Strict email validation (RFC 5322 simplified)
            if (!isValidEmail(signupRequest.getEmail())) {
                return new ApiResponse(false, "Invalid email format. Please use a valid email address (example@domain.com)");
            }

            // Validate input - Phone Number
            if (signupRequest.getPhoneNumber() == null || signupRequest.getPhoneNumber().trim().isEmpty()) {
                return new ApiResponse(false, "Phone number is required");
            }

            // Strict phone number validation
            if (!isValidPhoneNumber(signupRequest.getPhoneNumber())) {
                return new ApiResponse(false, "Invalid phone number. Please use 10-15 digits (e.g., +1234567890 or 1234567890)");
            }

            // Validate input - Password
            if (signupRequest.getPassword() == null || signupRequest.getPassword().trim().isEmpty()) {
                return new ApiResponse(false, "Password is required");
            }

            // Validate password match
            if (!signupRequest.getPassword().equals(signupRequest.getConfirmPassword())) {
                return new ApiResponse(false, "Passwords do not match");
            }

            // Validate password length
            if (signupRequest.getPassword().length() < 6) {
                return new ApiResponse(false, "Password must be at least 6 characters long");
            }

            // Check if user already exists - Username
            if (userRepository.existsByUserName(signupRequest.getUserName())) {
                return new ApiResponse(false, "Username already exists. Please choose a different username");
            }

            // Check if email already exists
            if (userRepository.existsByEmail(signupRequest.getEmail())) {
                return new ApiResponse(false, "Email already registered. Please use a different email or login");
            }

            // Check if phone number already exists
            if (userRepository.existsByPhoneNumber(signupRequest.getPhoneNumber())) {
                return new ApiResponse(false, "Phone number already registered. Please use a different phone number");
            }

            // Determine user type (default to CUSTOMER if not specified)
            UserType userType = signupRequest.getUserType() != null ? signupRequest.getUserType() : UserType.CUSTOMER;

            // Create new user with all details
            User user = User.builder()
                    .userName(signupRequest.getUserName())
                    .email(signupRequest.getEmail())
                    .phoneNumber(signupRequest.getPhoneNumber())
                    .fullName(signupRequest.getFullName())
                    .password(passwordEncoder.encode(signupRequest.getPassword()))
                    .userType(userType)
                    .city(signupRequest.getCity())
                    .country(signupRequest.getCountry())
                    .roles(Arrays.asList("USER"))
                    .sentimentAnalysis(false)
                    .active(true)
                    .emailVerified(false)
                    .phoneVerified(false)
                    .createdAt(System.currentTimeMillis())
                    .updatedAt(System.currentTimeMillis())
                    .build();

            userRepository.save(user);

            // Generate token with userType
            String token = jwtUtil.generateToken(user.getUserName(), user.getUserType().getCode());

            AuthResponse authResponse = AuthResponse.builder()
                    .token(token)
                    .userName(user.getUserName())
                    .email(user.getEmail())
                    .phoneNumber(user.getPhoneNumber())
                    .fullName(user.getFullName())
                    .userType(user.getUserType())
                    .expiresIn(TOKEN_EXPIRATION_TIME)
                    .message("User registered successfully")
                    .success(true)
                    .build();

            log.info("User registered successfully: {} with type: {}", user.getUserName(), userType.getCode());
            return new ApiResponse(true, "Registration successful", authResponse);

        } catch (Exception e) {
            log.error("Error during registration", e);
            return new ApiResponse(false, "Registration failed: " + e.getMessage());
        }
    }

    /**
     * Validate email format (RFC 5322 simplified)
     */
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex) && email.length() >= 5 && email.length() <= 255;
    }

    /**
     * Validate phone number (10-15 digits, optional + at start)
     */
    private boolean isValidPhoneNumber(String phoneNumber) {
        // Remove formatting characters
        String cleaned = phoneNumber.replaceAll("[^0-9+]", "");
        // Allow 10-15 digits, optional + at start
        return cleaned.matches("^\\+?[0-9]{10,15}$");
    }

    /**
     * Login user with username and password - Industry standard implementation
     */
    public ApiResponse login(AuthRequest authRequest) {
        try {
            // Validate input
            if (authRequest.getUserName() == null || authRequest.getUserName().trim().isEmpty()) {
                return new ApiResponse(false, "Username is required");
            }

            if (authRequest.getPassword() == null || authRequest.getPassword().trim().isEmpty()) {
                return new ApiResponse(false, "Password is required");
            }

            // Check if user exists
            User user = userRepository.findByUserName(authRequest.getUserName());
            if (user == null) {
                log.warn("Login attempt with non-existent user: {}", authRequest.getUserName());
                return new ApiResponse(false, "Invalid username or password");
            }

            // Check if user is active
            if (!user.isActive()) {
                log.warn("Login attempt with inactive user: {}", authRequest.getUserName());
                return new ApiResponse(false, "Account is inactive. Please contact support");
            }

            // Authenticate user
            try {
                Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                authRequest.getUserName(),
                                authRequest.getPassword()
                        )
                );

                if (!authentication.isAuthenticated()) {
                    log.warn("Authentication failed for user: {}", authRequest.getUserName());
                    return new ApiResponse(false, "Invalid username or password");
                }

            } catch (Exception e) {
                log.error("Authentication failed for user: {}", authRequest.getUserName());
                return new ApiResponse(false, "Invalid username or password");
            }

            // Update last login time
            user.setLastLogin(System.currentTimeMillis());
            userRepository.save(user);

            // Generate token with userType
            String token = jwtUtil.generateToken(user.getUserName(), user.getUserType().getCode());

            AuthResponse authResponse = AuthResponse.builder()
                    .token(token)
                    .userName(user.getUserName())
                    .email(user.getEmail())
                    .phoneNumber(user.getPhoneNumber())
                    .fullName(user.getFullName())
                    .userType(user.getUserType())
                    .expiresIn(TOKEN_EXPIRATION_TIME)
                    .message("Login successful")
                    .success(true)
                    .build();

            log.info("User logged in successfully: {} with type: {}", user.getUserName(), user.getUserType().getCode());
            return new ApiResponse(true, "Login successful", authResponse);

        } catch (Exception e) {
            log.error("Error during login", e);
            return new ApiResponse(false, "Login failed: " + e.getMessage());
        }
    }

    /**
     * Verify token validity - Industry standard
     */
    public ApiResponse verifyToken(String token) {
        try {
            if (token == null || token.trim().isEmpty()) {
                return new ApiResponse(false, "Token is required");
            }

            boolean isValid = jwtUtil.validateToken(token);
            if (isValid) {
                String username = jwtUtil.extractUsername(token);
                User user = userRepository.findByUserName(username);
                if (user != null && user.isActive()) {
                    AuthResponse authResponse = AuthResponse.builder()
                            .userName(user.getUserName())
                            .email(user.getEmail())
                            .userType(user.getUserType())
                            .success(true)
                            .message("Token is valid")
                            .build();
                    return new ApiResponse(true, "Token is valid", authResponse);
                }
                return new ApiResponse(false, "User not found or inactive");
            }
            return new ApiResponse(false, "Token is invalid or expired");

        } catch (Exception e) {
            log.error("Error during token verification", e);
            return new ApiResponse(false, "Token verification failed: " + e.getMessage());
        }
    }
}

