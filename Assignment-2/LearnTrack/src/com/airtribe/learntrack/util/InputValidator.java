package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exceptions.InvalidInputException;

/**
 * Small, reusable checks for user input. Every method is static, so callers use
 * {@code InputValidator.parseInt(...)} without creating an object.
 */
public final class InputValidator {

    private InputValidator() {
        // Utility class: only static methods, no objects needed.
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /** Converts text to an int, turning a NumberFormatException into a friendly message. */
    public static int parseInt(String input, String fieldName) throws InvalidInputException {
        if (isBlank(input)) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException(fieldName + " must be a whole number, but got '" + input.trim() + "'.");
        }
    }

    /** Returns the trimmed value, or throws if it is null or blank. */
    public static String requireNonBlank(String value, String fieldName) throws InvalidInputException {
        if (isBlank(value)) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public static int requireInRange(int value, int min, int max, String fieldName) throws InvalidInputException {
        if (value < min || value > max) {
            throw new InvalidInputException(fieldName + " must be between " + min + " and " + max + ", but got " + value + ".");
        }
        return value;
    }

    /**
     * A deliberately simple email check: exactly one '@', something before it,
     * and a '.' somewhere after the domain's first character, with no spaces.
     */
    public static String validateEmail(String email) throws InvalidInputException {
        String trimmed = requireNonBlank(email, "Email");
        int atIndex = trimmed.indexOf('@');
        int lastDotIndex = trimmed.lastIndexOf('.');

        boolean hasSingleAt = atIndex > 0 && atIndex == trimmed.lastIndexOf('@');
        boolean hasDotInDomain = lastDotIndex > atIndex + 1 && lastDotIndex < trimmed.length() - 1;
        boolean hasNoSpaces = !trimmed.contains(" ");

        if (!hasSingleAt || !hasDotInDomain || !hasNoSpaces) {
            throw new InvalidInputException("'" + trimmed + "' is not a valid email address.");
        }
        return trimmed;
    }
}
