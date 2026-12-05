package com.airtribe.learntrack.constants;

/**
 * Menu option numbers used by the console UI.
 * Because these are compile-time constants, they can be used as {@code case} labels in a switch.
 */
public final class MenuOptions {

    /** "Exit" on the main menu and "Back" on every sub-menu. */
    public static final int BACK_OR_EXIT = 0;

    // Main menu
    public static final int STUDENT_MANAGEMENT = 1;
    public static final int COURSE_MANAGEMENT = 2;
    public static final int ENROLLMENT_MANAGEMENT = 3;

    // Student menu
    public static final int STUDENT_ADD = 1;
    public static final int STUDENT_VIEW_ALL = 2;
    public static final int STUDENT_SEARCH_BY_ID = 3;
    public static final int STUDENT_UPDATE = 4;
    public static final int STUDENT_DEACTIVATE = 5;
    public static final int STUDENT_REMOVE = 6;

    // Course menu
    public static final int COURSE_ADD = 1;
    public static final int COURSE_VIEW_ALL = 2;
    public static final int COURSE_ACTIVATE = 3;
    public static final int COURSE_DEACTIVATE = 4;

    // Enrollment menu
    public static final int ENROLLMENT_ENROLL = 1;
    public static final int ENROLLMENT_VIEW_FOR_STUDENT = 2;
    public static final int ENROLLMENT_VIEW_ALL = 3;
    public static final int ENROLLMENT_MARK_COMPLETED = 4;
    public static final int ENROLLMENT_CANCEL = 5;

    private MenuOptions() {
        // Constants holder: no objects needed.
    }
}
