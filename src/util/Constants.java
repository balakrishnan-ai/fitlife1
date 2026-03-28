package util;

import java.awt.Color;
import java.awt.Font;

/**
 * Application Constants
 * Centralized configuration for colors, fonts, and other constants
 */
public class Constants {

    // ========== Application Info ==========
    public static final String APP_NAME = "FitLife - Diet & Fitness Management System";
    public static final String APP_VERSION = "1.0.0";
    public static final String COMPANY_NAME = "FitLife Inc.";

    // ========== User Roles ==========
    public static final String ROLE_ADMIN = "Admin";
    public static final String ROLE_USER = "User";

    // ========== Activity Levels ==========
    public static final String[] ACTIVITY_LEVELS = {
            "Sedentary",
            "Lightly Active",
            "Moderate",
            "Very Active",
            "Extremely Active"
    };

    // ========== Diet Types ==========
    public static final String[] DIET_TYPES = {
            "Vegetarian",
            "Non-Vegetarian",
            "Vegan",
            "Keto",
            "High-Protein",
            "Low-Carb",
            "Balanced"
    };

    // ========== Workout Types ==========
    public static final String[] WORKOUT_TYPES = {
            "Cardio",
            "Strength",
            "Flexibility",
            "HIIT",
            "Yoga",
            "Mixed"
    };

    // ========== Difficulty Levels ==========
    public static final String[] DIFFICULTY_LEVELS = {
            "Beginner",
            "Intermediate",
            "Advanced"
    };

    // ========== Meal Types ==========
    public static final String[] MEAL_TYPES = {
            "Breakfast",
            "Lunch",
            "Dinner",
            "Snack"
    };

    // ========== Status Options ==========
    public static final String[] PLAN_STATUS = {
            "Active",
            "Completed",
            "Paused"
    };

    // ========== Color Palette (Dark Mode Theme) ==========
    // Primary Colors
    public static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Professional Blue
    public static final Color SECONDARY_COLOR = new Color(46, 204, 113);    // Success Green
    public static final Color DANGER_COLOR = new Color(231, 76, 60);        // Error Red
    public static final Color WARNING_COLOR = new Color(241, 196, 15);      // Warning Yellow

    // Background Colors
    public static final Color BG_PRIMARY = new Color(33, 33, 33);           // Dark Gray
    public static final Color BG_SECONDARY = new Color(45, 45, 45);         // Slightly Lighter Gray
    public static final Color BG_TERTIARY = new Color(55, 55, 55);          // Even Lighter Gray

    // Text Colors
    public static final Color TEXT_PRIMARY = new Color(255, 255, 255);      // White
    public static final Color TEXT_SECONDARY = new Color(189, 189, 189);    // Light Gray
    public static final Color TEXT_DISABLED = new Color(117, 117, 117);     // Medium Gray

    // Border Colors
    public static final Color BORDER_COLOR = new Color(76, 76, 76);         // Border Gray

    // ========== Fonts ==========
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_SUBHEADING = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 10);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 12);

    // ========== UI Dimensions ==========
    public static final int WINDOW_WIDTH = 1400;
    public static final int WINDOW_HEIGHT = 800;
    public static final int SIDEBAR_WIDTH = 250;
    public static final int PADDING = 15;
    public static final int COMPONENT_SPACING = 10;
    public static final int BORDER_RADIUS = 8;
    public static final int BUTTON_HEIGHT = 40;
    public static final int TEXTFIELD_HEIGHT = 35;

    // ========== Calorie Defaults ==========
    public static final int MIN_DAILY_CALORIES = 1200;
    public static final int MAX_DAILY_CALORIES = 4000;
    public static final int DEFAULT_WATER_INTAKE_ML = 2000;

    // ========== BMI Ranges ==========
    public static final double BMI_UNDERWEIGHT_MAX = 18.5;
    public static final double BMI_NORMAL_MAX = 25;
    public static final double BMI_OVERWEIGHT_MAX = 30;

    // ========== Session Timeout ==========
    public static final long SESSION_TIMEOUT_MINUTES = 30;
    public static final long SESSION_TIMEOUT_MILLIS = SESSION_TIMEOUT_MINUTES * 60 * 1000;

    // ========== Pagination ==========
    public static final int ITEMS_PER_PAGE = 10;
    public static final int MAX_RESULTS = 100;

    // ========== Date Formats ==========
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String DISPLAY_DATE_FORMAT = "dd/MM/yyyy";
    public static final String DISPLAY_TIME_FORMAT = "hh:mm a";

    // ========== File Paths ==========
    public static final String REPORTS_DIR = "./reports/";
    public static final String LOGS_DIR = "./logs/";
    public static final String TEMP_DIR = "./temp/";
    public static final String RESOURCES_DIR = "./resources/";

    // ========== API Response Codes ==========
    public static final int CODE_SUCCESS = 200;
    public static final int CODE_CREATED = 201;
    public static final int CODE_BAD_REQUEST = 400;
    public static final int CODE_UNAUTHORIZED = 401;
    public static final int CODE_FORBIDDEN = 403;
    public static final int CODE_NOT_FOUND = 404;
    public static final int CODE_CONFLICT = 409;
    public static final int CODE_SERVER_ERROR = 500;

    // ========== Messages ==========
    public static final String MSG_LOGIN_SUCCESS = "Login successful!";
    public static final String MSG_LOGIN_FAILED = "Invalid username or password";
    public static final String MSG_REGISTRATION_SUCCESS = "Registration successful! Please login.";
    public static final String MSG_REGISTRATION_FAILED = "Registration failed. Please try again.";
    public static final String MSG_LOGOUT_SUCCESS = "You have been logged out successfully";
    public static final String MSG_SESSION_EXPIRED = "Your session has expired. Please login again.";
    public static final String MSG_INVALID_INPUT = "Please enter valid information";
    public static final String MSG_SAVE_SUCCESS = "Data saved successfully";
    public static final String MSG_DELETE_SUCCESS = "Data deleted successfully";
    public static final String MSG_DELETE_CONFIRM = "Are you sure you want to delete this item?";
    public static final String MSG_ERROR_OCCURRED = "An error occurred. Please try again.";

    // ========== Email Configuration (for future use) ==========
    public static final String SMTP_HOST = "smtp.gmail.com";
    public static final int SMTP_PORT = 587;
    public static final String SMTP_USERNAME = "your-email@gmail.com";
    public static final String SMTP_PASSWORD = "your-password";

    // ========== Report Types ==========
    public static final String REPORT_PROGRESS = "Progress Report";
    public static final String REPORT_DIET = "Diet Report";
    public static final String REPORT_WORKOUT = "Workout Report";
    public static final String REPORT_SUMMARY = "Summary Report";
}
