package de.eisner.model;

import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
/**
 * Implementation of {@link NumberProperty} containing the logic for
 * various mathematical properties such as Buzz, Duck, Palindromic, etc.
 * Uses {@link java.util.function.Predicate} to store the calculation logic.
 */
public enum NumberPropertyChecker implements NumberProperty {
    BUZZ("buzz", n -> {
        BigInteger seven = BigInteger.valueOf(7);
        return n.mod(seven).equals(BigInteger.ZERO) || n.mod(BigInteger.TEN).equals(seven);
    }),
    DUCK("duck", n ->
            n.toString().indexOf("0") > 0
    ),
    PALINDROMIC("palindromic", n -> {
        String s = n.toString();
        return s.contentEquals(new StringBuilder(s).reverse());
    }),
    GAPFUL("gapful", n -> {
        String s = n.toString();
        if (s.length() <= 2) return false;
        return n.mod(new BigInteger(s.charAt(0) +
                String.valueOf(s.charAt(s.length() - 1)))).equals(BigInteger.ZERO);
    }),
    SPY("spy", n -> {
        long sum = 0;
        long product = 1;
        for (char c : n.toString().toCharArray()) {
            int digit = Character.getNumericValue(c);
            sum += digit;
            product *= digit;
        }
        return sum == product;
    }),
    SQUARE("square", n -> {
        BigInteger sqrt = n.sqrt();
        return sqrt.multiply(sqrt).equals(n);
    }),
    SUNNY("sunny", n -> {
        BigInteger next = n.add(BigInteger.ONE);
        BigInteger sqrt = next.sqrt();
        return sqrt.multiply(sqrt).equals(next);
    }),
    JUMPING("jumping", n -> {
        String s = n.toString();
        if (s.length() == 1) return true;

        for (int i = 0; i < s.length() - 1; i++) {
            int d1 = Character.getNumericValue(s.charAt(i));
            int d2 = Character.getNumericValue(s.charAt(i + 1));
            if (Math.abs(d1 - d2) != 1) return false;
        }

        return true;
    }),
    HAPPY("happy", NumberPropertyChecker::isHappy),
    SAD("sad", n -> !isHappy(n)),
    EVEN("even", n -> n.remainder(BigInteger.TWO).equals(BigInteger.ZERO)),
    ODD("odd", n -> !n.remainder(BigInteger.TWO).equals(BigInteger.ZERO))
    ;


    private final String name;
    private final Predicate<BigInteger> test;

    NumberPropertyChecker(String name, Predicate<BigInteger> test) {
        this.name = name;
        this.test = test;
    }

    /**
     * Determines if a number is a "Happy" number by recursively
     * summing the squares of its digits.
     * @param n The number to check.
     * @return true if the sequence reaches 1.
     */
    private static boolean isHappy(BigInteger n) {
        Set<BigInteger> seen = new HashSet<>();
        while (!n.equals(BigInteger.ONE) && !seen.contains(n)) {
            seen.add(n);
            BigInteger sum = BigInteger.ZERO;
            for (char c : n.toString().toCharArray()) {
                int digit = Character.getNumericValue(c);
                sum = sum.add(BigInteger.valueOf((long) digit * digit));
            }
            n = sum;
        }
        return n.equals(BigInteger.ONE);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean test(BigInteger number) {
        return test.test(number);
    }
}
