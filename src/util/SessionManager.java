package util;

import model.User;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Session Manager
 * Handles user session management including login/logout and timeout
 */
public class SessionManager {

    private static SessionManager instance;
    private User currentUser;
    private String sessionToken;
    private LocalDateTime loginTime;
    private LocalDateTime lastActivityTime;
    private boolean isActive;

    /**
     * Private constructor for singleton pattern
     */
    private SessionManager() {
        this.isActive = false;
    }

    /**
     * Get singleton instance
     * @return SessionManager instance
     */
    public static synchronized SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    /**
     * Initialize new user session
     * @param user User object
     */
    public void startSession(User user) {
        if (user != null) {
            this.currentUser = user;
            this.sessionToken = PasswordHasher.generateSessionToken();
            this.loginTime = LocalDateTime.now();
            this.lastActivityTime = LocalDateTime.now();
            this.isActive = true;
            System.out.println("[SESSION] New session started for user: " + user.getUsername());
        }
    }

    /**
     * End current user session
     */
    public void endSession() {
        if (isActive) {
            System.out.println("[SESSION] Session ended for user: " + (currentUser != null ? currentUser.getUsername() : "Unknown"));
            this.currentUser = null;
            this.sessionToken = null;
            this.loginTime = null;
            this.lastActivityTime = null;
            this.isActive = false;
        }
    }

    /**
     * Update last activity time (called on every user action)
     */
    public void updateActivity() {
        if (isActive) {
            this.lastActivityTime = LocalDateTime.now();
        }
    }

    /**
     * Check if session is valid and not timed out
     * @return true if session is active and within timeout
     */
    public boolean isSessionValid() {
        if (!isActive || currentUser == null) {
            return false;
        }

        // Check if session has timed out
        long minutesSinceActivity = ChronoUnit.MINUTES.between(lastActivityTime, LocalDateTime.now());
        if (minutesSinceActivity > Constants.SESSION_TIMEOUT_MINUTES) {
            System.out.println("[SESSION] Session timeout for user: " + currentUser.getUsername());
            endSession();
            return false;
        }

        return true;
    }

    /**
     * Get current logged-in user
     * @return User object or null if no user is logged in
     */
    public User getCurrentUser() {
        if (isSessionValid()) {
            updateActivity();
            return currentUser;
        }
        return null;
    }

    /**
     * Get current session token
     * @return Session token
     */
    public String getSessionToken() {
        return sessionToken;
    }

    /**
     * Get login time
     * @return Login timestamp
     */
    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    /**
     * Get last activity time
     * @return Last activity timestamp
     */
    public LocalDateTime getLastActivityTime() {
        return lastActivityTime;
    }

    /**
     * Get session duration in minutes
     * @return Duration in minutes
     */
    public long getSessionDurationMinutes() {
        if (loginTime == null) {
            return 0;
        }
        return ChronoUnit.MINUTES.between(loginTime, LocalDateTime.now());
    }

    /**
     * Check if user is admin
     * @return true if current user is admin
     */
    public boolean isAdmin() {
        User user = getCurrentUser();
        return user != null && Constants.ROLE_ADMIN.equals(user.getRole());
    }

    /**
     * Check if user is regular user
     * @return true if current user is regular user
     */
    public boolean isRegularUser() {
        User user = getCurrentUser();
        return user != null && Constants.ROLE_USER.equals(user.getRole());
    }

    /**
     * Get time remaining until session timeout
     * @return Remaining time in minutes
     */
    public long getTimeRemainingMinutes() {
        if (!isActive) {
            return 0;
        }
        long minutesSinceActivity = ChronoUnit.MINUTES.between(lastActivityTime, LocalDateTime.now());
        long remaining = Constants.SESSION_TIMEOUT_MINUTES - minutesSinceActivity;
        return Math.max(0, remaining);
    }

    /**
     * Reset session activity timer
     */
    public void resetActivityTimer() {
        updateActivity();
    }

    /**
     * Get session summary information
     * @return Session info as string
     */
    public String getSessionInfo() {
        if (!isActive) {
            return "No active session";
        }
        StringBuilder info = new StringBuilder();
        info.append("User: ").append(currentUser.getUsername()).append("\n");
        info.append("Role: ").append(currentUser.getRole()).append("\n");
        info.append("Login Time: ").append(loginTime).append("\n");
        info.append("Duration: ").append(getSessionDurationMinutes()).append(" minutes\n");
        info.append("Time Remaining: ").append(getTimeRemainingMinutes()).append(" minutes");
        return info.toString();
    }
}
