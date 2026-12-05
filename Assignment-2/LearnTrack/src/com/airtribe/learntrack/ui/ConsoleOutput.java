package com.airtribe.learntrack.ui;

import java.util.List;

/**
 * Shared printing helpers for the menus, so every screen looks the same.
 */
final class ConsoleOutput {

    private ConsoleOutput() {
        // Utility class: only static methods.
    }

    static void printHeader(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }

    static void printSuccess(String message) {
        System.out.println("[OK] " + message);
    }

    static void printError(String message) {
        System.out.println("[ERROR] " + message);
    }

    static void printOptionNotFound(int choice) {
        printError("Option " + choice + " not found. Please choose a number from the menu.");
    }

    /** Prints each item on its own line, or the message if the list is empty. */
    static void printList(List<?> items, String emptyMessage) {
        if (items.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Object item : items) {
            System.out.println("  " + item);
        }
    }
}
