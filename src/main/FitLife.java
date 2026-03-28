package main;

import util.DBConnection;
import view.LoginFrame;

import javax.swing.*;

/**
 * FitLife Application - Main Entry Point
 * Diet & Fitness Management System
 * 
 * A professional Java Swing application for tracking diet and fitness goals
 * with user authentication, progress tracking, and comprehensive reporting.
 */
public class FitLife {

    public static void main(String[] args) {
        // Initialize Swing on EDT (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            try {
                // Test database connection
                System.out.println("========================================");
                System.out.println("FitLife Application Starting...");
                System.out.println("========================================");

                if (!DBConnection.testConnection()) {
                    System.err.println("[CRITICAL] Database connection failed!");
                    showConnectionError();
                    return;
                }

                // Set Swing look and feel (modern)
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.out.println("[INFO] Using default look and feel");
                }

                // Launch login frame
                System.out.println("[APP] Launching FitLife Application");
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);

                System.out.println("[APP] Application started successfully");
                System.out.println("========================================\n");

            } catch (Exception e) {
                System.err.println("[CRITICAL ERROR] " + e.getMessage());
                e.printStackTrace();
                showStartupError(e);
            }
        });
    }

    /**
     * Show database connection error dialog
     */
    private static void showConnectionError() {
        JOptionPane.showMessageDialog(
                null,
                "Failed to connect to database.\n\n" +
                "Please ensure:\n" +
                "1. MySQL server is running\n" +
                "2. Database 'fitlife_db' exists\n" +
                "3. Connection credentials are correct in DBConnection.java\n\n" +
                "Error: Check console for details.",
                "Database Connection Error",
                JOptionPane.ERROR_MESSAGE
        );
        System.exit(1);
    }

    /**
     * Show startup error dialog
     */
    private static void showStartupError(Exception e) {
        JOptionPane.showMessageDialog(
                null,
                "An error occurred while starting the application:\n\n" + e.getMessage(),
                "Startup Error",
                JOptionPane.ERROR_MESSAGE
        );
        System.exit(1);
    }
}
