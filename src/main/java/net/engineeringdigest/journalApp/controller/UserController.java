package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.api.response.WeatherResponse;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.model.ApiResponse;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.service.UserService;
import net.engineeringdigest.journalApp.service.WeatherService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * User Controller - Industry Level Implementation with JWT Authentication
 * All endpoints require valid JWT token (except public endpoints)
 *
 * Roles:
 * - ADMIN: Full access to all user operations
 * - HOTEL_OWNER: Can manage own profile and hotel operations
 * - USER/CUSTOMER: Can view and update own profile
 */
@RestController
@RequestMapping("/user")
@CrossOrigin(origins = {"http://localhost:3000", "https://online-study-frontend.vercel.app"})
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WeatherService weatherService;

    /**
     * Get all users - ADMIN only
     * GET /user
     * Requires: JWT token with ADMIN role
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> getAllUsers() {
        try {
            List<User> userList = userService.getAll();
            if (userList != null && !userList.isEmpty()) {
                return new ResponseEntity<>(
                        new ApiResponse(true, "Retrieved " + userList.size() + " users", userList),
                        HttpStatus.OK
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "No users found"),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to retrieve users: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Get user by ID - ADMIN or owner of the user
     * GET /user/id/{id}
     * Requires: JWT token
     */
    @GetMapping("/id/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable ObjectId id) {
        try {
            Optional<User> user = userService.findById(id);
            if (user.isPresent()) {
                // Check authorization: Allow if ADMIN or own profile
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                User currentUser = userRepository.findByUserName(auth.getName());

                if (currentUser != null &&
                    (currentUser.getRoles().contains("ADMIN") || currentUser.getId().equals(id))) {
                    return new ResponseEntity<>(
                            new ApiResponse(true, "User retrieved successfully", user.get()),
                            HttpStatus.OK
                    );
                }
                return new ResponseEntity<>(
                        new ApiResponse(false, "Unauthorized to access this user"),
                        HttpStatus.FORBIDDEN
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "User not found"),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to retrieve user: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Get user by email - ADMIN only
     * GET /user/email/{email}
     * Requires: JWT token with ADMIN role
     */
    @GetMapping("/email/{email}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> getUserByEmail(@PathVariable String email) {
        try {
            Optional<User> user = userService.findByEmail(email);
            if (user.isPresent()) {
                return new ResponseEntity<>(
                        new ApiResponse(true, "User retrieved successfully", user.get()),
                        HttpStatus.OK
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "User not found with email: " + email),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to retrieve user: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Get user by phone number - ADMIN only
     * GET /user/phone/{phoneNumber}
     * Requires: JWT token with ADMIN role
     */
    @GetMapping("/phone/{phoneNumber}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> getUserByPhone(@PathVariable String phoneNumber) {
        try {
            Optional<User> user = userService.findByPhoneNumber(phoneNumber);
            if (user.isPresent()) {
                return new ResponseEntity<>(
                        new ApiResponse(true, "User retrieved successfully", user.get()),
                        HttpStatus.OK
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "User not found with phone: " + phoneNumber),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to retrieve user: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Get current user's profile
     * GET /user/profile
     * Requires: JWT token
     */
    @GetMapping("/profile")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> getProfile() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User user = userService.findByUserName(auth.getName());
            if (user != null) {
                return new ResponseEntity<>(
                        new ApiResponse(true, "Profile retrieved successfully", user),
                        HttpStatus.OK
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "User profile not found"),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to retrieve profile: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Update user profile
     * PUT /user/profile
     * Requires: JWT token
     */
    @PutMapping("/profile")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> updateProfile(@RequestBody User updatedUser) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User currentUser = userService.findByUserName(auth.getName());

            if (currentUser != null) {
                Optional<User> result = userService.updateUserProfile(currentUser.getId(), updatedUser);
                if (result.isPresent()) {
                    return new ResponseEntity<>(
                            new ApiResponse(true, "Profile updated successfully", result.get()),
                            HttpStatus.OK
                    );
                }
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to update profile"),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to update profile: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Delete user account
     * DELETE /user
     * Requires: JWT token (user can only delete own account, admin can delete any)
     */
    @DeleteMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> deleteUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User currentUser = userService.findByUserName(auth.getName());

            if (currentUser != null) {
                userRepository.deleteByUserName(currentUser.getUserName());
                return new ResponseEntity<>(
                        new ApiResponse(true, "User deleted successfully"),
                        HttpStatus.NO_CONTENT
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "User not found"),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to delete user: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Update user details - Deprecated, use PUT /user/profile instead
     * PUT /user
     * Requires: JWT token
     */
    @PutMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> updateUser(@RequestBody User user) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userName = auth.getName();
            User old = userService.findByUserName(userName);

            if (old != null) {
                old.setFullName(user.getFullName());
                old.setPhoneNumber(user.getPhoneNumber());
                old.setUpdatedAt(System.currentTimeMillis());
                userService.saveEntry(old);
                return new ResponseEntity<>(
                        new ApiResponse(true, "User updated successfully", old),
                        HttpStatus.OK
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "User not found"),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to update user: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Get weather data and greeting
     * GET /user/get-data
     * Requires: JWT token
     */
    @GetMapping("/get-data")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> getData() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            WeatherResponse weatherResponse = weatherService.getWeather("Dubai");

            String greeting = "Hi " + auth.getName();
            if (weatherResponse != null && weatherResponse.getCurrent() != null) {
                greeting += ", Weather feels like " + weatherResponse.getCurrent().getFeelslike();
            }

            return new ResponseEntity<>(
                    new ApiResponse(true, greeting),
                    HttpStatus.OK
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to retrieve data: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Deactivate user account - ADMIN or self
     * PATCH /user/{id}/deactivate
     * Requires: JWT token
     */
    @PatchMapping("/{id}/deactivate")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse> deactivateUser(@PathVariable ObjectId id) {
        try {
            // Check authorization
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User currentUser = userRepository.findByUserName(auth.getName());

            if (currentUser != null &&
                (currentUser.getRoles().contains("ADMIN") || currentUser.getId().equals(id))) {
                boolean result = userService.deactivateUser(id);
                if (result) {
                    return new ResponseEntity<>(
                            new ApiResponse(true, "User account deactivated successfully"),
                            HttpStatus.OK
                    );
                }
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "Unauthorized or user not found"),
                    HttpStatus.FORBIDDEN
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to deactivate user: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Activate user account - ADMIN only
     * PATCH /user/{id}/activate
     * Requires: JWT token with ADMIN role
     */
    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> activateUser(@PathVariable ObjectId id) {
        try {
            boolean result = userService.activateUser(id);
            if (result) {
                return new ResponseEntity<>(
                        new ApiResponse(true, "User account activated successfully"),
                        HttpStatus.OK
                );
            }
            return new ResponseEntity<>(
                    new ApiResponse(false, "User not found"),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiResponse(false, "Failed to activate user: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
