package com.sanwariya999.Utility;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Utility class for generating valid Patti numbers from Motor Group digits
 * 
 * Motor Group: A set of digits (e.g., "12345") from which valid pannas are generated
 * 
 * Implementation Notes:
 * - Generates all possible 3-digit combinations from motor group digits
 * - Filters based on patti type (SP, DP, TP)
 * - Returns unique combinations only
 */
public class MotorGroupGenerator {

    /**
     * Generates all valid SP (Single Patti) numbers from motor group digits
     * SP: All 3 digits must be different
     * Returns only ascending order combinations (d1 < d2 < d3) to avoid duplicate permutations
     * 
     * @param motorDigits String of digits (e.g., "12345")
     * @return List of valid SP pannas (3-digit strings) in ascending order
     */
    public static List<String> generateSPPannas(String motorDigits) {
        List<String> result = new ArrayList<>();
        if (motorDigits == null || motorDigits.trim().isEmpty()) {
            return result;
        }
        
        // Extract unique digits and sort for ascending order generation
        Set<Character> digitSet = new HashSet<>();
        for (char c : motorDigits.toCharArray()) {
            if (Character.isDigit(c)) {
                digitSet.add(c);
            }
        }
        
        List<Character> digits = new ArrayList<>(digitSet);
        digits.sort(Character::compareTo);
        
        // Need at least 3 different digits for SP
        if (digits.size() < 3) {
            return result;
        }
        
        // Generate all combinations of 3 different digits in ascending order only
        for (int i = 0; i < digits.size(); i++) {
            for (int j = i + 1; j < digits.size(); j++) {
                for (int k = j + 1; k < digits.size(); k++) {
                    // Since digits are sorted, this ensures ascending order (d1 < d2 < d3)
                    String panna = "" + digits.get(i) + digits.get(j) + digits.get(k);
                    panna = PattiValidator.formatPatti(panna);
                    
                    if (PattiValidator.isSP(panna) && !result.contains(panna)) {
                        result.add(panna);
                    }
                }
            }
        }
        
        return result;
    }

    /**
     * Generates all valid DP (Double Patti) numbers from motor group digits
     * DP: Exactly 2 digits same and 1 different
     * 
     * @param motorDigits String of digits (e.g., "12345")
     * @return List of valid DP pannas (3-digit strings)
     */
    public static List<String> generateDPPannas(String motorDigits) {
        List<String> result = new ArrayList<>();
        if (motorDigits == null || motorDigits.trim().isEmpty()) {
            return result;
        }
        
        // Extract unique digits from motor group
        Set<Character> digitSet = new HashSet<>();
        for (char c : motorDigits.toCharArray()) {
            if (Character.isDigit(c)) {
                digitSet.add(c);
            }
        }
        
        // Convert to array
        Character[] digits = digitSet.toArray(new Character[0]);
        
        // Need at least 2 different digits for DP
        if (digits.length < 2) {
            return result;
        }
        
        // Generate DP patterns: exactly 2 same, 1 different
        for (int i = 0; i < digits.length; i++) {
            char sameDigit = digits[i];
            for (int j = 0; j < digits.length; j++) {
                if (i != j) {
                    char diffDigit = digits[j];
                    // Patterns: XXY, XYX, YXX
                    String panna1 = "" + sameDigit + sameDigit + diffDigit;
                    String panna2 = "" + sameDigit + diffDigit + sameDigit;
                    String panna3 = "" + diffDigit + sameDigit + sameDigit;
                    
                    addIfValid(result, panna1);
                    addIfValid(result, panna2);
                    addIfValid(result, panna3);
                }
            }
        }
        
        return result;
    }

    /**
     * Generates all valid TP (Triple Patti) numbers from motor group digits
     * TP: All 3 digits same
     * 
     * @param motorDigits String of digits (e.g., "12345")
     * @return List of valid TP pannas (3-digit strings)
     */
    public static List<String> generateTPPannas(String motorDigits) {
        List<String> result = new ArrayList<>();
        if (motorDigits == null || motorDigits.trim().isEmpty()) {
            return result;
        }
        
        // Extract unique digits from motor group
        Set<Character> digitSet = new HashSet<>();
        for (char c : motorDigits.toCharArray()) {
            if (Character.isDigit(c)) {
                digitSet.add(c);
            }
        }
        
        // TP: All 3 digits same, so just repeat each digit 3 times
        for (Character digit : digitSet) {
            String panna = "" + digit + digit + digit;
            addIfValid(result, panna);
        }
        
        return result;
    }

    /**
     * Checks if a number can be formed from motor group digits
     * 
     * @param number 3-digit number to check
     * @param motorDigits Motor group digits
     * @return true if all digits of number are in motor group
     */
    public static boolean isNumberFromMotorGroup(String number, String motorDigits) {
        if (number == null || motorDigits == null || number.length() != 3) {
            return false;
        }
        
        // Create set of motor digits
        Set<Character> motorSet = new HashSet<>();
        for (char c : motorDigits.toCharArray()) {
            if (Character.isDigit(c)) {
                motorSet.add(c);
            }
        }
        
        // Check if all digits of number are in motor group
        for (char c : number.toCharArray()) {
            if (!motorSet.contains(c)) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * Adds a panna to list if valid and not already present
     * 
     * @param list List to add to
     * @param panna Panna string to add
     */
    private static void addIfValid(List<String> list, String panna) {
        if (panna != null && panna.length() == 3 && !list.contains(panna)) {
            list.add(panna);
        }
    }

    /**
     * Validates motor group format
     * 
     * @param motorDigits Motor group string
     * @return true if valid (contains only digits, length >= 3)
     */
    public static boolean isValidMotorGroup(String motorDigits) {
        if (motorDigits == null || motorDigits.trim().isEmpty()) {
            return false;
        }
        
        String cleaned = motorDigits.trim();
        
        // Must contain only digits
        for (char c : cleaned.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        
        // Should have at least 3 digits for meaningful generation
        Set<Character> uniqueDigits = new HashSet<>();
        for (char c : cleaned.toCharArray()) {
            uniqueDigits.add(c);
        }
        
        return uniqueDigits.size() >= 3;
    }

    /**
     * Gets SP (Single Patti) pannas for a given digit from predefined chart
     * Uses digit-wise chart lookup, NOT mathematical generation
     * 
     * @param digit Single digit (0-9) as character
     * @return List of SP pannas from chart for that digit
     */
    public static List<String> generateSPPannasFromDigit(char digit) {
        if (!Character.isDigit(digit)) {
            return new ArrayList<>();
        }
        
        // Use chart-based lookup instead of mathematical generation
        return SPDPTPChart.getSpPannasForDigit(String.valueOf(digit));
    }

    /**
     * Gets DP (Double Patti) pannas for a given digit from predefined chart
     * Uses digit-wise chart lookup, NOT mathematical generation
     * 
     * @param digit Single digit (0-9) as character
     * @return List of DP pannas from chart for that digit
     */
    public static List<String> generateDPPannasFromDigit(char digit) {
        if (!Character.isDigit(digit)) {
            return new ArrayList<>();
        }
        
        // Use chart-based lookup instead of mathematical generation
        return SPDPTPChart.getDpPannasForDigit(String.valueOf(digit));
    }

    /**
     * Gets TP (Triple Patti) pannas for a given digit from predefined chart
     * Uses digit-wise chart lookup (usually just ddd)
     * 
     * @param digit Single digit (0-9) as character
     * @return List containing TP panna (ddd) from chart
     */
    public static List<String> generateTPPannasFromDigit(char digit) {
        if (!Character.isDigit(digit)) {
            return new ArrayList<>();
        }
        
        // Use chart-based lookup instead of mathematical generation
        return SPDPTPChart.getTpPannasForDigit(String.valueOf(digit));
    }
}

