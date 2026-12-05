package com.airtribe.learntrack.exceptions;

/**
 * Thrown when a Student, Course or Enrollment with the requested ID does not exist.
 */
public class EntityNotFoundException extends Exception {

    private static final long serialVersionUID = 1L;

    public EntityNotFoundException(String message) {
        super(message);
    }

    /** Builds a standard message such as "Student with ID 1005 was not found." */
    public EntityNotFoundException(String entityName, int id) {
        super(entityName + " with ID " + id + " was not found.");
    }
}
