package de.eisner;

import de.eisner.commands.RequestCommand;
import de.eisner.factory.CommandFactory;
import de.eisner.validation.InputValidator;

import java.util.Scanner;
/**
 * The main entry point of the "Amazing Numbers" application.
 * This class handles the user interface loop, processes input strings,
 * and coordinates between input validation and command execution.
 */
public class AmazingNumberApp {
    /**
     * Starts the interactive console loop. It reads user input,
     * validates the format, and uses the {@link CommandFactory} to
     * execute the appropriate logic.
     */
    public static void run() {
        Scanner scanner = new Scanner(System.in);

        printHeader();

        while (true) {
            System.out.print("Enter a request: ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (InputValidator.isInputEmpty(input)) {
                printInstructions();
                continue;
            }

            String[] parts = input.split("\\s+");
            if (InputValidator.isInputZero(parts[0])) {
                System.out.println("\nGoodbye!");
                break;
            }

            if (!InputValidator.isValidFirstParam(parts[0])) {
                System.out.println("\nThe first parameter should be a natural number or zero.\n");
                continue;
            }

            if (parts.length >= 2 && !InputValidator.isValidSecondParam(parts[1])) {
                System.out.println("\nThe second parameter should be a natural number.\n");
                continue;
            }

            RequestCommand command = CommandFactory.create(parts);
            if (command != null) {
                command.execute();
            }
        }

        scanner.close();
    }

    private static void printHeader() {
        System.out.println("Welcome to Amazing Numbers!");
        printInstructions();
    }

    private static void printInstructions() {
        System.out.print("""
                
                Supported requests:
                - enter a natural number to know its properties;
                - enter two natural numbers to obtain the properties of the list:
                  * the first parameter represents a starting number;
                  * the second parameter shows how many consecutive numbers are to be printed;
                - two natural numbers and properties to search for;
                - a property preceded by minus must not be present in numbers;
                - separate the parameters with one space;
                - enter 0 to exit.
                
                """);
    }
}
