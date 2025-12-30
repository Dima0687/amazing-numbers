package de.eisner.commands;

import de.eisner.model.NumberProperty;

import java.math.BigInteger;
import java.util.List;

/**
 * Command to display all available mathematical properties for a single specific number.
 * This is used when the user provides only one parameter.
 */
public class SingleNumberCommand implements RequestCommand {
    private final List<NumberProperty> properties;
    private final BigInteger number;

    public SingleNumberCommand(BigInteger number, List<NumberProperty> properties) {
        this.number = number;
        this.properties = properties;
    }
    /**
     * Executes the command by iterating through all known properties
     * and printing a detailed vertical list showing whether the
     * number satisfies each property.
     */
    @Override
    public void execute() {
        System.out.printf("%nProperties of %,d%n", number);
        for (NumberProperty property : properties) {
            System.out.printf("%12s: %b%n", property.getName(), property.test(number));
        }
        System.out.println();
    }
}
