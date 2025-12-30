package de.eisner.commands;

import de.eisner.model.NumberProperty;

import java.math.BigInteger;
import java.util.List;
/**
 * Command that searches for a specific amount of numbers starting from
 * a base value that satisfy a list of inclusionary or exclusionary criteria.
 */
public class FilteredSearchCommand implements RequestCommand {
    private final BigInteger start;
    private final int targetAmount;
    private final List<String> searchCriteria;
    private final List<NumberProperty> allProperties;

    public FilteredSearchCommand(BigInteger start, int targetAmount,
                                 List<String> searchCriteria, List<NumberProperty> allProperties) {
        this.start = start;
        this.targetAmount = targetAmount;
        this.searchCriteria = searchCriteria;
        this.allProperties = allProperties;
    }
    /**
     * Iterates through numbers starting from {@code start} and checks
     * them against {@code searchCriteria} until {@code targetAmount}
     * matches are found.
     */
    @Override
    public void execute() {
        int found = 0;
        BigInteger current = start;
        System.out.println();

        while (found < targetAmount) {
            if (matchesCriteria(current)) {
                System.out.println(formatCompactRow(current, allProperties));
                found++;
            }
            current = current.add(BigInteger.ONE);
        }
        System.out.println();
    }
    /**
     * Evaluates if a number matches all specified criteria,
     * respecting negative filters (prefixed with '-').
     */
    private boolean matchesCriteria(BigInteger n) {
        for (String crit : searchCriteria) {
            boolean isNegative = crit.startsWith("-");
            String cleanName = isNegative ? crit.substring(1) : crit;

            NumberProperty prop = allProperties.stream()
                    .filter(p -> p.getName().equalsIgnoreCase(cleanName))
                    .findFirst().orElseThrow();

            boolean result = prop.test(n);
            if (isNegative && result) return false; // Must NOT have the property
            if (!isNegative && !result) return false; // MUST have the property
        }
        return true;
    }
}
