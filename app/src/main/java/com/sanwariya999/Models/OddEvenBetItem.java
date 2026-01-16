package com.sanwariya999.Models;

/**
 * Model for Odd/Even bets.
 * Each item stores the choice (ODD/EVEN), points, and session (OPEN/CLOSE).
 */
public class OddEvenBetItem {
    private String choice;
    private String points;
    private String session; // OPEN or CLOSE

    public OddEvenBetItem() {
    }

    public OddEvenBetItem(String choice, String points, String session) {
        this.choice = choice;
        this.points = points;
        this.session = session;
    }

    public String getChoice() {
        return choice;
    }

    public void setChoice(String choice) {
        this.choice = choice;
    }

    public String getPoints() {
        return points;
    }

    public void setPoints(String points) {
        this.points = points;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }

    /**
     * Duplicate definition: same choice + same session.
     */
    public boolean isDuplicate(OddEvenBetItem other) {
        if (other == null) return false;
        return safeEquals(choice, other.choice) && safeEquals(session, other.session);
    }

    private boolean safeEquals(String a, String b) {
        return a != null && a.equalsIgnoreCase(b);
    }
}

