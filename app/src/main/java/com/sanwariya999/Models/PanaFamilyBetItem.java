package com.sanwariya999.Models;

/**
 * Model for Pana Family bet list item.
 * Each item stores: base panna (user-entered), panna (family member), points, and session.
 */
public class PanaFamilyBetItem {
    private String basePanna; // The panna entered by user (for reference)
    private String panna; // 3-digit family panna
    private String points; // Bet amount
    private String type; // OPEN or CLOSE

    public PanaFamilyBetItem() {
    }

    public PanaFamilyBetItem(String basePanna, String panna, String points, String type) {
        this.basePanna = basePanna;
        this.panna = panna;
        this.points = points;
        this.type = type;
    }

    public String getBasePanna() {
        return basePanna;
    }

    public void setBasePanna(String basePanna) {
        this.basePanna = basePanna;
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
     * Checks if this bet item is duplicate of another.
     * Duplicate = same panna + same type (session)
     */
    public boolean isDuplicate(PanaFamilyBetItem other) {
        if (other == null) return false;
        return safeEquals(panna, other.panna) && safeEquals(type, other.type);
    }

    private boolean safeEquals(String a, String b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }
}

