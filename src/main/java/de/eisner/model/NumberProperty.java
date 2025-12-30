package de.eisner.model;

import java.math.BigInteger;
/**
 * Represents a mathematical property of a number.
 */
public interface NumberProperty {
    /** @return The name of the property (e.g., "BUZZ"). */
    String getName();
    /**
     * Tests if the given number satisfies this property.
     * @param number The BigInteger to evaluate.
     * @return true if the number has the property.
     */
    boolean test(BigInteger number);
}
