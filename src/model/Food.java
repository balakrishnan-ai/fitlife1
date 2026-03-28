package model;

/**
 * Food Model - Represents a food item in the nutrition database
 */
public class Food {
    private int foodId;
    private String name;
    private String description;
    private String category; // Fruits, Vegetables, Protein, Grains, Dairy, Fats, Beverages, Snacks
    private String servingSize;
    private int calories;
    private double proteinG;
    private double carbsG;
    private double fatG;
    private double fiberG;
    private double sugarG;
    private int sodiumMg;
    private boolean isVerified;
    
    public Food() {}
    
    public Food(String name, String category, String servingSize, int calories) {
        this.name = name;
        this.category = category;
        this.servingSize = servingSize;
        this.calories = calories;
    }
    
    // Getters and Setters
    public int getFoodId() { return foodId; }
    public void setFoodId(int foodId) { this.foodId = foodId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getServingSize() { return servingSize; }
    public void setServingSize(String servingSize) { this.servingSize = servingSize; }
    
    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }
    
    public double getProteinG() { return proteinG; }
    public void setProteinG(double proteinG) { this.proteinG = proteinG; }
    
    public double getCarbsG() { return carbsG; }
    public void setCarbsG(double carbsG) { this.carbsG = carbsG; }
    
    public double getFatG() { return fatG; }
    public void setFatG(double fatG) { this.fatG = fatG; }
    
    public double getFiberG() { return fiberG; }
    public void setFiberG(double fiberG) { this.fiberG = fiberG; }
    
    public double getSugarG() { return sugarG; }
    public void setSugarG(double sugarG) { this.sugarG = sugarG; }
    
    public int getSodiumMg() { return sodiumMg; }
    public void setSodiumMg(int sodiumMg) { this.sodiumMg = sodiumMg; }
    
    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }
    
    @Override
    public String toString() {
        return name + " (" + servingSize + ") - " + calories + " cal";
    }
}
