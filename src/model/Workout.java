package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Workout Model Class
 * Represents a workout plan for a user
 */
public class Workout {
    private int workoutId;
    private int userId;
    private String planName;
    private String description;
    private String workoutType;
    private String difficultyLevel;
    private int durationMinutes;
    private int caloriesBurned;
    private int frequencyPerWeek;
    private String muscleGroupsTargeted;
    private String equipmentNeeded;
    private LocalDateTime createdDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private boolean isActive;

    /**
     * Default constructor
     */
    public Workout() {
    }

    /**
     * Constructor with essential fields
     */
    public Workout(String planName, String workoutType, String difficultyLevel,
                  int durationMinutes, int frequencyPerWeek) {
        this.planName = planName;
        this.workoutType = workoutType;
        this.difficultyLevel = difficultyLevel;
        this.durationMinutes = durationMinutes;
        this.frequencyPerWeek = frequencyPerWeek;
        this.isActive = true;
        this.status = "Active";
    }

    // ========== Getters and Setters ==========

    public int getWorkoutId() {
        return workoutId;
    }

    public void setWorkoutId(int workoutId) {
        this.workoutId = workoutId;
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

    public String getWorkoutType() {
        return workoutType;
    }

    public void setWorkoutType(String workoutType) {
        this.workoutType = workoutType;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public int getFrequencyPerWeek() {
        return frequencyPerWeek;
    }

    public void setFrequencyPerWeek(int frequencyPerWeek) {
        this.frequencyPerWeek = frequencyPerWeek;
    }

    public String getMuscleGroupsTargeted() {
        return muscleGroupsTargeted;
    }

    public void setMuscleGroupsTargeted(String muscleGroupsTargeted) {
        this.muscleGroupsTargeted = muscleGroupsTargeted;
    }

    public String getEquipmentNeeded() {
        return equipmentNeeded;
    }

    public void setEquipmentNeeded(String equipmentNeeded) {
        this.equipmentNeeded = equipmentNeeded;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Get weekly calories burned
     * @return Total calories for the week
     */
    public int getWeeklyCalories() {
        return caloriesBurned * frequencyPerWeek;
    }

    /**
     * Get estimated monthly calories
     * @return Estimated monthly calorie burn
     */
    public int getMonthlyCalories() {
        return getWeeklyCalories() * 4;
    }

    @Override
    public String toString() {
        return "Workout{" +
                "workoutId=" + workoutId +
                ", planName='" + planName + '\'' +
                ", workoutType='" + workoutType + '\'' +
                ", durationMinutes=" + durationMinutes +
                ", status='" + status + '\'' +
                '}';
    }
}
