package util;

import java.time.LocalDate;
import java.util.regex.Pattern;

/**
 * Input Validation Utility
 * Provides validation methods for user inputs and data integrity
 */
public class ValidationUtils {

    // Regular expression patterns
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    private static final Pattern USERNAME_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_]{3,20}$"
    );
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^[0-9\\-\\+\\(\\)\\s]{10,15}$"
    );

    /**
     * Validate email format
     * @param email Email address to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validate username format
     * @param username Username to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username).matches();
    }

    /**
     * Validate password strength
     * @param password Password to validate
     * @return true if password meets minimum requirements
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 6) {
            return false;
        }
        // At least one uppercase, one lowercase, one digit
        return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{6,}$");
    }

    /**
     * Validate phone number format
     * @param phone Phone number to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * Validate age
     * @param age Age to validate
     * @return true if age is between 13 and 150
     */
    public static boolean isValidAge(int age) {
        return age >= 13 && age <= 150;
    }

    /**
     * Validate height in cm
     * @param height Height in centimeters
     * @return true if height is valid (typically 100-250 cm)
     */
    public static boolean isValidHeight(double height) {
        return height >= 100 && height <= 250;
    }

    /**
     * Validate weight in kg
     * @param weight Weight in kilograms
     * @return true if weight is valid (typically 20-500 kg)
     */
    public static boolean isValidWeight(double weight) {
        return weight >= 20 && weight <= 500;
    }

    /**
     * Validate BMI
     * @param bmi Body Mass Index
     * @return true if BMI is in valid range
     */
    public static boolean isValidBMI(double bmi) {
        return bmi >= 10 && bmi <= 60;
    }

    /**
     * Validate calories
     * @param calories Calorie value
     * @return true if calories are in valid range
     */
    public static boolean isValidCalories(int calories) {
        return calories >= 500 && calories <= 5000;
    }

    /**
     * Validate name
     * @param name Full name to validate
     * @return true if name is valid
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.matches("^[a-zA-Z \\-']{3,100}$");
    }

    /**
     * Validate date is not in the future
     * @param date Date to validate
     * @return true if date is today or in past
     */
    public static boolean isValidPastDate(LocalDate date) {
        return date != null && !date.isAfter(LocalDate.now());
    }

    /**
     * Validate date is not in the past
     * @param date Date to validate
     * @return true if date is today or in future
     */
    public static boolean isValidFutureDate(LocalDate date) {
        return date != null && !date.isBefore(LocalDate.now());
    }

    /**
     * Validate numeric string
     * @param value String value to validate
     * @return true if string is numeric
     */
    public static boolean isNumeric(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        return value.matches("^-?\\d+(\\.\\d+)?$");
    }

    /**
     * Validate string is not empty or null
     * @param value String to validate
     * @return true if string has content
     */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validate string length
     * @param value String to validate
     * @param minLength Minimum length
     * @param maxLength Maximum length
     * @return true if string length is within range
     */
    public static boolean isValidLength(String value, int minLength, int maxLength) {
        if (value == null) {
            return false;
        }
        int length = value.length();
        return length >= minLength && length <= maxLength;
    }

    /**
     * Sanitize string input (basic SQL injection prevention)
     * @param input User input string
     * @return Sanitized string
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        // Remove potentially harmful characters
        return input.replaceAll("[;'\"\\\\]", "").trim();
    }

    /**
     * Validate URL format
     * @param url URL to validate
     * @return true if URL is valid
     */
    public static boolean isValidURL(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        return url.matches("^https?://[\\w.-]+\\.[a-zA-Z]{2,}(/.*)?$");
    }

    /**
     * Calculate BMI
     * @param weight Weight in kg
     * @param height Height in cm
     * @return BMI value rounded to 2 decimal places
     */
    public static double calculateBMI(double weight, double height) {
        if (height <= 0 || weight <= 0) {
            return 0;
        }
        double heightInMeters = height / 100.0;
        return Math.round((weight / (heightInMeters * heightInMeters)) * 100.0) / 100.0;
    }

    /**
     * Get BMI category
     * @param bmi Body Mass Index value
     * @return BMI category as string
     */
    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal weight";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}
