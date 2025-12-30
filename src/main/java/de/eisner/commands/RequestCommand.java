package de.eisner.commands;

import de.eisner.model.NumberProperty;

import java.math.BigInteger;
import java.util.List;

/**
 * Command interface for the different types of user requests.
 * Part of the Command Design Pattern.
 */
public interface RequestCommand {
    /** Executes the logic and prints results to the console. */
    void execute();
    /**
     * Helper to format a single line showing a number and all its
     * active properties.
     */
    default String formatCompactRow(BigInteger number, List<NumberProperty> allProperties) {
        List<String> activeProperties = allProperties.stream()
                .filter(p -> p.test(number))
                .map(NumberProperty::getName)
                .toList();

        return String.format("%14d is %s", number, String.join(", ", activeProperties));
    }
}
