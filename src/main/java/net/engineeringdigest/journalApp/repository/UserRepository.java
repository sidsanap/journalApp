package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.enums.UserType;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, ObjectId> {

    /**
     * Find user by username
     */
    User findByUserName(String userName);

    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);

    /**
     * Find user by phone number
     */
    Optional<User> findByPhoneNumber(String phoneNumber);

    /**
     * Delete user by username
     */
    void deleteByUserName(String name);

    /**
     * Check if username exists
     */
    boolean existsByUserName(String userName);

    /**
     * Check if email exists
     */
    boolean existsByEmail(String email);

    /**
     * Check if phone number exists
     */
    boolean existsByPhoneNumber(String phoneNumber);

    /**
     * Find all users by userType
     */
    List<User> findByUserType(UserType userType);

    /**
     * Find all hotel owners
     */
    List<User> findByUserTypeAndActive(UserType userType, boolean active);

    /**
     * Find all active users
     */
    List<User> findByActive(boolean active);

    /**
     * Find users by city (for hotel searches)
     */
    @Query("{ 'city': ?0 }")
    List<User> findUsersByCity(String city);

}


