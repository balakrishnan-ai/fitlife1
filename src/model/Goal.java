package model;

import java.time.LocalDate;

/**
 * Goal Model - Represents fitness goals set by users
 */
public class Goal {
    private int goalId;
    private int userId;
    private String goalTitle;
    private String goalType; // Lose Weight, Gain Muscle, Maintain, Build Strength, Improve Endurance, Other
    private String description;
    private double targetValue;
    private double currentValue;
    private String unit;
    private LocalDate startDate;
    private LocalDate targetEndDate;
    private int completionPercentage;
    private String priority; // Low, Medium, High
    private String status; // Active, Completed, Failed, Paused
    
    public Goal() {}
    
    public Goal(String goalTitle, String goalType, double targetValue, LocalDate targetEndDate) {
        this.goalTitle = goalTitle;
        this.goalType = goalType;
        this.targetValue = targetValue;
        this.targetEndDate = targetEndDate;
        this.status = "Active";
        this.priority = "Medium";
    }
    
    // Getters and Setters
    public int getGoalId() { return goalId; }
    public void setGoalId(int goalId) { this.goalId = goalId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public String getGoalTitle() { return goalTitle; }
    public void setGoalTitle(String goalTitle) { this.goalTitle = goalTitle; }
    
    public String getGoalType() { return goalType; }
    public void setGoalType(String goalType) { this.goalType = goalType; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public double getTargetValue() { return targetValue; }
    public void setTargetValue(double targetValue) { this.targetValue = targetValue; }
    
    public double getCurrentValue() { return currentValue; }
    public void setCurrentValue(double currentValue) { this.currentValue = currentValue; }
    
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public LocalDate getTargetEndDate() { return targetEndDate; }
    public void setTargetEndDate(LocalDate targetEndDate) { this.targetEndDate = targetEndDate; }
    
    public int getCompletionPercentage() { return completionPercentage; }
    public void setCompletionPercentage(int completionPercentage) { this.completionPercentage = completionPercentage; }
    
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    // Helper methods
    public void updateProgress() {
        if (targetValue > 0) {
            completionPercentage = Math.min(100, (int) ((currentValue / targetValue) * 100));
        }
    }
    
    public boolean isCompleted() {
        return status.equals("Completed") || completionPercentage >= 100;
    }
    
    @Override
    public String toString() {
        return goalTitle + " (" + completionPercentage + "% complete)";
    }
}
