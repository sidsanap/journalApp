package net.engineeringdigest.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.enums.UserType;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Save entry (existing functionality)
     */
    public void saveEntry(User user) {
        try {
            userRepository.save(user);
        } catch (Exception e) {
            log.error("Exception ", e);
        }
    }

    /**
     * Save new user with USER role
     */
    public void saveNewUser(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            user.setUserType(UserType.CUSTOMER);
            user.setCreatedAt(System.currentTimeMillis());
            user.setUpdatedAt(System.currentTimeMillis());
            user.setActive(true);
            userRepository.save(user);
        } catch (Exception e) {
            log.error("Exception logger ", e);
        }
    }

    /**
     * Save admin user with ADMIN role
     */
    public void saveAdminUser(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("ADMIN", "USER"));
            user.setUserType(UserType.ADMIN);
            user.setCreatedAt(System.currentTimeMillis());
            user.setUpdatedAt(System.currentTimeMillis());
            user.setActive(true);
            userRepository.save(user);
            log.info("Admin user created: {}", user.getUserName());
        } catch (Exception e) {
            log.error("Exception ", e);
        }
    }

    /**
     * Save hotel owner user
     */
    public void saveHotelOwnerUser(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("HOTEL_OWNER", "USER"));
            user.setUserType(UserType.HOTEL_OWNER);
            user.setCreatedAt(System.currentTimeMillis());
            user.setUpdatedAt(System.currentTimeMillis());
            user.setActive(true);
            userRepository.save(user);
            log.info("Hotel owner user created: {}", user.getUserName());
        } catch (Exception e) {
            log.error("Exception ", e);
        }
    }

    /**
     * Find user by ID
     */
    public Optional<User> findById(ObjectId myId) {
        return userRepository.findById(myId);
    }

    /**
     * Delete user by ID
     */
    public void deleteById(ObjectId myId) {
        userRepository.deleteById(myId);
    }

    /**
     * Get all users
     */
    public List<User> getAll() {
        return userRepository.findAll();
    }

    /**
     * Find user by username
     */
    public User findByUserName(String username) {
        return userRepository.findByUserName(username);
    }

    /**
     * Find user by email
     */
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Find user by phone number
     */
    public Optional<User> findByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber);
    }

    /**
     * Find all users by type
     */
    public List<User> findByUserType(UserType userType) {
        return userRepository.findByUserType(userType);
    }

    /**
     * Find all hotel owners
     */
    public List<User> findAllHotelOwners() {
        return userRepository.findByUserTypeAndActive(UserType.HOTEL_OWNER, true);
    }

    /**
     * Find all active users
     */
    public List<User> findAllActiveUsers() {
        return userRepository.findByActive(true);
    }

    /**
     * Update user profile
     */
    public Optional<User> updateUserProfile(ObjectId userId, User updatedUser) {
        Optional<User> existingUser = findById(userId);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setFullName(updatedUser.getFullName());
            user.setAddress(updatedUser.getAddress());
            user.setCity(updatedUser.getCity());
            user.setState(updatedUser.getState());
            user.setCountry(updatedUser.getCountry());
            user.setPostalCode(updatedUser.getPostalCode());
            user.setPhoneNumber(updatedUser.getPhoneNumber());
            user.setProfileImage(updatedUser.getProfileImage());
            user.setUpdatedAt(System.currentTimeMillis());
            userRepository.save(user);
            log.info("User profile updated: {}", user.getUserName());
            return Optional.of(user);
        }
        return Optional.empty();
    }

    /**
     * Deactivate user account
     */
    public boolean deactivateUser(ObjectId userId) {
        Optional<User> existingUser = findById(userId);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setActive(false);
            user.setUpdatedAt(System.currentTimeMillis());
            userRepository.save(user);
            log.info("User account deactivated: {}", user.getUserName());
            return true;
        }
        return false;
    }

    /**
     * Activate user account
     */
    public boolean activateUser(ObjectId userId) {
        Optional<User> existingUser = findById(userId);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setActive(true);
            user.setUpdatedAt(System.currentTimeMillis());
            userRepository.save(user);
            log.info("User account activated: {}", user.getUserName());
            return true;
        }
        return false;
    }

    /**
     * Change user password
     */
    public boolean changePassword(ObjectId userId, String oldPassword, String newPassword) {
        Optional<User> existingUser = findById(userId);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            if (passwordEncoder.matches(oldPassword, user.getPassword())) {
                user.setPassword(passwordEncoder.encode(newPassword));
                user.setUpdatedAt(System.currentTimeMillis());
                userRepository.save(user);
                log.info("Password changed for user: {}", user.getUserName());
                return true;
            }
        }
        return false;
    }
}
