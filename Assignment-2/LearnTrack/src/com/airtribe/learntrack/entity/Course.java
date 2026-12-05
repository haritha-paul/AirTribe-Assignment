package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.enums.CourseStatus;

public class Course {

    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;

    public Course() {
    }

    /** New courses start out active. */
    public Course(int id, String courseName, String description, int durationInWeeks) {
        this(id, courseName, description, durationInWeeks, true);
    }

    public Course(int id, String courseName, String description, int durationInWeeks, boolean active) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public CourseStatus getStatus() {
        return active ? CourseStatus.ACTIVE : CourseStatus.INACTIVE;
    }

    /**
     * Approximate length in months. The (double) cast matters: without it, 6 / 4 would be
     * integer division and give 1 instead of 1.5.
     */
    public double getDurationInMonths() {
        return (double) durationInWeeks / AppConstants.WEEKS_PER_MONTH;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | %d weeks (~%.1f months) | %s | %s",
                id, courseName, durationInWeeks, getDurationInMonths(), getStatus(), description);
    }
}
