package com.sanwariya999.Utility;

/**
 * Utility class for validating Patti (3-digit number) patterns
 * 
 * Patti Rules:
 * - SP (Single Patti): All 3 digits must be different (e.g., 123, 478; not 112, 111)
 * - DP (Double Patti): Exactly 2 digits same and 1 different (e.g., 112, 133, 900; not 123, 111)
 * - TP (Triple Patti): All 3 digits same (e.g., 000, 111, 777; not 112, 123)
 * 
 * Implementation Notes:
 * - All validation methods accept String input and handle leading zeros
 * - Methods return boolean indicating if pattern matches
 * - Input validation ensures 3-digit format (000-999)
 */
public class PattiValidator {

    /**
     * Validates if a number is a valid 3-digit patti (000-999)
     * 
     * @param number Input number as string (can have leading zeros)
     * @return true if valid 3-digit number, false otherwise
     */
    public static boolean isValidPatti(String number) {
        if (number == null || number.trim().isEmpty()) {
            return false;
        }
        
        // Remove any whitespace
        String cleaned = number.trim();
        
        // Must be exactly 3 digits
        if (cleaned.length() != 3) {
            return false;
        }
        
        // All characters must be digits
        for (char c : cleaned.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * Validates if a number follows SP (Single Patti) pattern
     * SP: All 3 digits must be different
     * 
     * Examples: 123, 478, 901 (valid)
     * Invalid: 112, 111, 222 (has duplicate digits)
     * 
     * @param number 3-digit number as string
     * @return true if SP pattern, false otherwise
     */
    public static boolean isSP(String number) {
        if (!isValidPatti(number)) {
            return false;
        }
        
        char d1 = number.charAt(0);
        char d2 = number.charAt(1);
        char d3 = number.charAt(2);
        
        // All three digits must be different
        return d1 != d2 && d2 != d3 && d1 != d3;
    }

    /**
     * Validates if a number follows DP (Double Patti) pattern
     * DP: Exactly 2 digits same and 1 different
     * 
     * Examples: 112, 133, 900, 221 (valid)
     * Invalid: 123 (all different), 111 (all same)
     * 
     * @param number 3-digit number as string
     * @return true if DP pattern, false otherwise
     */
    public static boolean isDP(String number) {
        if (!isValidPatti(number)) {
            return false;
        }
        
        char d1 = number.charAt(0);
        char d2 = number.charAt(1);
        char d3 = number.charAt(2);
        
        // Check if exactly 2 digits are same
        boolean case1 = (d1 == d2) && (d1 != d3); // First two same
        boolean case2 = (d1 == d3) && (d1 != d2); // First and third same
        boolean case3 = (d2 == d3) && (d2 != d1); // Last two same
        
        return case1 || case2 || case3;
    }

    /**
     * Validates if a number follows TP (Triple Patti) pattern
     * TP: All 3 digits same
     * 
     * Examples: 000, 111, 777, 999 (valid)
     * Invalid: 112, 123 (not all same)
     * 
     * @param number 3-digit number as string
     * @return true if TP pattern, false otherwise
     */
    public static boolean isTP(String number) {
        if (!isValidPatti(number)) {
            return false;
        }
        
        char d1 = number.charAt(0);
        char d2 = number.charAt(1);
        char d3 = number.charAt(2);
        
        // All three digits must be same
        return d1 == d2 && d2 == d3;
    }

    /**
     * Gets the patti type for a given number
     * 
     * @param number 3-digit number as string
     * @return "SP", "DP", "TP", or "INVALID"
     */
    public static String getPattiType(String number) {
        if (isSP(number)) {
            return "SP";
        } else if (isDP(number)) {
            return "DP";
        } else if (isTP(number)) {
            return "TP";
        } else {
            return "INVALID";
        }
    }

    /**
     * Formats a number to ensure 3-digit format with leading zeros
     * 
     * @param number Input number (can be 1-3 digits)
     * @return Formatted 3-digit string with leading zeros
     */
    public static String formatPatti(String number) {
        if (number == null || number.trim().isEmpty()) {
            return "000";
        }
        
        String cleaned = number.trim();
        
        // Remove non-digit characters
        StringBuilder digits = new StringBuilder();
        for (char c : cleaned.toCharArray()) {
            if (Character.isDigit(c)) {
                digits.append(c);
            }
        }
        
        // Take only first 3 digits
        String result = digits.toString();
        if (result.length() > 3) {
            result = result.substring(0, 3);
        }
        
        // Pad with leading zeros if needed
        while (result.length() < 3) {
            result = "0" + result;
        }
        
        return result;
    }
}

