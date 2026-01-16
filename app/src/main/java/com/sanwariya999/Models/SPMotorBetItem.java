package com.sanwariya999.Models;

/**
 * Model for SP Motor bet list item
 * Each item represents a single bet: panna, points, and session type
 */
public class SPMotorBetItem {
    private String panna; // 3-digit SP panna
    private String points; // Bet amount
    private String type; // OPEN or CLOSE
    
    public SPMotorBetItem() {
    }
    
    public SPMotorBetItem(String panna, String points, String type) {
        this.panna = panna;
        this.points = points;
        this.type = type;
    }
    
    public String getPanna() {
        return panna;
    }
    
    public void setPanna(String panna) {
        this.panna = panna;
    }
    
    public String getPoints() {
        return points;
    }
    
    public void setPoints(String points) {
        this.points = points;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    /**
     * Checks if this bet item is duplicate of another
     * Duplicate = same panna and same type
     */
    public boolean isDuplicate(SPMotorBetItem other) {
        if (other == null) return false;
        return this.panna != null && this.panna.equals(other.panna) &&
               this.type != null && this.type.equals(other.type);
    }
}

