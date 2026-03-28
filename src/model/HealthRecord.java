package model;

import java.time.LocalDate;

/**
 * HealthRecord Model - Tracks health metrics like weight, BMI, blood pressure, etc.
 */
public class HealthRecord {
    private int healthRecordId;
    private int userId;
    private LocalDate recordDate;
    private double weightKg;
    private double heightCm;
    private double bmi;
    private double bodyFatPercentage;
    private double muscleMassKg;
    private double waterIntakeLiters;
    private double sleepHours;
    private int bloodPressureSystolic;
    private int bloodPressureDiastolic;
    private int heartRateBpm;
    private int bloodGlucoseMgDl;
    
    public HealthRecord() {}
    
    public HealthRecord(int userId, LocalDate recordDate, double weightKg) {
        this.userId = userId;
        this.recordDate = recordDate;
        this.weightKg = weightKg;
    }
    
    // Getters and Setters
    public int getHealthRecordId() { return healthRecordId; }
    public void setHealthRecordId(int healthRecordId) { this.healthRecordId = healthRecordId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }
    
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double weightKg) { this.weightKg = weightKg; }
    
    public double getHeightCm() { return heightCm; }
    public void setHeightCm(double heightCm) { this.heightCm = heightCm; }
    
    public double getBmi() { return bmi; }
    public void setBmi(double bmi) { this.bmi = bmi; }
    
    public double getBodyFatPercentage() { return bodyFatPercentage; }
    public void setBodyFatPercentage(double bodyFatPercentage) { this.bodyFatPercentage = bodyFatPercentage; }
    
    public double getMuscleMassKg() { return muscleMassKg; }
    public void setMuscleMassKg(double muscleMassKg) { this.muscleMassKg = muscleMassKg; }
    
    public double getWaterIntakeLiters() { return waterIntakeLiters; }
    public void setWaterIntakeLiters(double waterIntakeLiters) { this.waterIntakeLiters = waterIntakeLiters; }
    
    public double getSleepHours() { return sleepHours; }
    public void setSleepHours(double sleepHours) { this.sleepHours = sleepHours; }
    
    public int getBloodPressureSystolic() { return bloodPressureSystolic; }
    public void setBloodPressureSystolic(int bloodPressureSystolic) { this.bloodPressureSystolic = bloodPressureSystolic; }
    
    public int getBloodPressureDiastolic() { return bloodPressureDiastolic; }
    public void setBloodPressureDiastolic(int bloodPressureDiastolic) { this.bloodPressureDiastolic = bloodPressureDiastolic; }
    
    public int getHeartRateBpm() { return heartRateBpm; }
    public void setHeartRateBpm(int heartRateBpm) { this.heartRateBpm = heartRateBpm; }
    
    public int getBloodGlucoseMgDl() { return bloodGlucoseMgDl; }
    public void setBloodGlucoseMgDl(int bloodGlucoseMgDl) { this.bloodGlucoseMgDl = bloodGlucoseMgDl; }
    
    // Health Status Helper Methods
    public String getBMICategory() {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25) return "Normal";
        if (bmi < 30) return "Overweight";
        return "Obese";
    }
    
    public String getBloodPressureStatus() {
        if (bloodPressureSystolic < 120 && bloodPressureDiastolic < 80) return "Normal";
        if (bloodPressureSystolic < 130 && bloodPressureDiastolic < 80) return "Elevated";
        if (bloodPressureSystolic < 140 || bloodPressureDiastolic < 90) return "Stage 1 Hypertension";
        return "Stage 2 Hypertension";
    }
}
