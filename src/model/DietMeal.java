package model;

import java.time.LocalDateTime;

/**
 * Diet Meal Model Class
 * Represents individual meals within a diet plan
 */
public class DietMeal {
    private int mealId;
    private int planId;
    private String mealName;
    private String mealType;
    private String ingredients;
    private Integer calories;
    private Double proteinG;
    private Double carbsG;
    private Double fatsG;
    private Integer preparationTimeMin;
    private String instructions;
    private LocalDateTime createdDate;

    /**
     * Default constructor
     */
    public DietMeal() {
    }

    /**
     * Constructor with essential fields
     */
    public DietMeal(String mealName, String mealType, String ingredients, Integer calories) {
        this.mealName = mealName;
        this.mealType = mealType;
        this.ingredients = ingredients;
        this.calories = calories;
    }

    // ========== Getters and Setters ==========

    public int getMealId() {
        return mealId;
    }

    public void setMealId(int mealId) {
        this.mealId = mealId;
    }

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public Integer getCalories() {
        return calories;
    }

    public void setCalories(Integer calories) {
        this.calories = calories;
    }

    public Double getProteinG() {
        return proteinG;
    }

    public void setProteinG(Double proteinG) {
        this.proteinG = proteinG;
    }

    public Double getCarbsG() {
        return carbsG;
    }

    public void setCarbsG(Double carbsG) {
        this.carbsG = carbsG;
    }

    public Double getFatsG() {
        return fatsG;
    }

    public void setFatsG(Double fatsG) {
        this.fatsG = fatsG;
    }

    public Integer getPreparationTimeMin() {
        return preparationTimeMin;
    }

    public void setPreparationTimeMin(Integer preparationTimeMin) {
        this.preparationTimeMin = preparationTimeMin;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Get total macronutrients
     * @return Total grams
     */
    public double getTotalMacros() {
        double protein = proteinG != null ? proteinG : 0;
        double carbs = carbsG != null ? carbsG : 0;
        double fats = fatsG != null ? fatsG : 0;
        return protein + carbs + fats;
    }

    /**
     * Get ingredient list as array
     * @return Array of ingredients
     */
    public String[] getIngredientsList() {
        if (ingredients == null || ingredients.isEmpty()) {
            return new String[0];
        }
        return ingredients.split(",");
    }

    @Override
    public String toString() {
        return "DietMeal{" +
                "mealId=" + mealId +
                ", mealName='" + mealName + '\'' +
                ", mealType='" + mealType + '\'' +
                ", calories=" + calories +
                '}';
    }
}
