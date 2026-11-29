package net.engineeringdigest.journalApp.enums;

/**
 * User Type Enumeration for StayHub Hotel Booking Application
 * Defines different user roles in the system for hotel business operations
 */
public enum UserType {
    /**
     * Regular customer who books hotels
     */
    CUSTOMER("customer", "Regular customer for hotel bookings"),

    /**
     * Hotel owner/manager who manages hotel listings
     */
    HOTEL_OWNER("hotel_owner", "Hotel owner or manager"),

    /**
     * Hotel staff member
     */
    HOTEL_STAFF("hotel_staff", "Hotel staff member"),

    /**
     * System administrator with full access
     */
    ADMIN("admin", "System administrator"),

    /**
     * Support staff member
     */
    SUPPORT_STAFF("support_staff", "Customer support staff");

    private final String code;
    private final String description;

    UserType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Get UserType by code
     */
    public static UserType fromCode(String code) {
        for (UserType type : UserType.values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        return CUSTOMER; // Default to CUSTOMER
    }
}

