package model;

//import java.time.LocalDate;

/**
 * Exercise Model - Represents an exercise in the system
 */
public class Exercise {
    private int exerciseId;
    private String name;
    private String description;
    private String category; // Strength, Cardio, Yoga, HIIT, etc.
    private String difficultyLevel; // Beginner, Intermediate, Advanced
    private String muscleGroups;
    private String equipmentNeeded;
    private double caloriesPerRep;
    private int durationSeconds;
    private String videoUrl;
    private String imageUrl;
    private String instructions;
    
    public Exercise() {}
    
    public Exercise(String name, String description, String category, String difficultyLevel,
                   String muscleGroups, String equipmentNeeded) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.difficultyLevel = difficultyLevel;
        this.muscleGroups = muscleGroups;
        this.equipmentNeeded = equipmentNeeded;
    }
    
    // Getters and Setters
    public int getExerciseId() { return exerciseId; }
    public void setExerciseId(int exerciseId) { this.exerciseId = exerciseId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(String difficultyLevel) { this.difficultyLevel = difficultyLevel; }
    
    public String getMuscleGroups() { return muscleGroups; }
    public void setMuscleGroups(String muscleGroups) { this.muscleGroups = muscleGroups; }
    
    public String getEquipmentNeeded() { return equipmentNeeded; }
    public void setEquipmentNeeded(String equipmentNeeded) { this.equipmentNeeded = equipmentNeeded; }
    
    public double getCaloriesPerRep() { return caloriesPerRep; }
    public void setCaloriesPerRep(double caloriesPerRep) { this.caloriesPerRep = caloriesPerRep; }
    
    public int getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(int durationSeconds) { this.durationSeconds = durationSeconds; }
    
    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    
    @Override
    public String toString() {
        return name + " (" + category + " - " + difficultyLevel + ")";
    }
}
