package de.eisner.commands;

import de.eisner.model.NumberProperty;

import java.math.BigInteger;
import java.util.List;

/**
 * Command to display properties for a range of consecutive numbers.
 * This is used when the user provides two parameters: a starting value and a count.
 */
public class ListNumberCommand implements RequestCommand {
    private final List<NumberProperty> properties;
    private final BigInteger start;
    private final int count;

    public ListNumberCommand(BigInteger start, int count, List<NumberProperty> properties) {
        this.start = start;
        this.count = count;
        this.properties = properties;
    }

    /**
     * Executes the command by iterating through a sequence of numbers
     * starting from {@code start} for {@code count} iterations,
     * printing each number's properties in a compact, single-line format.
     */
    @Override
    public void execute() {
        for (int i = 0; i < count; i++) {
            BigInteger current = start.add(BigInteger.valueOf(i));
            System.out.println(formatCompactRow(current, properties));
        }
        System.out.println();
    }
}
