package net.engineeringdigest.journalApp.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.engineeringdigest.journalApp.enums.UserType;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthResponse {
    private String token;
    private String userName;
    private String email;
    private String phoneNumber;
    private String fullName;
    private UserType userType;
    private String message;
    private boolean success;
    private Long expiresIn; // Token expiration time in milliseconds
}

