package net.engineeringdigest.journalApp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.engineeringdigest.journalApp.enums.UserType;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignupRequest {
    private String userName;
    private String email;
    private String phoneNumber;
    private String fullName;
    private String password;
    private String confirmPassword;

    /**
     * User type for hotel operations (optional, defaults to CUSTOMER)
     * Values: CUSTOMER, HOTEL_OWNER, HOTEL_STAFF, ADMIN, SUPPORT_STAFF
     */
    @Builder.Default
    private UserType userType = UserType.CUSTOMER;

    private String city;
    private String country;
}
