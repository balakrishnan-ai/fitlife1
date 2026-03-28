package util;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * Analytics Utility - Provides statistical analysis and calculations
 * Used for generating charts, reports, and insights
 */
public class AnalyticsUtil {
    
    /**
     * Calculate BMI (Body Mass Index)
     * BMI = weight (kg) / (height (m))^2
     */
    public static double calculateBMI(double weightKg, double heightCm) {
        if (heightCm <= 0) return 0;
        double heightM = heightCm / 100.0;
        return weightKg / (heightM * heightM);
    }
    
    /**
     * Get BMI Category
     */
    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25) return "Normal Weight";
        if (bmi < 30) return "Overweight";
        return "Obese";
    }
    
    /**
     * Calculate Daily Calorie Requirement using Mifflin-St Jeor formula
     * BMR = 10 * weight + 6.25 * height - 5 * age + 5 (for males)
     * BMR = 10 * weight + 6.25 * height - 5 * age - 161 (for females)
     * TDEE = BMR * Activity Factor
     */
    public static int calculateDailyCalories(double weightKg, double heightCm, int age, 
                                             String gender, String activityLevel) {
        double bmr;
        
        if ("Male".equalsIgnoreCase(gender)) {
            bmr = 10 * weightKg + 6.25 * heightCm - 5 * age + 5;
        } else {
            bmr = 10 * weightKg + 6.25 * heightCm - 5 * age - 161;
        }
        
        double activityFactor = getActivityFactor(activityLevel);
        return (int) (bmr * activityFactor);
    }
    
    private static double getActivityFactor(String activityLevel) {
        switch (activityLevel.toLowerCase()) {
            case "sedentary": return 1.2;
            case "light": return 1.375;
            case "moderate": return 1.55;
            case "active": return 1.725;
            case "very active": return 1.9;
            default: return 1.55;
        }
    }
    
    /**
     * Calculate Body Fat Percentage (using simplified formula)
     * For estimation purposes only
     */
    public static double calculateBodyFatPercentage(double age, String gender, double bmi) {
        if ("Male".equalsIgnoreCase(gender)) {
            return (1.20 * bmi) + (0.23 * age) - 16.2;
        } else {
            return (1.20 * bmi) + (0.23 * age) - 5.4;
        }
    }
    
    /**
     * Calculate macronutrient distribution for specific diets
     */
    public static Map<String, Integer> calculateMacronutrients(int totalCalories, String dietType) {
        Map<String, Integer> macros = new HashMap<>();
        
        switch (dietType.toLowerCase()) {
            case "high-protein":
                // 40% Protein, 35% Carbs, 25% Fat
                macros.put("protein", (totalCalories * 40) / 400); // 4 cal per gram
                macros.put("carbs", (totalCalories * 35) / 400);
                macros.put("fat", (totalCalories * 25) / 900); // 9 cal per gram
                break;
            
            case "keto":
                // 5% Carbs, 25% Protein, 70% Fat
                macros.put("carbs", (totalCalories * 5) / 400);
                macros.put("protein", (totalCalories * 25) / 400);
                macros.put("fat", (totalCalories * 70) / 900);
                break;
            
            case "balanced":
                // 50% Carbs, 30% Protein, 20% Fat
                macros.put("carbs", (totalCalories * 50) / 400);
                macros.put("protein", (totalCalories * 30) / 400);
                macros.put("fat", (totalCalories * 20) / 900);
                break;
            
            default: // Balanced
                macros.put("carbs", (totalCalories * 50) / 400);
                macros.put("protein", (totalCalories * 30) / 400);
                macros.put("fat", (totalCalories * 20) / 900);
        }
        
        return macros;
    }
    
    /**
     * Calculate weight loss/gain rate
     * Returns pounds per week
     */
    public static double calculateWeightChangeRate(double startWeight, double currentWeight, 
                                                   LocalDate startDate, LocalDate currentDate) {
        long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, currentDate);
        if (days == 0) return 0;
        
        double weightChange = currentWeight - startWeight;
        double weeks = days / 7.0;
        return weightChange / weeks;
    }
    
    /**
     * Calculate ideal weight for given height and gender
     * Using BMI target of 22 (middle of normal range)
     */
    public static double calculateIdealWeight(double heightCm, String gender) {
        double heightM = heightCm / 100.0;
        double targetBMI = 22;
        return targetBMI * (heightM * heightM);
    }
    
    /**
     * Calculate percentage of goal met
     */
    public static int calculateGoalProgress(double currentValue, double targetValue) {
        if (targetValue == 0) return 0;
        return Math.min(100, (int) ((currentValue / targetValue) * 100));
    }
    
    /**
     * Calculate workout streak (consecutive days of workouts)
     */
    public static int calculateWorkoutStreak(List<LocalDate> workoutDates) {
        if (workoutDates == null || workoutDates.isEmpty()) return 0;
        
        java.util.Collections.sort(workoutDates);
        int streak = 1;
        
        for (int i = workoutDates.size() - 1; i > 0; i--) {
            LocalDate current = workoutDates.get(i);
            LocalDate previous = workoutDates.get(i - 1);
            
            long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(previous, current);
            if (daysBetween == 1) {
                streak++;
            } else {
                break;
            }
        }
        
        return streak;
    }
    
    /**
     * Calculate average daily steps from duration and intensity
     * Rough estimation: 100 steps per minute
     */
    public static int calculateStepsFromDuration(int durationMinutes) {
        return durationMinutes * 100;
    }
    
    /**
     * Calculate water intake recommendation per day (in liters)
     * Basic rule: 0.5-1 oz per pound of body weight
     */
    public static double getWaterIntakeRecommendation(double weightKg) {
        double weightLbs = weightKg * 2.20462;
        return (weightLbs * 0.5) / 33.814; // Convert oz to liters
    }
    
    /**
     * Calculate sleep score (0-100)
     * Based on recommended 7-9 hours per night
     */
    public static int calculateSleepScore(double sleepHours) {
        if (sleepHours >= 9) return 100;
        if (sleepHours >= 7) return 100;
        if (sleepHours >= 6) return (int) ((sleepHours / 7) * 100);
        return (int) ((sleepHours / 7) * 100);
    }
    
    /**
     * Calculate average from list of values
     */
    public static double calculateAverage(List<Double> values) {
        if (values == null || values.isEmpty()) return 0;
        double sum = values.stream().mapToDouble(Double::doubleValue).sum();
        return sum / values.size();
    }
    
    /**
     * Calculate total calories burned with activity bonus
     */
    public static int calculateTotalCaloriesBurned(int baseCalories, int workoutCalories, 
                                                   int activityCalories, int bonusCalories) {
        return baseCalories + workoutCalories + activityCalories + bonusCalories;
    }
    
    /**
     * Calculate calorie deficit or surplus
     */
    public static int calculateCalorieBalance(int caloriesConsumed, int caloriesBurned) {
        return caloriesBurned - caloriesConsumed;
    }
    
    /**
     * Estimate weekly weight change based on calorie balance
     * 1 pound = 3500 calories
     * 1 kg = 7700 calories
     */
    public static double estimateWeeklyWeightChange(int dailyCalorieBalance) {
        return (dailyCalorieBalance * 7) / 7700.0; // in kg
    }
}
