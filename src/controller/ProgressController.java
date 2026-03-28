package controller;

import dao.ProgressDAO;
import model.Progress;
import util.Constants;
import util.ValidationUtils;

import java.time.LocalDate;
import java.util.List;

/**
 * Progress Controller
 * Handles progress tracking and reporting
 */
public class ProgressController {

    private ProgressDAO progressDAO;

    public ProgressController() {
        this.progressDAO = new ProgressDAO();
    }

    /**
     * Log daily progress
     * @param userId User ID
     * @param weight Current weight in kg
     * @param caloriesConsumed Calories consumed
     * @param caloriesBurned Calories burned
     * @param waterIntake Water intake in ml
     * @param sleepHours Sleep hours
     * @param mood Mood/feeling
     * @return Log result message
     */
    public String logProgress(int userId, double weight, Integer caloriesConsumed,
                             Integer caloriesBurned, Integer waterIntake,
                             double sleepHours, String mood) {

        // Validation
        if (!ValidationUtils.isValidWeight(weight)) {
            return "Invalid weight value";
        }
        if (waterIntake != null && waterIntake < 0) {
            return "Water intake cannot be negative";
        }
        if (sleepHours < 0 || sleepHours > 24) {
            return "Sleep hours must be between 0 and 24";
        }

        // Create progress object
        Progress progress = new Progress(userId, LocalDate.now());
        progress.setWeightKg(weight);
        progress.setBmi(ValidationUtils.calculateBMI(weight, 170)); // Will be overridden with actual height
        progress.setCaloriesConsumed(caloriesConsumed);
        progress.setCaloriesBurnedActual(caloriesBurned);
        progress.setWaterIntakeActualMl(waterIntake);
        progress.setSleepHours(sleepHours);
        progress.setMood(mood);

        int progressId = progressDAO.logProgress(progress);
        if (progressId > 0) {
            return "Progress logged successfully";
        } else {
            return "Failed to log progress";
        }
    }

    /**
     * Get progress for a specific date
     * @param userId User ID
     * @param date Date
     * @return Progress object or null
     */
    public Progress getProgressByDate(int userId, LocalDate date) {
        return progressDAO.getProgressByDate(userId, date);
    }

    /**
     * Get all progress records for user
     * @param userId User ID
     * @return List of progress records
     */
    public List<Progress> getAllProgress(int userId) {
        return progressDAO.getProgressByUserId(userId);
    }

    /**
     * Get progress for date range
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @return List of progress records
     */
    public List<Progress> getProgressRange(int userId, LocalDate startDate, LocalDate endDate) {
        return progressDAO.getProgressDateRange(userId, startDate, endDate);
    }

    /**
     * Get recent progress (last N days)
     * @param userId User ID
     * @param days Number of days
     * @return List of recent progress records
     */
    public List<Progress> getRecentProgress(int userId, int days) {
        return progressDAO.getRecentProgress(userId, days);
    }

    /**
     * Get average weight for period
     * @param userId User ID
     * @param days Number of days to average
     * @return Average weight
     */
    public double getAverageWeight(int userId, int days) {
        return progressDAO.getAverageWeight(userId, days);
    }

    /**
     * Get weight change
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @return Weight difference (current - initial)
     */
    public double getWeightChange(int userId, LocalDate startDate, LocalDate endDate) {
        List<Progress> records = progressDAO.getProgressDateRange(userId, startDate, endDate);
        if (records.isEmpty()) {
            return 0;
        }

        // Get oldest and newest records
        Progress oldest = records.get(records.size() - 1);
        Progress newest = records.get(0);

        if (oldest.getWeightKg() > 0 && newest.getWeightKg() > 0) {
            return newest.getWeightKg() - oldest.getWeightKg();
        }
        return 0;
    }

    /**
     * Get calories balance for date range
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @param targetDailyCalories Target daily calories
     * @return Net calorie balance
     */
    public long getCaloriesBalance(int userId, LocalDate startDate, LocalDate endDate, int targetDailyCalories) {
        long consumed = progressDAO.getTotalCaloriesConsumed(userId, startDate, endDate);
        long burned = progressDAO.getTotalCaloriesBurned(userId, startDate, endDate);
        long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1;
        long target = (long) targetDailyCalories * days;

        return consumed - burned - target;
    }

    /**
     * Get total calories consumed for period
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @return Total calories
     */
    public long getTotalCaloriesConsumed(int userId, LocalDate startDate, LocalDate endDate) {
        return progressDAO.getTotalCaloriesConsumed(userId, startDate, endDate);
    }

    /**
     * Get total calories burned for period
     * @param userId User ID
     * @param startDate Start date
     * @param endDate End date
     * @return Total calories
     */
    public long getTotalCaloriesBurned(int userId, LocalDate startDate, LocalDate endDate) {
        return progressDAO.getTotalCaloriesBurned(userId, startDate, endDate);
    }

    /**
     * Get progress summary for user
     * @param userId User ID
     * @return Summary text
     */
    public String getProgressSummary(int userId) {
        List<Progress> lastWeek = progressDAO.getRecentProgress(userId, 7);

        if (lastWeek.isEmpty()) {
            return "No progress data available";
        }

        double avgWeight = progressDAO.getAverageWeight(userId, 7);
        long totalConsumed = progressDAO.getTotalCaloriesConsumed(userId,
                LocalDate.now().minusDays(7), LocalDate.now());
        long totalBurned = progressDAO.getTotalCaloriesBurned(userId,
                LocalDate.now().minusDays(7), LocalDate.now());

        StringBuilder summary = new StringBuilder();
        summary.append("7-Day Summary:\n");
        summary.append("Average Weight: ").append(String.format("%.2f", avgWeight)).append(" kg\n");
        summary.append("Total Caloriesconsumed: ").append(totalConsumed).append("\n");
        summary.append("Total Calories Burned: ").append(totalBurned).append("\n");
        summary.append("Net: ").append(totalConsumed - totalBurned).append(" calories");

        return summary.toString();
    }

    /**
     * Delete progress record
     * @param progressId Progress ID
     * @return Delete message
     */
    public String deleteProgress(int progressId) {
        if (progressDAO.deleteProgress(progressId)) {
            return Constants.MSG_DELETE_SUCCESS;
        } else {
            return Constants.MSG_ERROR_OCCURRED;
        }
    }

    /**
     * Get trending indicator
     * @param userId User ID
     * @param days Number of days to check
     * @return "UP" for weight increase, "DOWN" for decrease, "STABLE" for no change
     */
    public String getWeightTrend(int userId, int days) {
        List<Progress> records = progressDAO.getRecentProgress(userId, days);

        if (records.size() < 2) {
            return "INSUFFICIENT_DATA";
        }

        Progress latest = records.get(0);
        Progress oldest = records.get(records.size() - 1);

        double difference = latest.getWeightKg() - oldest.getWeightKg();

        if (difference > 0.5) {
            return "UP";
        } else if (difference < -0.5) {
            return "DOWN";
        } else {
            return "STABLE";
        }
    }
}
