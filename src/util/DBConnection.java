package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Connection Manager
 * Handles all database connectivity for the FitLife application
 * Uses singleton pattern to manage single database connection
 */
public class DBConnection {

    // Database Configuration
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/fitlife_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";
    
    // Connection pool (in production, use HikariCP or C3P0)
    private static Connection connection = null;

    /**
     * Static block to load JDBC driver
     */
    static {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("[DB] MySQL JDBC Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.err.println("[DB ERROR] Failed to load MySQL JDBC driver: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Get database connection (Singleton pattern)
     * @return Database connection object
     * @throws SQLException If connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("[DB] Connected to ftlife_db successfully");
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Connection failed: " + e.getMessage());
            throw e;
        }
        return connection;
    }

    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Connection closed successfully");
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Error closing connection: " + e.getMessage());
        }
    }

    /**
     * Test database connectivity
     * @return true if connection successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection testConn = getConnection();
            if (testConn != null && !testConn.isClosed()) {
                System.out.println("[DB] Connection test PASSED");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Connection test FAILED: " + e.getMessage());
        }
        return false;
    }
}
