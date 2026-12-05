package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.constants.AppConstants;

public class Student extends Person {

    private String batch;
    private boolean active;

    public Student() {
        super();
        this.active = true;
    }

    /** Student without an email address (email is optional). */
    public Student(int id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, null, batch, true);
    }

    /** Student with an email address; new students start out active. */
    public Student(int id, String firstName, String lastName, String email, String batch) {
        this(id, firstName, lastName, email, batch, true);
    }

    public Student(int id, String firstName, String lastName, String email, String batch, boolean active) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    /** Overrides Person's version to add the batch, e.g. "Asha Rao (Batch B7)". */
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Batch " + batch + ")";
    }

    @Override
    public String toString() {
        String email = (getEmail() == null) ? AppConstants.NOT_AVAILABLE : getEmail();
        String status = active ? "Active" : "Inactive";
        return "ID: " + getId()
                + " | Name: " + getDisplayName()
                + " | Email: " + email
                + " | Status: " + status;
    }
}
