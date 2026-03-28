package model;

import java.time.LocalDate;

/**
 * WorkoutLog Model - Represents a logged workout session
 */
public class WorkoutLog {
    private int workoutLogId;
    private int userId;
    private int workoutPlanId;
    private int exerciseId;
    private LocalDate workoutDate;
    private String workoutTime;
    private int durationMinutes;
    private int setsCompleted;
    private int repsCompleted;
    private double weightUsedKg;
    private int caloriesBurned;
    private String difficultyFelt; // Easy, Moderate, Hard, Very Hard
    private String notes;
    
    public WorkoutLog() {}
    
    public WorkoutLog(int userId, LocalDate workoutDate, int durationMinutes, int caloriesBurned) {
        this.userId = userId;
        this.workoutDate = workoutDate;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
    }
    
    // Getters and Setters
    public int getWorkoutLogId() { return workoutLogId; }
    public void setWorkoutLogId(int workoutLogId) { this.workoutLogId = workoutLogId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public int getWorkoutPlanId() { return workoutPlanId; }
    public void setWorkoutPlanId(int workoutPlanId) { this.workoutPlanId = workoutPlanId; }
    
    public int getExerciseId() { return exerciseId; }
    public void setExerciseId(int exerciseId) { this.exerciseId = exerciseId; }
    
    public LocalDate getWorkoutDate() { return workoutDate; }
    public void setWorkoutDate(LocalDate workoutDate) { this.workoutDate = workoutDate; }
    
    public String getWorkoutTime() { return workoutTime; }
    public void setWorkoutTime(String workoutTime) { this.workoutTime = workoutTime; }
    
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    
    public int getSetsCompleted() { return setsCompleted; }
    public void setSetsCompleted(int setsCompleted) { this.setsCompleted = setsCompleted; }
    
    public int getRepsCompleted() { return repsCompleted; }
    public void setRepsCompleted(int repsCompleted) { this.repsCompleted = repsCompleted; }
    
    public double getWeightUsedKg() { return weightUsedKg; }
    public void setWeightUsedKg(double weightUsedKg) { this.weightUsedKg = weightUsedKg; }
    
    public int getCaloriesBurned() { return caloriesBurned; }
    public void setCaloriesBurned(int caloriesBurned) { this.caloriesBurned = caloriesBurned; }
    
    public String getDifficultyFelt() { return difficultyFelt; }
    public void setDifficultyFelt(String difficultyFelt) { this.difficultyFelt = difficultyFelt; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
