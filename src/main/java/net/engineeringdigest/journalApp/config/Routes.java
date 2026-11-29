package net.engineeringdigest.journalApp.config;

/**
 * Routes Configuration - Centralized route management
 * This file defines all API endpoints for easy reference and management
 *
 * Supports modular architecture:
 * - Auth Module: /api/auth/**
 * - Journal Module: /journal/**
 * - User Module: /user/**
 * - Admin Module: /admin/**
 * - Hotel Module: /api/hotels/** (future)
 * - Booking Module: /api/bookings/** (future)
 */
public class Routes {

    // ==================== AUTH MODULE ====================
    public static class Auth {
        public static final String BASE = "/api/auth";

        public static final String REGISTER = BASE + "/register";
        public static final String LOGIN = BASE + "/login";
        public static final String VERIFY = BASE + "/Auverify";
        public static final String HEALTH = BASE + "/health";
        public static final String REFRESH_TOKEN = BASE + "/refresh";
        public static final String LOGOUT = BASE + "/logout";
        public static final String FORGOT_PASSWORD = BASE + "/forgot-password";
        public static final String RESET_PASSWORD = BASE + "/reset-password";
    }

    // ==================== JOURNAL MODULE ====================
    public static class Journal {
        public static final String BASE = "/journal";

        public static final String GET_ALL = BASE + "/all";
        public static final String CREATE = BASE;
        public static final String GET_BY_ID = BASE + "/{id}";
        public static final String UPDATE = BASE + "/{id}";
        public static final String DELETE = BASE + "/{id}";
        public static final String GET_BY_DATE = BASE + "/date/{date}";
    }

    // ==================== USER MODULE ====================
    public static class User {
        public static final String BASE = "/user";

        public static final String GET_ALL = BASE;
        public static final String GET_BY_ID = BASE + "/id/{id}";
        public static final String UPDATE = BASE;
        public static final String DELETE = BASE;
        public static final String GET_PROFILE = BASE + "/profile";
        public static final String UPDATE_PROFILE = BASE + "/profile";
        public static final String GET_DATA = BASE + "/get-data";
    }

    // ==================== ADMIN MODULE ====================
    public static class Admin {
        public static final String BASE = "/admin";

        public static final String GET_ALL_USERS = BASE + "/users";
        public static final String GET_USER = BASE + "/users/{id}";
        public static final String DELETE_USER = BASE + "/users/{id}";
        public static final String GET_ANALYTICS = BASE + "/analytics";
        public static final String GET_LOGS = BASE + "/logs";
    }

    // ==================== HOTEL MODULE (FUTURE) ====================
    public static class Hotel {
        public static final String BASE = "/api/hotels";

        public static final String SEARCH = BASE + "/search";
        public static final String GET_ALL = BASE;
        public static final String GET_BY_ID = BASE + "/{id}";
        public static final String CREATE = BASE;
        public static final String UPDATE = BASE + "/{id}";
        public static final String DELETE = BASE + "/{id}";
        public static final String GET_MY_HOTELS = BASE + "/my-hotels";
        public static final String GET_REVIEWS = BASE + "/{id}/reviews";
    }

    // ==================== ROOM MODULE (FUTURE) ====================
    public static class Room {
        public static final String BASE = "/api/rooms";

        public static final String GET_ALL = BASE;
        public static final String GET_BY_ID = BASE + "/{id}";
        public static final String CREATE = BASE;
        public static final String UPDATE = BASE + "/{id}";
        public static final String DELETE = BASE + "/{id}";
        public static final String GET_AVAILABLE = BASE + "/available";
        public static final String GET_BY_HOTEL = BASE + "/hotel/{hotelId}";
    }

    // ==================== BOOKING MODULE (FUTURE) ====================
    public static class Booking {
        public static final String BASE = "/api/bookings";

        public static final String CREATE = BASE;
        public static final String GET_ALL = BASE;
        public static final String GET_BY_ID = BASE + "/{id}";
        public static final String GET_MY_BOOKINGS = BASE + "/my-bookings";
        public static final String UPDATE = BASE + "/{id}";
        public static final String CANCEL = BASE + "/{id}/cancel";
        public static final String CONFIRM = BASE + "/{id}/confirm";
    }

    // ==================== POLL MODULE ====================
    public static class Poll {
        public static final String BASE = "/polls";

        public static final String GET_ALL = BASE;
        public static final String CREATE = BASE;
        public static final String VOTE = BASE + "/vote";
        public static final String GET_RESULTS = BASE + "/results";
    }

    // ==================== PUBLIC ROUTES ====================
    public static class Public {
        public static final String HEALTH = "/api/health";
        public static final String INFO = "/api/info";
        public static final String SEARCH_HOTELS = Hotel.SEARCH;
    }
}
