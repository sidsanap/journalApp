package net.engineeringdigest.journalApp.entity;

import lombok.*;
import net.engineeringdigest.journalApp.enums.UserType;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Document(collection = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    @NonNull
    private String userName;

    @Indexed(unique = true)
    @NonNull
    private String email;

    @Indexed(unique = true)
    @NonNull
    private String phoneNumber;

    private String fullName;
    private String profileImage;
    private String address;
    private String city;
    private String state;
    private String country;
    private String postalCode;

    private boolean sentimentAnalysis;

    @NonNull
    private String password;

    @DBRef
    private List<JournalEntry> journalEntries = new ArrayList<>();

    private List<String> roles;

    /**
     * User type for hotel business operations
     * Values: CUSTOMER, HOTEL_OWNER, HOTEL_STAFF, ADMIN, SUPPORT_STAFF
     */
    @Builder.Default
    private UserType userType = UserType.CUSTOMER;

    /**
     * Account status
     */
    @Builder.Default
    private boolean active = true;

    /**
     * Email verification status
     */
    @Builder.Default
    private boolean emailVerified = false;

    /**
     * Phone verification status
     */
    @Builder.Default
    private boolean phoneVerified = false;

    /**
     * Last login timestamp
     */
    private Long lastLogin;

    /**
     * Account creation timestamp
     */
    private Long createdAt;

    /**
     * Last update timestamp
     */
    private Long updatedAt;
}
