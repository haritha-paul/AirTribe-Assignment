package com.airtribe.learntrack.ui;

import java.util.Scanner;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.exceptions.InvalidInputException;
import com.airtribe.learntrack.util.InputValidator;

/**
 * Reads input from the console. Default (package-private) access: only classes in the
 * ui package need it, so it is hidden from the rest of the application.
 */
class ConsoleInput {

    private final Scanner scanner;

    ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Prints the prompt and returns the trimmed line the user typed. */
    String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            // Input stream closed (e.g. Ctrl+D / Ctrl+Z, or piped input ran out).
            System.out.println();
            System.out.println("No more input. Exiting " + AppConstants.APP_NAME + ".");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    /** Keeps asking until the user types a whole number. */
    int readInt(String prompt, String fieldName) {
        while (true) {
            String line = readLine(prompt);
            try {
                return InputValidator.parseInt(line, fieldName);
            } catch (InvalidInputException e) {
                ConsoleOutput.printError(e.getMessage() + " Please try again.");
            }
        }
    }

    boolean readYesNo(String prompt) {
        String answer = readLine(prompt + " (y/n): ");
        return answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes");
    }
}
