package de.eisner.validation;

import java.math.BigInteger;
/**
 * Utility class providing static methods to validate user input strings.
 * Ensures that parameters are numeric and follow the domain rules
 * (e.g., natural numbers).
 */
public class InputValidator {
    private InputValidator() {}
    /**
     * Checks if a string consists only of digits.
     * @param s The string to check.
     * @return true if the string is numeric.
     */
    public static boolean isNumeric(String s) {
        return s != null && s.matches("\\d+");
    }

    public static boolean isValidFirstParam(String s) {
       return isNumeric(s);
    }
    /**
     * Validates if the second parameter (count) is a positive natural number.
     * @param s The string representing the count.
     * @return true if s > 0.
     */
    public static boolean isValidSecondParam(String s) {
        if (!isNumeric(s)) return false;
        BigInteger n = new BigInteger(s);

        return n.compareTo(BigInteger.ZERO) > 0;
    }

    public static boolean isInputEmpty(String s) {
        return s.isEmpty();
    }

    public static boolean isInputZero(String s) {
        return "0".equals(s);
    }
}
