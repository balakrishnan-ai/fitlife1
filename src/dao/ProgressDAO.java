package dao;

import model.Progress;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Progress Data Access Object (DAO)
 * Handles database operations for Progress entity (daily tracking)
 */
public class ProgressDAO {

    /**
     * Log user progress for a specific date
     * @param progress Progress object
     * @return Progress ID if successful, -1 otherwise
     */
    public int logProgress(Progress progress) {
        String sql = "INSERT INTO progress (user_id, progress_date, weight_kg, bmi, " +
                "workout_plan_id, workout_completed, workout_duration_actual_min, " +
                "calories_burned_actual, diet_plan_id, calories_consumed, " +
                "protein_consumed_g, carbs_consumed_g, fats_consumed_g, " +
                "water_intake_actual_ml, meals_logged, sleep_hours, energy_level, " +
                "mood, notes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE weight_kg = ?, bmi = ?, workout_plan_id = ?, " +
                "workout_completed = ?, workout_duration_actual_min = ?, calories_burned_actual = ?, " +
                "diet_plan_id = ?, calories_consumed = ?, protein_consumed_g = ?, " +
                "carbs_consumed_g = ?, fats_consumed_g = ?, water_intake_actual_ml = ?, " +
                "meals_logged = ?, sleep_hours = ?, energy_level = ?, mood = ?, notes = ?, " +
                "updated_at = CURRENT_TIMESTAMP";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Insert values
            pstmt.setInt(1, progress.getUserId());
            pstmt.setDate(2, Date.valueOf(progress.getProgressDate()));
            pstmt.setDouble(3, progress.getWeightKg());
            pstmt.setDouble(4, progress.getBmi());
            pstmt.setObject(5, progress.getWorkoutPlanId());
            pstmt.setBoolean(6, progress.isWorkoutCompleted());
            pstmt.setObject(7, progress.getWorkoutDurationActualMin());
            pstmt.setObject(8, progress.getCaloriesBurnedActual());
            pstmt.setObject(9, progress.getDietPlanId());
            pstmt.setObject(10, progress.getCaloriesConsumed());
            pstmt.setDouble(11, progress.getProteinConsumedG());
            pstmt.setDouble(12, progress.getCarbsConsumedG());
            pstmt.setDouble(13, progress.getFatsConsumedG());
            pstmt.setObject(14, progress.getWaterIntakeActualMl());
            pstmt.setObject(15, progress.getMealsLogged());
            pstmt.setDouble(16, progress.getSleepHours());
            pstmt.setString(17, progress.getEnergyLevel());
            pstmt.setString(18, progress.getMood());
            pstmt.setString(19, progress.getNotes());

            // Update values
            pstmt.setDouble(20, progress.getWeightKg());
            pstmt.setDouble(21, progress.getBmi());
            pstmt.setObject(22, progress.getWorkoutPlanId());
            pstmt.setBoolean(23, progress.isWorkoutCompleted());
            pstmt.setObject(24, progress.getWorkoutDurationActualMin());
            pstmt.setObject(25, progress.getCaloriesBurnedActual());
            pstmt.setObject(26, progress.getDietPlanId());
            pstmt.setObject(27, progress.getCaloriesConsumed());
            pstmt.setDouble(28, progress.getProteinConsumedG());
            pstmt.setDouble(29, progress.getCarbsConsumedG());
            pstmt.setDouble(30, progress.getFatsConsumedG());
            pstmt.setObject(31, progress.getWaterIntakeActualMl());
            pstmt.setObject(32, progress.getMealsLogged());
            pstmt.setDouble(33, progress.getSleepHours());
            pstmt.setString(34, progress.getEnergyLevel());
            pstmt.setString(35, progress.getMood());
            pstmt.setString(36, progress.getNotes());

            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();

            if (rs.next()) {
                int progressId = rs.getInt(1);
                System.out.println("[DAO] Progress logged for date: " + progress.getProgressDate());
                return progressId;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to log progress: " + e.getMessage());
        }
        return -1;
    }

    /**
     * Get progress for a specific date
     * @param userId User ID
     * @param date Progress date
     * @return Progress object or null if not found
     */
    public Progress getProgressByDate(int userId, LocalDate date) {
        String sql = "SELECT * FROM progress WHERE user_id = ? AND progress_date = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setDate(2, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToProgress(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve progress: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all progress records for a user
     * @param userId User ID
     * @return List of progress records
     */
    public List<Progress> getProgressByUserId(int userId) {
        List<Progress> progressList = new ArrayList<>();
        String sql = "SELECT * FROM progress WHERE user_id = ? ORDER BY progress_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                progressList.add(mapResultSetToProgress(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve progress records: " + e.getMessage());
        }
        return progressList;
    }

    /**
     * Get progress for a date range
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @return List of progress records within date range
     */
    public List<Progress> getProgressDateRange(int userId, LocalDate startDate, LocalDate endDate) {
        List<Progress> progressList = new ArrayList<>();
        String sql = "SELECT * FROM progress WHERE user_id = ? AND progress_date BETWEEN ? AND ? " +
                "ORDER BY progress_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setDate(2, Date.valueOf(startDate));
            pstmt.setDate(3, Date.valueOf(endDate));
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                progressList.add(mapResultSetToProgress(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve progress for date range: " + e.getMessage());
        }
        return progressList;
    }

    /**
     * Get recent progress (last N days)
     * @param userId User ID
     * @param days Number of days to retrieve
     * @return List of recent progress records
     */
    public List<Progress> getRecentProgress(int userId, int days) {
        List<Progress> progressList = new ArrayList<>();
        String sql = "SELECT * FROM progress WHERE user_id = ? AND progress_date >= DATE_SUB(CURDATE(), INTERVAL ? DAY) " +
                "ORDER BY progress_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setInt(2, days);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                progressList.add(mapResultSetToProgress(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve recent progress: " + e.getMessage());
        }
        return progressList;
    }

    /**
     * Get average weight for a date range
     * @param userId User ID
     * @param days Number of days
     * @return Average weight
     */
    public double getAverageWeight(int userId, int days) {
        String sql = "SELECT AVG(weight_kg) as avg_weight FROM progress " +
                "WHERE user_id = ? AND progress_date >= DATE_SUB(CURDATE(), INTERVAL ? DAY)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setInt(2, days);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("avg_weight");
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to calculate average weight: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Get total calories consumed for a date range
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @return Total calories
     */
    public long getTotalCaloriesConsumed(int userId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT COALESCE(SUM(calories_consumed), 0) as total FROM progress " +
                "WHERE user_id = ? AND progress_date BETWEEN ? AND ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setDate(2, Date.valueOf(startDate));
            pstmt.setDate(3, Date.valueOf(endDate));
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getLong("total");
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to get total calories: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Get total calories burned for a date range
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @return Total calories burned
     */
    public long getTotalCaloriesBurned(int userId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT COALESCE(SUM(calories_burned_actual), 0) as total FROM progress " +
                "WHERE user_id = ? AND progress_date BETWEEN ? AND ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setDate(2, Date.valueOf(startDate));
            pstmt.setDate(3, Date.valueOf(endDate));
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getLong("total");
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to get total calories burned: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Delete progress record
     * @param progressId Progress ID
     * @return true if deletion successful
     */
    public boolean deleteProgress(int progressId) {
        String sql = "DELETE FROM progress WHERE progress_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, progressId);
            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("[DAO] Progress record deleted: " + progressId);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to delete progress: " + e.getMessage());
        }
        return false;
    }

    /**
     * Map ResultSet to Progress object
     * @param rs ResultSet from database query
     * @return Progress object
     * @throws SQLException
     */
    private Progress mapResultSetToProgress(ResultSet rs) throws SQLException {
        Progress progress = new Progress();
        progress.setProgressId(rs.getInt("progress_id"));
        progress.setUserId(rs.getInt("user_id"));

        Date progressDate = rs.getDate("progress_date");
        if (progressDate != null) {
            progress.setProgressDate(progressDate.toLocalDate());
        }

        progress.setWeightKg(rs.getDouble("weight_kg"));
        progress.setBmi(rs.getDouble("bmi"));
        progress.setWorkoutPlanId((Integer) rs.getObject("workout_plan_id"));
        progress.setWorkoutCompleted(rs.getBoolean("workout_completed"));
        progress.setWorkoutDurationActualMin((Integer) rs.getObject("workout_duration_actual_min"));
        progress.setCaloriesBurnedActual((Integer) rs.getObject("calories_burned_actual"));
        progress.setDietPlanId((Integer) rs.getObject("diet_plan_id"));
        progress.setCaloriesConsumed((Integer) rs.getObject("calories_consumed"));
        progress.setProteinConsumedG(rs.getDouble("protein_consumed_g"));
        progress.setCarbsConsumedG(rs.getDouble("carbs_consumed_g"));
        progress.setFatsConsumedG(rs.getDouble("fats_consumed_g"));
        progress.setWaterIntakeActualMl((Integer) rs.getObject("water_intake_actual_ml"));
        progress.setMealsLogged((Integer) rs.getObject("meals_logged"));
        progress.setSleepHours(rs.getDouble("sleep_hours"));
        progress.setEnergyLevel(rs.getString("energy_level"));
        progress.setMood(rs.getString("mood"));
        progress.setNotes(rs.getString("notes"));

        Timestamp createdTimestamp = rs.getTimestamp("created_at");
        if (createdTimestamp != null) {
            progress.setCreatedAt(createdTimestamp.toLocalDateTime());
        }

        Timestamp updatedTimestamp = rs.getTimestamp("updated_at");
        if (updatedTimestamp != null) {
            progress.setUpdatedAt(updatedTimestamp.toLocalDateTime());
        }

        return progress;
    }
}
