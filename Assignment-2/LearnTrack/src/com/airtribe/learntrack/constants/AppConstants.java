package com.airtribe.learntrack.constants;

/**
 * Application-wide constant values.
 * All fields are {@code public static final}: they belong to the class, not to an object,
 * and can never change.
 */
public final class AppConstants {

    public static final String APP_NAME = "LearnTrack";

    public static final int MIN_COURSE_WEEKS = 1;
    public static final int MAX_COURSE_WEEKS = 52;
    public static final int WEEKS_PER_MONTH = 4;

    /** Shown in place of a value that was not provided (for example an optional email). */
    public static final String NOT_AVAILABLE = "-";

    private AppConstants() {
        // Constants holder: no objects needed.
    }
}
