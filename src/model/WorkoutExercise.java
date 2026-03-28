package model;

import java.time.LocalDateTime;

/**
 * Workout Exercise Model Class
 * Represents individual exercises within a workout plan
 */
public class WorkoutExercise {
    private int exerciseId;
    private int workoutId;
    private String exerciseName;
    private Integer sets;
    private Integer reps;
    private Integer durationSeconds;
    private Integer restSeconds;
    private Double weightKg;
    private String difficultyLevel;
    private String instructions;
    private String videoUrl;
    private LocalDateTime createdDate;

    /**
     * Default constructor
     */
    public WorkoutExercise() {
    }

    /**
     * Constructor with essential fields
     */
    public WorkoutExercise(String exerciseName, Integer sets, Integer reps, Integer durationSeconds) {
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.durationSeconds = durationSeconds;
    }

    // ========== Getters and Setters ==========

    public int getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(int exerciseId) {
        this.exerciseId = exerciseId;
    }

    public int getWorkoutId() {
        return workoutId;
    }

    public void setWorkoutId(int workoutId) {
        this.workoutId = workoutId;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    public Integer getSets() {
        return sets;
    }

    public void setSets(Integer sets) {
        this.sets = sets;
    }

    public Integer getReps() {
        return reps;
    }

    public void setReps(Integer reps) {
        this.reps = reps;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public Integer getRestSeconds() {
        return restSeconds;
    }

    public void setRestSeconds(Integer restSeconds) {
        this.restSeconds = restSeconds;
    }

    public Double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(Double weightKg) {
        this.weightKg = weightKg;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Calculate total reps (sets * reps)
     * @return Total repetitions
     */
    public int getTotalReps() {
        if (sets == null || reps == null) {
            return 0;
        }
        return sets * reps;
    }

    /**
     * Get duration in minutes
     * @return Duration in minutes
     */
    public int getDurationMinutes() {
        if (durationSeconds == null) {
            return 0;
        }
        return durationSeconds / 60;
    }

    /**
     * Get rest time in seconds between sets
     * @return Rest time in seconds
     */
    public Integer getRestBetweenSets() {
        if (restSeconds != null) {
            return restSeconds;
        }
        return 60; // Default 1 minute rest
    }

    /**
     * Format exercise summary
     * @return Summary string
     */
    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append(exerciseName);
        if (sets != null && reps != null) {
            sb.append(" - ").append(sets).append("x").append(reps);
        }
        if (weightKg != null && weightKg > 0) {
            sb.append(" @ ").append(weightKg).append("kg");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "WorkoutExercise{" +
                "exerciseId=" + exerciseId +
                ", exerciseName='" + exerciseName + '\'' +
                ", sets=" + sets +
                ", reps=" + reps +
                '}';
    }
}
