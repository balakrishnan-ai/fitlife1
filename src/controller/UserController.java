package controller;

import dao.UserDAO;
import model.User;
import util.Constants;
import util.SessionManager;
import util.ValidationUtils;

/**
 * User Controller
 * Handles user authentication, registration, and profile management
 * Business logic layer between UI and DAO
 */
public class UserController {

    private UserDAO userDAO;
    private SessionManager sessionManager;

    public UserController() {
        this.userDAO = new UserDAO();
        this.sessionManager = SessionManager.getInstance();
    }

    /**
     * Register a new user
     * @param username Username
     * @param email Email address
     * @param password Plain text password
     * @param fullName Full name
     * @param age Age
     * @param gender Gender
     * @param heightCm Height in cm
     * @param currentWeight Current weight in kg
     * @param targetWeight Target weight in kg
     * @param activityLevel Activity level
     * @return Result message
     */
    public String registerUser(String username, String email, String password, String fullName,
                               int age, String gender, double heightCm, double currentWeight,
                               double targetWeight, String activityLevel) {

        // Validation
        if (!ValidationUtils.isValidUsername(username)) {
            return "Invalid username format (3-20 characters, alphanumeric and underscore only)";
        }
        if (!ValidationUtils.isValidEmail(email)) {
            return "Invalid email format";
        }
        if (!ValidationUtils.isValidPassword(password)) {
            return "Password must be at least 6 characters with uppercase, lowercase, and digit";
        }
        if (!ValidationUtils.isValidName(fullName)) {
            return "Invalid full name format";
        }
        if (!ValidationUtils.isValidAge(age)) {
            return "Age must be between 13 and 150";
        }
        if (!ValidationUtils.isValidHeight(heightCm)) {
            return "Height must be between 100 and 250 cm";
        }
        if (!ValidationUtils.isValidWeight(currentWeight) || !ValidationUtils.isValidWeight(targetWeight)) {
            return "Weight must be between 20 and 500 kg";
        }

        // Check if user already exists
        if (userDAO.usernameExists(username)) {
            return "Username already exists";
        }
        if (userDAO.emailExists(email)) {
            return "Email already exists";
        }

        // Create user object
        User user = new User(username, email, password, fullName, age, gender, heightCm,
                currentWeight, targetWeight, Constants.ROLE_USER, activityLevel);

        // Register user
        if (userDAO.registerUser(user)) {
            return "Registration successful!";
        } else {
            return "Registration failed. Please try again.";
        }
    }

    /**
     * Authenticate user login
     * @param username Username
     * @param password Plain text password
     * @return Login message
     */
    public String login(String username, String password) {
        // Validate inputs
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return "Username and password are required";
        }

        // Authenticate user
        User user = userDAO.authenticateUser(username, password);

        if (user != null) {
            // Start session
            sessionManager.startSession(user);
            return Constants.MSG_LOGIN_SUCCESS;
        } else {
            return Constants.MSG_LOGIN_FAILED;
        }
    }

    /**
     * Logout current user
     * @return Logout message
     */
    public String logout() {
        sessionManager.endSession();
        return Constants.MSG_LOGOUT_SUCCESS;
    }

    /**
     * Get current logged-in user
     * @return Current User or null
     */
    public User getCurrentUser() {
        return sessionManager.getCurrentUser();
    }

    /**
     * Update user profile
     * @param user User object with updated values
     * @return Update message
     */
    public String updateProfile(User user) {
        if (user == null || user.getUserId() <= 0) {
            return "Invalid user";
        }

        if (userDAO.updateUserProfile(user)) {
            return Constants.MSG_SAVE_SUCCESS;
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Change password
     * @param userId User ID
     * @param currentPassword Current password for verification
     * @param newPassword New password
     * @return Change result message
     */
    public String changePassword(int userId, String currentPassword, String newPassword) {
        // Get user
        User user = userDAO.getUserById(userId);
        if (user == null) {
            return "User not found";
        }

        // Verify current password
        User authUser = userDAO.authenticateUser(user.getUsername(), currentPassword);
        if (authUser == null) {
            return "Current password is incorrect";
        }

        // Validate new password
        if (!ValidationUtils.isValidPassword(newPassword)) {
            return "Invalid password format";
        }

        // Update password
        if (userDAO.changePassword(userId, newPassword)) {
            return "Password changed successfully";
        } else {
            return "Failed to change password";
        }
    }

    /**
     * Update user weight
     * @param userId User ID
     * @param newWeight New weight in kg
     * @return Update message
     */
    public String updateWeight(int userId, double newWeight) {
        if (!ValidationUtils.isValidWeight(newWeight)) {
            return "Invalid weight value";
        }

        if (userDAO.updateCurrentWeight(userId, newWeight)) {
            return "Weight updated successfully";
        } else {
            return "Failed to update weight";
        }
    }

    /**
     * Get user by ID
     * @param userId User ID
     * @return User object or null
     */
    public User getUserById(int userId) {
        return userDAO.getUserById(userId);
    }

    /**
     * Check if user is logged in
     * @return true if user is logged in
     */
    public boolean isLoggedIn() {
        return sessionManager.isSessionValid();
    }

    /**
     * Check if current user is admin
     * @return true if current user is admin
     */
    public boolean isAdmin() {
        return sessionManager.isAdmin();
    }

    /**
     * Calculate BMI for a user
     * @param weightKg Weight in kg
     * @param heightCm Height in cm
     * @return BMI value
     */
    public double calculateBMI(double weightKg, double heightCm) {
        return ValidationUtils.calculateBMI(weightKg, heightCm);
    }

    /**
     * Get BMI category
     * @param bmi BMI value
     * @return Category string
     */
    public String getBMICategory(double bmi) {
        return ValidationUtils.getBMICategory(bmi);
    }
}
