package dao;



import java.sql.*;
//import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.DietPlan;
import util.DBConnection;

/**
 * Diet Plan Data Access Object (DAO)
 * Handles database operations for DietPlan entity
 */
public class DietPlanDAO {

    /**
     * Create a new diet plan
     * @param dietPlan DietPlan object
     * @return Diet plan ID if successful, -1 otherwise
     */
    public int createDietPlan(DietPlan dietPlan) {
        String sql = "INSERT INTO diet_plans (user_id, plan_name, description, diet_type, " +
                "daily_calorie_target, daily_protein_g, daily_carbs_g, daily_fats_g, " +
                "water_intake_ml, start_date, end_date, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, dietPlan.getUserId());
            pstmt.setString(2, dietPlan.getPlanName());
            pstmt.setString(3, dietPlan.getDescription());
            pstmt.setString(4, dietPlan.getDietType());
            pstmt.setInt(5, dietPlan.getDailyCalorieTarget());
            pstmt.setDouble(6, dietPlan.getDailyProteinG());
            pstmt.setDouble(7, dietPlan.getDailyCarbsG());
            pstmt.setDouble(8, dietPlan.getDailyFatsG());
            pstmt.setInt(9, dietPlan.getWaterIntakeMl());
            pstmt.setDate(10, Date.valueOf(dietPlan.getStartDate()));
            pstmt.setDate(11, dietPlan.getEndDate() != null ? Date.valueOf(dietPlan.getEndDate()) : null);
            pstmt.setString(12, dietPlan.getStatus());

            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();

            if (rs.next()) {
                int planId = rs.getInt(1);
                System.out.println("[DAO] Diet plan created with ID: " + planId);
                return planId;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to create diet plan: " + e.getMessage());
        }
        return -1;
    }

    /**
     * Get diet plan by ID
     * @param planId Plan ID
     * @return DietPlan object or null if not found
     */
    public DietPlan getDietPlanById(int planId) {
        String sql = "SELECT * FROM diet_plans WHERE plan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, planId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToDietPlan(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve diet plan: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all diet plans for a user
     * @param userId User ID
     * @return List of diet plans
     */
    public List<DietPlan> getDietPlansByUserId(int userId) {
        List<DietPlan> plans = new ArrayList<>();
        String sql = "SELECT * FROM diet_plans WHERE user_id = ? ORDER BY created_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                plans.add(mapResultSetToDietPlan(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve diet plans: " + e.getMessage());
        }
        return plans;
    }

    /**
     * Get active diet plan for a user
     * @param userId User ID
     * @return Active DietPlan or null if none exists
     */
    public DietPlan getActiveDietPlan(int userId) {
        String sql = "SELECT * FROM diet_plans WHERE user_id = ? AND status = 'Active' LIMIT 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToDietPlan(rs);
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve active diet plan: " + e.getMessage());
        }
        return null;
    }

    /**
     * Update diet plan
     * @param dietPlan DietPlan object with updated values
     * @return true if update successful
     */
    public boolean updateDietPlan(DietPlan dietPlan) {
        String sql = "UPDATE diet_plans SET plan_name = ?, description = ?, diet_type = ?, " +
                "daily_calorie_target = ?, daily_protein_g = ?, daily_carbs_g = ?, " +
                "daily_fats_g = ?, water_intake_ml = ?, status = ?, end_date = ? " +
                "WHERE plan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, dietPlan.getPlanName());
            pstmt.setString(2, dietPlan.getDescription());
            pstmt.setString(3, dietPlan.getDietType());
            pstmt.setInt(4, dietPlan.getDailyCalorieTarget());
            pstmt.setDouble(5, dietPlan.getDailyProteinG());
            pstmt.setDouble(6, dietPlan.getDailyCarbsG());
            pstmt.setDouble(7, dietPlan.getDailyFatsG());
            pstmt.setInt(8, dietPlan.getWaterIntakeMl());
            pstmt.setString(9, dietPlan.getStatus());
            pstmt.setDate(10, dietPlan.getEndDate() != null ? Date.valueOf(dietPlan.getEndDate()) : null);
            pstmt.setInt(11, dietPlan.getPlanId());

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("[DAO] Diet plan updated: " + dietPlan.getPlanName());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to update diet plan: " + e.getMessage());
        }
        return false;
    }

    /**
     * Delete diet plan
     * @param planId Plan ID
     * @return true if deletion successful
     */
    public boolean deleteDietPlan(int planId) {
        String sql = "DELETE FROM diet_plans WHERE plan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, planId);
            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("[DAO] Diet plan deleted: " + planId);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to delete diet plan: " + e.getMessage());
        }
        return false;
    }

    /**
     * Change diet plan status
     * @param planId Plan ID
     * @param newStatus New status
     * @return true if update successful
     */
    public boolean updateDietPlanStatus(int planId, String newStatus) {
        String sql = "UPDATE diet_plans SET status = ? WHERE plan_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newStatus);
            pstmt.setInt(2, planId);

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to update diet plan status: " + e.getMessage());
        }
        return false;
    }

    /**
     * Get diet plans by type
     * @param userId User ID
     * @param dietType Diet type
     * @return List of diet plans matching the type
     */
    public List<DietPlan> getDietPlansByType(int userId, String dietType) {
        List<DietPlan> plans = new ArrayList<>();
        String sql = "SELECT * FROM diet_plans WHERE user_id = ? AND diet_type = ? ORDER BY created_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setString(2, dietType);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                plans.add(mapResultSetToDietPlan(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO ERROR] Failed to retrieve diet plans by type: " + e.getMessage());
        }
        return plans;
    }

    /**
     * Map ResultSet to DietPlan object
     * @param rs ResultSet from database query
     * @return DietPlan object
     * @throws SQLException
     */
    private DietPlan mapResultSetToDietPlan(ResultSet rs) throws SQLException {
        DietPlan plan = new DietPlan();
        plan.setPlanId(rs.getInt("plan_id"));
        plan.setUserId(rs.getInt("user_id"));
        plan.setPlanName(rs.getString("plan_name"));
        plan.setDescription(rs.getString("description"));
        plan.setDietType(rs.getString("diet_type"));
        plan.setDailyCalorieTarget(rs.getInt("daily_calorie_target"));
        plan.setDailyProteinG(rs.getDouble("daily_protein_g"));
        plan.setDailyCarbsG(rs.getDouble("daily_carbs_g"));
        plan.setDailyFatsG(rs.getDouble("daily_fats_g"));
        plan.setWaterIntakeMl(rs.getInt("water_intake_ml"));
        plan.setActive(rs.getBoolean("is_active"));

        Date startDate = rs.getDate("start_date");
        if (startDate != null) {
            plan.setStartDate(startDate.toLocalDate());
        }

        Date endDate = rs.getDate("end_date");
        if (endDate != null) {
            plan.setEndDate(endDate.toLocalDate());
        }

        Timestamp createdTimestamp = rs.getTimestamp("created_date");
        if (createdTimestamp != null) {
            plan.setCreatedDate(createdTimestamp.toLocalDateTime());
        }

        plan.setStatus(rs.getString("status"));
        return plan;
    }
}
