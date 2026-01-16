package com.sanwariya999.Models;

/**
 * Model for DP Motor bet list item
 */
public class DPMotorBetItem {
    private String panna;
    private String points;
    private String type;

    public DPMotorBetItem() {
    }

    public DPMotorBetItem(String panna, String points, String type) {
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

    public boolean isDuplicate(DPMotorBetItem other) {
        if (other == null) return false;
        return panna != null && panna.equals(other.panna) &&
                type != null && type.equals(other.type);
    }
}

