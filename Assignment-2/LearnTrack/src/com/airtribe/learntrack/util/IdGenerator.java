package com.airtribe.learntrack.util;

/**
 * Hands out unique IDs for every entity type.
 * The counters are {@code static}: there is exactly one copy of each counter for the whole
 * program, shared by every caller, so two students can never get the same ID.
 */
public final class IdGenerator {

    private static int studentIdCounter = 1000;
    private static int trainerIdCounter = 5000;
    private static int courseIdCounter = 100;
    private static int enrollmentIdCounter = 0;

    private IdGenerator() {
        // Utility class: only static methods, no objects needed.
    }

    public static int getNextStudentId() {
        studentIdCounter++;
        return studentIdCounter;
    }

    public static int getNextTrainerId() {
        trainerIdCounter++;
        return trainerIdCounter;
    }

    public static int getNextCourseId() {
        courseIdCounter++;
        return courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        enrollmentIdCounter++;
        return enrollmentIdCounter;
    }
}
