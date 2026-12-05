package com.airtribe.learntrack.exceptions;

/**
 * Thrown when input is missing or badly formatted, or when a requested action
 * is not allowed (for example enrolling an inactive student).
 */
public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    public InvalidInputException(String message) {
        super(message);
    }
}
