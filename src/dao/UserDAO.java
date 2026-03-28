package dao;

import model.User;
import util.DBConnection;
import util.PasswordHasher;

import java.sql.*;
//import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * User Data Access Object (DAO)
 * Handles all database operations for User entity
 * Uses PreparedStatement to prevent SQL injection
 */
public class UserDAO {

    /**
     * Register a new user
     * @param user User object with registration details
     * @return true if registration successful, false otherwise
     */
    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (username, email, password_hash, full_name, age, gender, " +
                "height_cm, current_weight_kg, target_weight_kg, role, activity_level) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Hash password before saving
            String hashedPassword = PasswordHasher.hashPassword(user.getPasswordHash());

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, hashedPassword);
            pstmt.setString(4, user.getFullName());
            pstmt.setInt(5, user.getAge());
            pstmt.setString(6, user.getGender());
            pstmt.setDouble(7, user.getHeightCm());
            pstmt.setDouble(8, user.getCurrentWeightKg());
            pstmt.setDouble(9, user.getTargetWeightKg());
            pstmt.setString(10, user.getRole());
            pstmt.setString(11, user.getActivityLevel());

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("[DAO] User registered successfully: " + user.getUsername());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] User registration failed: " + e.getMessage());
        }
        return false;
    }

    /**
     * Authenticate user with username and password
     * @param username Username
     * @param password Plain text password
     * @return User object if authentication successful, null otherwise
     */
    public User authenticateUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND is_active = TRUE";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedHash = rs.getString("password_hash");
                // Verify password
                if (PasswordHasher.verifyPassword(password, storedHash)) {
                    User user = mapResultSetToUser(rs);
                    // Update last login time
                    updateLastLogin(user.getUserId());
                    System.out.println("[DAO] User authenticated successfully: " + username);
                    return user;
                }
            }
            System.out.println("[DAO] Authentication failed for user: " + username);
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Authentication error: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get user by user ID
     * @param userId User ID
     * @return User object or null if not found
     */
    public User getUserById(int userId) {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve user: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get user by username
     * @param username Username
     * @return User object or null if not found
     */
    public User getUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve user by username: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get user by email
     * @param email Email address
     * @return User object or null if not found
     */
    public User getUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve user by email: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all users (Admin function)
     * @return List of all users
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve all users: " + e.getMessage());
        }
        return users;
    }

    /**
     * Update user profile
     * @param user User object with updated information
     * @return true if update successful, false otherwise
     */
    public boolean updateUserProfile(User user) {
        String sql = "UPDATE users SET full_name = ?, age = ?, gender = ?, height_cm = ?, " +
                "current_weight_kg = ?, target_weight_kg = ?, activity_level = ?, " +
                "health_goals = ?, medical_conditions = ?, updated_at = CURRENT_TIMESTAMP " +
                "WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getFullName());
            pstmt.setInt(2, user.getAge());
            pstmt.setString(3, user.getGender());
            pstmt.setDouble(4, user.getHeightCm());
            pstmt.setDouble(5, user.getCurrentWeightKg());
            pstmt.setDouble(6, user.getTargetWeightKg());
            pstmt.setString(7, user.getActivityLevel());
            pstmt.setString(8, user.getHealthGoals());
            pstmt.setString(9, user.getMedicalConditions());
            pstmt.setInt(10, user.getUserId());

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("[DAO] User profile updated: " + user.getUsername());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to update user profile: " + e.getMessage());
        }
        return false;
    }

    /**
     * Change user password
     * @param userId User ID
     * @param newPassword New plain text password
     * @return true if password changed successfully
     */
    public boolean changePassword(int userId, String newPassword) {
        String sql = "UPDATE users SET password_hash = ?, updated_at = CURRENT_TIMESTAMP WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String hashedPassword = PasswordHasher.hashPassword(newPassword);
            pstmt.setString(1, hashedPassword);
            pstmt.setInt(2, userId);

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("[DAO] Password changed for user ID: " + userId);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to change password: " + e.getMessage());
        }
        return false;
    }

    /**
     * Update user's current weight
     * @param userId User ID
     * @param newWeight New weight in kg
     * @return true if update successful
     */
    public boolean updateCurrentWeight(int userId, double newWeight) {
        String sql = "UPDATE users SET current_weight_kg = ?, updated_at = CURRENT_TIMESTAMP WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newWeight);
            pstmt.setInt(2, userId);

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to update weight: " + e.getMessage());
        }
        return false;
    }

    /**
     * Check if username already exists
     * @param username Username to check
     * @return true if username exists
     */
    public boolean usernameExists(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to check username: " + e.getMessage());
        }
        return false;
    }

    /**
     * Check if email already exists
     * @param email Email to check
     * @return true if email exists
     */
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to check email: " + e.getMessage());
        }
        return false;
    }

    /**
     * Update last login time
     * @param userId User ID
     */
    private void updateLastLogin(int userId) {
        String sql = "UPDATE users SET last_login = CURRENT_TIMESTAMP WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to update last login: " + e.getMessage());
        }
    }

    /**
     * Deactivate user account
     * @param userId User ID
     * @return true if deactivation successful
     */
    public boolean deactivateUser(int userId) {
        String sql = "UPDATE users SET is_active = FALSE WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to deactivate user: " + e.getMessage());
        }
        return false;
    }

    /**
     * Map ResultSet to User object
     * @param rs ResultSet from database query
     * @return User object
     * @throws SQLException
     */
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setFullName(rs.getString("full_name"));
        user.setAge(rs.getInt("age"));
        user.setGender(rs.getString("gender"));
        user.setHeightCm(rs.getDouble("height_cm"));
        user.setCurrentWeightKg(rs.getDouble("current_weight_kg"));
        user.setTargetWeightKg(rs.getDouble("target_weight_kg"));
        user.setRole(rs.getString("role"));
        user.setActivityLevel(rs.getString("activity_level"));
        user.setHealthGoals(rs.getString("health_goals"));
        user.setMedicalConditions(rs.getString("medical_conditions"));
        user.setActive(rs.getBoolean("is_active"));

        Timestamp createdTimestamp = rs.getTimestamp("created_at");
        if (createdTimestamp != null) {
            user.setCreatedAt(createdTimestamp.toLocalDateTime());
        }

        Timestamp updatedTimestamp = rs.getTimestamp("updated_at");
        if (updatedTimestamp != null) {
            user.setUpdatedAt(updatedTimestamp.toLocalDateTime());
        }

        Timestamp lastLoginTimestamp = rs.getTimestamp("last_login");
        if (lastLoginTimestamp != null) {
            user.setLastLogin(lastLoginTimestamp.toLocalDateTime());
        }

        return user;
    }
}
