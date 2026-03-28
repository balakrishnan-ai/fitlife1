package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Progress Model Class
 * Represents daily progress tracking for a user
 */
public class Progress {
    private int progressId;
    private int userId;
    private LocalDate progressDate;
    private double weightKg;
    private double bmi;
    private Integer workoutPlanId;
    private boolean workoutCompleted;
    private Integer workoutDurationActualMin;
    private Integer caloriesBurnedActual;
    private Integer dietPlanId;
    private Integer caloriesConsumed;
    private double proteinConsumedG;
    private double carbsConsumedG;
    private double fatsConsumedG;
    private Integer waterIntakeActualMl;
    private Integer mealsLogged;
    private double sleepHours;
    private String energyLevel;
    private String mood;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Default constructor
     */
    public Progress() {
    }

    /**
     * Constructor with date and user
     */
    public Progress(int userId, LocalDate progressDate) {
        this.userId = userId;
        this.progressDate = progressDate;
    }

    // ========== Getters and Setters ==========

    public int getProgressId() {
        return progressId;
    }

    public void setProgressId(int progressId) {
        this.progressId = progressId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDate getProgressDate() {
        return progressDate;
    }

    public void setProgressDate(LocalDate progressDate) {
        this.progressDate = progressDate;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public double getBmi() {
        return bmi;
    }

    public void setBmi(double bmi) {
        this.bmi = bmi;
    }

    public Integer getWorkoutPlanId() {
        return workoutPlanId;
    }

    public void setWorkoutPlanId(Integer workoutPlanId) {
        this.workoutPlanId = workoutPlanId;
    }

    public boolean isWorkoutCompleted() {
        return workoutCompleted;
    }

    public void setWorkoutCompleted(boolean workoutCompleted) {
        this.workoutCompleted = workoutCompleted;
    }

    public Integer getWorkoutDurationActualMin() {
        return workoutDurationActualMin;
    }

    public void setWorkoutDurationActualMin(Integer workoutDurationActualMin) {
        this.workoutDurationActualMin = workoutDurationActualMin;
    }

    public Integer getCaloriesBurnedActual() {
        return caloriesBurnedActual;
    }

    public void setCaloriesBurnedActual(Integer caloriesBurnedActual) {
        this.caloriesBurnedActual = caloriesBurnedActual;
    }

    public Integer getDietPlanId() {
        return dietPlanId;
    }

    public void setDietPlanId(Integer dietPlanId) {
        this.dietPlanId = dietPlanId;
    }

    public Integer getCaloriesConsumed() {
        return caloriesConsumed;
    }

    public void setCaloriesConsumed(Integer caloriesConsumed) {
        this.caloriesConsumed = caloriesConsumed;
    }

    public double getProteinConsumedG() {
        return proteinConsumedG;
    }

    public void setProteinConsumedG(double proteinConsumedG) {
        this.proteinConsumedG = proteinConsumedG;
    }

    public double getCarbsConsumedG() {
        return carbsConsumedG;
    }

    public void setCarbsConsumedG(double carbsConsumedG) {
        this.carbsConsumedG = carbsConsumedG;
    }

    public double getFatsConsumedG() {
        return fatsConsumedG;
    }

    public void setFatsConsumedG(double fatsConsumedG) {
        this.fatsConsumedG = fatsConsumedG;
    }

    public Integer getWaterIntakeActualMl() {
        return waterIntakeActualMl;
    }

    public void setWaterIntakeActualMl(Integer waterIntakeActualMl) {
        this.waterIntakeActualMl = waterIntakeActualMl;
    }

    public Integer getMealsLogged() {
        return mealsLogged;
    }

    public void setMealsLogged(Integer mealsLogged) {
        this.mealsLogged = mealsLogged;
    }

    public double getSleepHours() {
        return sleepHours;
    }

    public void setSleepHours(double sleepHours) {
        this.sleepHours = sleepHours;
    }

    public String getEnergyLevel() {
        return energyLevel;
    }

    public void setEnergyLevel(String energyLevel) {
        this.energyLevel = energyLevel;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    /**
     * Calculate calorie deficit/surplus
     * @param targetCalories Target calorie intake
     * @return Deficit (negative) or surplus (positive)
     */
    public int getCalorieBalance(int targetCalories) {
        if (caloriesConsumed == null) {
            return 0;
        }
        return caloriesConsumed - targetCalories;
    }

    /**
     * Get net calories (consumed - burned)
     * @return Net calories
     */
    public int getNetCalories() {
        int consumed = caloriesConsumed != null ? caloriesConsumed : 0;
        int burned = caloriesBurnedActual != null ? caloriesBurnedActual : 0;
        return consumed - burned;
    }

    /**
     * Check if daily goals are met
     * @param targetCalories Target calories
     * @param targetWater Target water intake
     * @return true if goals are met
     */
    public boolean areGoalsMet(int targetCalories, int targetWater) {
        boolean caloriesOk = Math.abs(getCalorieBalance(targetCalories)) < 100;
        boolean waterOk = waterIntakeActualMl != null && waterIntakeActualMl >= targetWater;
        return caloriesOk && waterOk;
    }

    @Override
    public String toString() {
        return "Progress{" +
                "progressId=" + progressId +
                ", userId=" + userId +
                ", progressDate=" + progressDate +
                ", weightKg=" + weightKg +
                ", bmi=" + bmi +
                ", caloriesConsumed=" + caloriesConsumed +
                '}';
    }
}
