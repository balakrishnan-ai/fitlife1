package controller;

import dao.DietPlanDAO;
import model.DietPlan;
import util.Constants;
import util.ValidationUtils;

import java.time.LocalDate;
import java.util.List;

/**
 * Diet Controller
 * Handles diet plan creation, management and tracking
 */
public class DietController {

    private DietPlanDAO dietPlanDAO;

    public DietController() {
        this.dietPlanDAO = new DietPlanDAO();
    }

    /**
     * Create a new diet plan
     * @param userId User ID
     * @param planName Plan name
     * @param dietType Diet type
     * @param dailyCalories Daily calorie target
     * @param protein Daily protein in grams
     * @param carbs Daily carbs in grams
     * @param fats Daily fats in grams
     * @return Result message
     */
    public String createDietPlan(int userId, String planName, String dietType, int dailyCalories,
                                 double protein, double carbs, double fats) {

        // Validation
        if (!ValidationUtils.isNotEmpty(planName)) {
            return "Plan name is required";
        }
        if (!ValidationUtils.isValidCalories(dailyCalories)) {
            return "Daily calories must be between 500 and 5000";
        }
        if (protein < 0 || carbs < 0 || fats < 0) {
            return "Macronutrients cannot be negative";
        }

        // Create diet plan
        DietPlan dietPlan = new DietPlan(planName, dietType, dailyCalories, protein, carbs, fats);
        dietPlan.setUserId(userId);
        dietPlan.setStartDate(LocalDate.now());

        int planId = dietPlanDAO.createDietPlan(dietPlan);
        if (planId > 0) {
            return "Diet plan created successfully";
        } else {
            return "Failed to create diet plan";
        }
    }

    /**
     * Get active diet plan for user
     * @param userId User ID
     * @return Active DietPlan or null
     */
    public DietPlan getActiveDietPlan(int userId) {
        return dietPlanDAO.getActiveDietPlan(userId);
    }

    /**
     * Get all diet plans for user
     * @param userId User ID
     * @return List of diet plans
     */
    public List<DietPlan> getUserDietPlans(int userId) {
        return dietPlanDAO.getDietPlansByUserId(userId);
    }

    /**
     * Update diet plan
     * @param dietPlan DietPlan object with updated values
     * @return Update result message
     */
    public String updateDietPlan(DietPlan dietPlan) {
        if (dietPlan == null || dietPlan.getPlanId() <= 0) {
            return "Invalid diet plan";
        }

        if (dietPlanDAO.updateDietPlan(dietPlan)) {
            return Constants.MSG_SAVE_SUCCESS;
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Delete diet plan
     * @param planId Plan ID
     * @return Delete result message
     */
    public String deleteDietPlan(int planId) {
        if (dietPlanDAO.deleteDietPlan(planId)) {
            return Constants.MSG_DELETE_SUCCESS;
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Pause a diet plan
     * @param planId Plan ID
     * @return Pause result message
     */
    public String pauseDietPlan(int planId) {
        if (dietPlanDAO.updateDietPlanStatus(planId, "Paused")) {
            return "Diet plan paused";
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Resume a diet plan
     * @param planId Plan ID
     * @return Resume result message
     */
    public String resumeDietPlan(int planId) {
        if (dietPlanDAO.updateDietPlanStatus(planId, "Active")) {
            return "Diet plan resumed";
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Complete a diet plan
     * @param planId Plan ID
     * @return Complete result message
     */
    public String completeDietPlan(int planId) {
        if (dietPlanDAO.updateDietPlanStatus(planId, "Completed")) {
            return "Diet plan completed";
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Get diet plans by type
     * @param userId User ID
     * @param dietType Diet type
     * @return List of diet plans matching type
     */
    public List<DietPlan> getDietPlansByType(int userId, String dietType) {
        return dietPlanDAO.getDietPlansByType(userId, dietType);
    }

    /**
     * Get diet plan by ID
     * @param planId Plan ID
     * @return DietPlan object or null
     */
    public DietPlan getDietPlanById(int planId) {
        return dietPlanDAO.getDietPlanById(planId);
    }

    /**
     * Calculate macro percentages
     * @param dietPlan DietPlan object
     * @return Array of percentages [protein%, carbs%, fats%]
     */
    public double[] getMacroPercentages(DietPlan dietPlan) {
        double[] percentages = new double[3];
        percentages[0] = dietPlan.getProteinPercentage();
        percentages[1] = dietPlan.getCarbsPercentage();
        percentages[2] = dietPlan.getFatsPercentage();
        return percentages;
    }

    /**
     * Validate macro distribution
     * @param dietPlan DietPlan object
     * @return true if macros are reasonable
     */
    public boolean isValidMacroDistribution(DietPlan dietPlan) {
        double proteinPercent = dietPlan.getProteinPercentage();
        double carbsPercent = dietPlan.getCarbsPercentage();
        double fatsPercent = dietPlan.getFatsPercentage();

        // Check if percentages are reasonable
        return proteinPercent >= 10 && proteinPercent <= 50 &&
               carbsPercent >= 30 && carbsPercent <= 70 &&
               fatsPercent >= 10 && fatsPercent <= 40;
    }
}
