package com.sanwariya999.Models;

import com.google.gson.annotations.SerializedName;

/**
 * Model class for Motor Group data
 * Motor Group: A predefined set of digits used to generate valid pannas
 * 
 * This model can be populated from API response or local JSON
 */
public class MotorGroupModel {
    
    @SerializedName("motor_id")
    private String motorId;
    
    @SerializedName("motor_name")
    private String motorName;
    
    @SerializedName("motor_digits")
    private String motorDigits; // e.g., "12345"
    
    @SerializedName("is_active")
    private String isActive;

    public MotorGroupModel() {
    }

    public MotorGroupModel(String motorId, String motorName, String motorDigits, String isActive) {
        this.motorId = motorId;
        this.motorName = motorName;
        this.motorDigits = motorDigits;
        this.isActive = isActive;
    }

    public String getMotorId() {
        return motorId;
    }

    public void setMotorId(String motorId) {
        this.motorId = motorId;
    }

    public String getMotorName() {
        return motorName;
    }

    public void setMotorName(String motorName) {
        this.motorName = motorName;
    }

    public String getMotorDigits() {
        return motorDigits;
    }

    public void setMotorDigits(String motorDigits) {
        this.motorDigits = motorDigits;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }

    /**
     * Checks if motor group is active
     * 
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return isActive != null && (isActive.equalsIgnoreCase("1") || isActive.equalsIgnoreCase("true") || isActive.equalsIgnoreCase("active"));
    }
}

