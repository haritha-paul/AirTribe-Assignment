package com.airtribe.learntrack.entity;

/**
 * A second kind of Person. It is not wired into the menus yet; it exists to show that
 * one base class can be reused by several subclasses, each with its own getDisplayName().
 */
public class Trainer extends Person {

    private String expertise;

    public Trainer(int id, String firstName, String lastName, String email, String expertise) {
        super(id, firstName, lastName, email);
        this.expertise = expertise;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    /** Overrides Person's version, e.g. "Trainer Ravi Kumar - Java". */
    @Override
    public String getDisplayName() {
        return "Trainer " + super.getDisplayName() + " - " + expertise;
    }
}
