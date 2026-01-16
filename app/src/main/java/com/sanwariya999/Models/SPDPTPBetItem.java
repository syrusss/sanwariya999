package com.sanwariya999.Models;

/**
 * Model for SP/DP/TP bet list item
 * Each item represents a single bet: panna, points, session type, and patti type
 */
public class SPDPTPBetItem {
    private String panna; // 3-digit panna
    private String points; // Bet amount
    private String type; // OPEN or CLOSE
    private String pattiType; // SP, DP, or TP
    
    public SPDPTPBetItem() {
    }
    
    public SPDPTPBetItem(String panna, String points, String type, String pattiType) {
        this.panna = panna;
        this.points = points;
        this.type = type;
        this.pattiType = pattiType;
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
    
    public String getPattiType() {
        return pattiType;
    }
    
    public void setPattiType(String pattiType) {
        this.pattiType = pattiType;
    }
    
    /**
     * Checks if this bet item is duplicate of another
     * Duplicate = same panna, same type, and same pattiType
     */
    public boolean isDuplicate(SPDPTPBetItem other) {
        if (other == null) return false;
        return this.panna != null && this.panna.equals(other.panna) &&
               this.type != null && this.type.equals(other.type) &&
               this.pattiType != null && this.pattiType.equals(other.pattiType);
    }
}

