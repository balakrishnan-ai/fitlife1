package dao;

import model.Workout;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Workout Data Access Object (DAO)
 * Handles database operations for Workout entity
 */
public class WorkoutDAO {

    /**
     * Create a new workout plan
     * @param workout Workout object
     * @return Workout ID if successful, -1 otherwise
     */
    public int createWorkout(Workout workout) {
        String sql = "INSERT INTO workouts (user_id, plan_name, description, workout_type, " +
                "difficulty_level, duration_minutes, calories_burned, frequency_per_week, " +
                "muscle_groups_targeted, equipment_needed, start_date, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, workout.getUserId());
            pstmt.setString(2, workout.getPlanName());
            pstmt.setString(3, workout.getDescription());
            pstmt.setString(4, workout.getWorkoutType());
            pstmt.setString(5, workout.getDifficultyLevel());
            pstmt.setInt(6, workout.getDurationMinutes());
            pstmt.setInt(7, workout.getCaloriesBurned());
            pstmt.setInt(8, workout.getFrequencyPerWeek());
            pstmt.setString(9, workout.getMuscleGroupsTargeted());
            pstmt.setString(10, workout.getEquipmentNeeded());
            pstmt.setDate(11, Date.valueOf(workout.getStartDate()));
            pstmt.setString(12, workout.getStatus());

            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();

            if (rs.next()) {
                int workoutId = rs.getInt(1);
                System.out.println("[DAO] Workout created with ID: " + workoutId);
                return workoutId;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to create workout: " + e.getMessage());
        }
        return -1;
    }

    /**
     * Get workout by ID
     * @param workoutId Workout ID
     * @return Workout object or null if not found
     */
    public Workout getWorkoutById(int workoutId) {
        String sql = "SELECT * FROM workouts WHERE workout_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, workoutId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToWorkout(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve workout: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all workouts for a user
     * @param userId User ID
     * @return List of workouts
     */
    public List<Workout> getWorkoutsByUserId(int userId) {
        List<Workout> workouts = new ArrayList<>();
        String sql = "SELECT * FROM workouts WHERE user_id = ? ORDER BY created_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                workouts.add(mapResultSetToWorkout(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve workouts: " + e.getMessage());
        }
        return workouts;
    }

    /**
     * Get active workout plan for a user
     * @param userId User ID
     * @return Active Workout or null if none exists
     */
    public Workout getActiveWorkout(int userId) {
        String sql = "SELECT * FROM workouts WHERE user_id = ? AND status = 'Active' LIMIT 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToWorkout(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve active workout: " + e.getMessage());
        }
        return null;
    }

    /**
     * Update workout plan
     * @param workout Workout object with updated values
     * @return true if update successful
     */
    public boolean updateWorkout(Workout workout) {
        String sql = "UPDATE workouts SET plan_name = ?, description = ?, workout_type = ?, " +
                "difficulty_level = ?, duration_minutes = ?, calories_burned = ?, " +
                "frequency_per_week = ?, muscle_groups_targeted = ?, equipment_needed = ?, " +
                "status = ?, end_date = ? WHERE workout_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, workout.getPlanName());
            pstmt.setString(2, workout.getDescription());
            pstmt.setString(3, workout.getWorkoutType());
            pstmt.setString(4, workout.getDifficultyLevel());
            pstmt.setInt(5, workout.getDurationMinutes());
            pstmt.setInt(6, workout.getCaloriesBurned());
            pstmt.setInt(7, workout.getFrequencyPerWeek());
            pstmt.setString(8, workout.getMuscleGroupsTargeted());
            pstmt.setString(9, workout.getEquipmentNeeded());
            pstmt.setString(10, workout.getStatus());
            pstmt.setDate(11, workout.getEndDate() != null ? Date.valueOf(workout.getEndDate()) : null);
            pstmt.setInt(12, workout.getWorkoutId());

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("[DAO] Workout updated: " + workout.getPlanName());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to update workout: " + e.getMessage());
        }
        return false;
    }

    /**
     * Delete workout plan
     * @param workoutId Workout ID
     * @return true if deletion successful
     */
    public boolean deleteWorkout(int workoutId) {
        String sql = "DELETE FROM workouts WHERE workout_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, workoutId);
            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("[DAO] Workout deleted: " + workoutId);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to delete workout: " + e.getMessage());
        }
        return false;
    }

    /**
     * Change workout status
     * @param workoutId Workout ID
     * @param newStatus New status
     * @return true if update successful
     */
    public boolean updateWorkoutStatus(int workoutId, String newStatus) {
        String sql = "UPDATE workouts SET status = ? WHERE workout_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newStatus);
            pstmt.setInt(2, workoutId);

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to update workout status: " + e.getMessage());
        }
        return false;
    }

    /**
     * Get workouts by type
     * @param userId User ID
     * @param workoutType Workout type
     * @return List of workouts matching the type
     */
    public List<Workout> getWorkoutsByType(int userId, String workoutType) {
        List<Workout> workouts = new ArrayList<>();
        String sql = "SELECT * FROM workouts WHERE user_id = ? AND workout_type = ? ORDER BY created_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setString(2, workoutType);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                workouts.add(mapResultSetToWorkout(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve workouts by type: " + e.getMessage());
        }
        return workouts;
    }

    /**
     * Map ResultSet to Workout object
     * @param rs ResultSet from database query
     * @return Workout object
     * @throws SQLException
     */
    private Workout mapResultSetToWorkout(ResultSet rs) throws SQLException {
        Workout workout = new Workout();
        workout.setWorkoutId(rs.getInt("workout_id"));
        workout.setUserId(rs.getInt("user_id"));
        workout.setPlanName(rs.getString("plan_name"));
        workout.setDescription(rs.getString("description"));
        workout.setWorkoutType(rs.getString("workout_type"));
        workout.setDifficultyLevel(rs.getString("difficulty_level"));
        workout.setDurationMinutes(rs.getInt("duration_minutes"));
        workout.setCaloriesBurned(rs.getInt("calories_burned"));
        workout.setFrequencyPerWeek(rs.getInt("frequency_per_week"));
        workout.setMuscleGroupsTargeted(rs.getString("muscle_groups_targeted"));
        workout.setEquipmentNeeded(rs.getString("equipment_needed"));
        workout.setActive(rs.getBoolean("is_active"));

        Date startDate = rs.getDate("start_date");
        if (startDate != null) {
            workout.setStartDate(startDate.toLocalDate());
        }

        Date endDate = rs.getDate("end_date");
        if (endDate != null) {
            workout.setEndDate(endDate.toLocalDate());
        }

        Timestamp createdTimestamp = rs.getTimestamp("created_date");
        if (createdTimestamp != null) {
            workout.setCreatedDate(createdTimestamp.toLocalDateTime());
        }

        workout.setStatus(rs.getString("status"));
        return workout;
    }
}
