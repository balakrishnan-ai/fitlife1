package controller;

import dao.WorkoutDAO;
import model.Workout;
import util.Constants;
import util.ValidationUtils;

import java.time.LocalDate;
import java.util.List;

/**
 * Workout Controller
 * Handles workout plan creation, management and tracking
 */
public class WorkoutController {

    private WorkoutDAO workoutDAO;

    public WorkoutController() {
        this.workoutDAO = new WorkoutDAO();
    }

    /**
     * Create a new workout plan
     * @param userId User ID
     * @param planName Plan name
     * @param workoutType Workout type
     * @param difficulty Difficulty level
     * @param duration Duration in minutes
     * @param frequency Frequency per week
     * @return Result message
     */
    public String createWorkout(int userId, String planName, String workoutType,
                               String difficulty, int duration, int frequency) {

        // Validation
        if (!ValidationUtils.isNotEmpty(planName)) {
            return "Plan name is required";
        }
        if (duration <= 0 || duration > 300) {
            return "Duration must be between 1 and 300 minutes";
        }
        if (frequency <= 0 || frequency > 7) {
            return "Frequency must be between 1 and 7 days per week";
        }

        // Create workout plan
        Workout workout = new Workout(planName, workoutType, difficulty, duration, frequency);
        workout.setUserId(userId);
        workout.setStartDate(LocalDate.now());

        int workoutId = workoutDAO.createWorkout(workout);
        if (workoutId > 0) {
            return "Workout plan created successfully";
        } else {
            return "Failed to create workout plan";
        }
    }

    /**
     * Get active workout plan for user
     * @param userId User ID
     * @return Active Workout or null
     */
    public Workout getActiveWorkout(int userId) {
        return workoutDAO.getActiveWorkout(userId);
    }

    /**
     * Get all workout plans for user
     * @param userId User ID
     * @return List of workouts
     */
    public List<Workout> getUserWorkouts(int userId) {
        return workoutDAO.getWorkoutsByUserId(userId);
    }

    /**
     * Update workout plan
     * @param workout Workout object with updated values
     * @return Update result message
     */
    public String updateWorkout(Workout workout) {
        if (workout == null || workout.getWorkoutId() <= 0) {
            return "Invalid workout";
        }

        if (workoutDAO.updateWorkout(workout)) {
            return Constants.MSG_SAVE_SUCCESS;
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Delete workout plan
     * @param workoutId Workout ID
     * @return Delete result message
     */
    public String deleteWorkout(int workoutId) {
        if (workoutDAO.deleteWorkout(workoutId)) {
            return Constants.MSG_DELETE_SUCCESS;
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Pause a workout plan
     * @param workoutId Workout ID
     * @return Pause result message
     */
    public String pauseWorkout(int workoutId) {
        if (workoutDAO.updateWorkoutStatus(workoutId, "Paused")) {
            return "Workout plan paused";
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Resume a workout plan
     * @param workoutId Workout ID
     * @return Resume result message
     */
    public String resumeWorkout(int workoutId) {
        if (workoutDAO.updateWorkoutStatus(workoutId, "Active")) {
            return "Workout plan resumed";
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Complete a workout plan
     * @param workoutId Workout ID
     * @return Complete result message
     */
    public String completeWorkout(int workoutId) {
        if (workoutDAO.updateWorkoutStatus(workoutId, "Completed")) {
            return "Workout plan completed";
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Get workouts by type
     * @param userId User ID
     * @param workoutType Workout type
     * @return List of workouts matching type
     */
    public List<Workout> getWorkoutsByType(int userId, String workoutType) {
        return workoutDAO.getWorkoutsByType(userId, workoutType);
    }

    /**
     * Get workout by ID
     * @param workoutId Workout ID
     * @return Workout object or null
     */
    public Workout getWorkoutById(int workoutId) {
        return workoutDAO.getWorkoutById(workoutId);
    }

    /**
     * Calculate estimated calories burned
     * @param workout Workout object
     * @param bodyWeightKg User's body weight in kg
     * @return Estimated calories
     */
    public int calculateCaloriesBurned(Workout workout, double bodyWeightKg) {
        if (workout == null || workout.getCaloriesBurned() <= 0) {
            return 0;
        }
        // Base calories adjusted by body weight (heavier person burns more)
        return (int) (workout.getCaloriesBurned() * (bodyWeightKg / 70));
    }

    /**
     * Get weekly commitment hours
     * @param workout Workout object
     * @return Total hours per week
     */
    public double getWeeklyCommitmentHours(Workout workout) {
        if (workout == null) {
            return 0;
        }
        return (workout.getDurationMinutes() * workout.getFrequencyPerWeek()) / 60.0;
    }

    /**
     * Get difficulty color for UI
     * @param difficulty Difficulty level
     * @return Color code
     */
    public String getDifficultyColor(String difficulty) {
        switch (difficulty.toLowerCase()) {
            case "beginner":
                return "#4CAF50"; // Green
            case "intermediate":
                return "#FF9800"; // Orange
            case "advanced":
                return "#F44336"; // Red
            default:
                return "#2196F3"; // Blue
        }
    }
}
