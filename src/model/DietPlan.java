package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Diet Plan Model Class
 * Represents a diet plan created for a user
 */
public class DietPlan {
    private int planId;
    private int userId;
    private String planName;
    private String description;
    private String dietType;
    private int dailyCalorieTarget;
    private double dailyProteinG;
    private double dailyCarbsG;
    private double dailyFatsG;
    private int waterIntakeMl;
    private LocalDateTime createdDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isActive;
    private String status;

    /**
     * Default constructor
     */
    public DietPlan() {
    }

    /**
     * Constructor with essential fields
     */
    public DietPlan(String planName, String dietType, int dailyCalorieTarget,
                   double dailyProteinG, double dailyCarbsG, double dailyFatsG) {
        this.planName = planName;
        this.dietType = dietType;
        this.dailyCalorieTarget = dailyCalorieTarget;
        this.dailyProteinG = dailyProteinG;
        this.dailyCarbsG = dailyCarbsG;
        this.dailyFatsG = dailyFatsG;
        this.isActive = true;
        this.status = "Active";
    }

    // ========== Getters and Setters ==========

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDietType() {
        return dietType;
    }

    public void setDietType(String dietType) {
        this.dietType = dietType;
    }

    public int getDailyCalorieTarget() {
        return dailyCalorieTarget;
    }

    public void setDailyCalorieTarget(int dailyCalorieTarget) {
        this.dailyCalorieTarget = dailyCalorieTarget;
    }

    public double getDailyProteinG() {
        return dailyProteinG;
    }

    public void setDailyProteinG(double dailyProteinG) {
        this.dailyProteinG = dailyProteinG;
    }

    public double getDailyCarbsG() {
        return dailyCarbsG;
    }

    public void setDailyCarbsG(double dailyCarbsG) {
        this.dailyCarbsG = dailyCarbsG;
    }

    public double getDailyFatsG() {
        return dailyFatsG;
    }

    public void setDailyFatsG(double dailyFatsG) {
        this.dailyFatsG = dailyFatsG;
    }

    public int getWaterIntakeMl() {
        return waterIntakeMl;
    }

    public void setWaterIntakeMl(int waterIntakeMl) {
        this.waterIntakeMl = waterIntakeMl;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Get total macronutrients
     * @return Total grams of macronutrients
     */
    public double getTotalMacros() {
        return dailyProteinG + dailyCarbsG + dailyFatsG;
    }

    /**
     * Get percentage of protein in plan
     * @return Percentage (0-100)
     */
    public double getProteinPercentage() {
        double total = getTotalMacros();
        return total > 0 ? (dailyProteinG / total) * 100 : 0;
    }

    /**
     * Get percentage of carbs in plan
     * @return Percentage (0-100)
     */
    public double getCarbsPercentage() {
        double total = getTotalMacros();
        return total > 0 ? (dailyCarbsG / total) * 100 : 0;
    }

    /**
     * Get percentage of fats in plan
     * @return Percentage (0-100)
     */
    public double getFatsPercentage() {
        double total = getTotalMacros();
        return total > 0 ? (dailyFatsG / total) * 100 : 0;
    }

    @Override
    public String toString() {
        return "DietPlan{" +
                "planId=" + planId +
                ", planName='" + planName + '\'' +
                ", dietType='" + dietType + '\'' +
                ", dailyCalorieTarget=" + dailyCalorieTarget +
                ", status='" + status + '\'' +
                '}';
    }
}
