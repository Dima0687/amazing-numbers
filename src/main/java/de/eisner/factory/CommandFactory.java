package de.eisner.factory;


import de.eisner.commands.FilteredSearchCommand;
import de.eisner.commands.ListNumberCommand;
import de.eisner.commands.RequestCommand;
import de.eisner.commands.SingleNumberCommand;
import de.eisner.model.NumberProperty;
import de.eisner.model.NumberPropertyChecker;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * A factory class responsible for parsing processed user input and
 * creating the corresponding {@link RequestCommand} instance.
 * It also handles complex validation like mutually exclusive properties.
 */
public class CommandFactory {
    private static final List<NumberProperty> allProperties = List.of(NumberPropertyChecker.values());
    private static final List<Set<String>> EXCLUSIVE_PAIRS = List.of(
            Set.of("EVEN", "ODD"), Set.of("-EVEN", "-ODD"),
            Set.of("DUCK", "SPY"), Set.of("SUNNY", "SQUARE"),
            Set.of("HAPPY", "SAD"), Set.of("-HAPPY", "-SAD")
    );
    private CommandFactory() {}
    /**
     * Creates a specific command based on the number of arguments provided.
     * Performs exclusivity checks (e.g., ODD vs EVEN).
     * @param parts The split user input array.
     * @return A RequestCommand or null if the input contains logical errors.
     */
    public static RequestCommand create(String[] parts) {
        BigInteger start = new BigInteger(parts[0]);
        if (parts.length == 1)  return new SingleNumberCommand(start, allProperties);

        int count = Integer.parseInt(parts[1]);
        if (parts.length == 2) return new ListNumberCommand(start, count, allProperties);

        List<String> propertyInputs = Arrays.stream(parts)
                .skip(2)
                .map(String::toUpperCase)
                .distinct()
                .toList();

        List<String> invalid = propertyInputs.stream()
                .filter(name -> {
                    String clean = name.startsWith("-") ? name.substring(1) : name;
                    return allProperties.stream()
                            .noneMatch(p -> p.getName().equalsIgnoreCase(clean));
                })
                .toList();

        if (!invalid.isEmpty()) {
            printPropertyError(invalid);
            return null;
        }

        String conflict = checkExclusivity(propertyInputs);
        if (conflict != null) {
            System.out.printf("%nThe request contains mutually exclusive properties: %s%n" +
                    "There are no numbers with these properties.%n%n", conflict);
            return null;
        }

        return new FilteredSearchCommand(start, count, propertyInputs, allProperties);
    }

    private static String checkExclusivity(List<String> inputs) {
        for (Set<String> pair : EXCLUSIVE_PAIRS) {
            if (inputs.containsAll(pair)) {
                return pair.toString();
            }
        }
        for (String s : inputs) {
            if (!s.startsWith("-") && inputs.contains("-" + s)) {
                return "[" + s + ", -" + s + "]";
            }
        }
        return null;
    }

    private static void printPropertyError(List<String> invalid) {
        String label = invalid.size() > 1 ? "properties" : "property";
        List<String> allNames = allProperties.stream()
                .map(p -> p.getName().toUpperCase())
                .toList();
        System.out.printf("%nThe %s %s %s wrong.%nAvailable properties: %s%n%n",
                label, invalid, invalid.size() > 1 ? "are" : "is", allNames);
    }
}
