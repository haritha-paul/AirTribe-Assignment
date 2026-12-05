package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exceptions.EntityNotFoundException;
import com.airtribe.learntrack.exceptions.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

/**
 * Business rules for students: validation, lookups, updates and deactivation.
 */
public class StudentService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public StudentService(StudentRepository studentRepository, EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    /** Adds a student who has no email address. */
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        return addStudent(firstName, lastName, null, batch);
    }

    /** Adds a student. A blank email is treated as "no email". */
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        String validFirstName = InputValidator.requireNonBlank(firstName, "First name");
        String validLastName = InputValidator.requireNonBlank(lastName, "Last name");
        String validBatch = InputValidator.requireNonBlank(batch, "Batch");

        Student student;
        if (InputValidator.isBlank(email)) {
            student = new Student(IdGenerator.getNextStudentId(), validFirstName, validLastName, validBatch);
        } else {
            String validEmail = InputValidator.validateEmail(email);
            ensureEmailIsUnique(validEmail, 0);
            student = new Student(IdGenerator.getNextStudentId(), validFirstName, validLastName, validEmail, validBatch);
        }

        studentRepository.save(student);
        return student;
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }

    public List<Student> listStudents() {
        return studentRepository.findAll();
    }

    /** Lists students, optionally only the active ones. */
    public List<Student> listStudents(boolean activeOnly) {
        if (!activeOnly) {
            return listStudents();
        }
        List<Student> activeStudents = new ArrayList<>();
        for (Student student : studentRepository.findAll()) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    /**
     * Updates a student's details. Any argument that is null or blank keeps its current value.
     * The email is checked first, so a bad email leaves the student unchanged.
     */
    public Student updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);

        String newEmail = student.getEmail();
        if (!InputValidator.isBlank(email)) {
            newEmail = InputValidator.validateEmail(email);
            ensureEmailIsUnique(newEmail, id);
        }

        if (!InputValidator.isBlank(firstName)) {
            student.setFirstName(firstName.trim());
        }
        if (!InputValidator.isBlank(lastName)) {
            student.setLastName(lastName.trim());
        }
        if (!InputValidator.isBlank(batch)) {
            student.setBatch(batch.trim());
        }
        student.setEmail(newEmail);
        return student;
    }

    /** Marks the student inactive instead of deleting them, so their history is kept. */
    public Student deactivateStudent(int id) throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        if (!student.isActive()) {
            throw new InvalidInputException("Student " + id + " is already inactive.");
        }
        student.setActive(false);
        return student;
    }

    /** Permanently removes a student. Only allowed when they have no enrollments. */
    public Student removeStudent(int id) throws EntityNotFoundException, InvalidInputException {
        Student student = ensureRemovable(id);
        studentRepository.delete(student);
        return student;
    }

    /**
     * Checks that a student exists and has no enrollments, without removing them.
     * Lets the UI refuse early, before asking the user to confirm.
     */
    public Student ensureRemovable(int id) throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        if (!enrollmentRepository.findByStudentId(id).isEmpty()) {
            throw new InvalidInputException("Student " + id
                    + " has enrollments and cannot be removed. Deactivate the student instead.");
        }
        return student;
    }

    /** Throws if any other student (ignoring excludeStudentId) already uses this email. */
    private void ensureEmailIsUnique(String email, int excludeStudentId) throws InvalidInputException {
        for (Student other : studentRepository.findAll()) {
            boolean sameEmail = email.equalsIgnoreCase(other.getEmail());
            if (sameEmail && other.getId() != excludeStudentId) {
                throw new InvalidInputException("Email " + email + " is already used by student " + other.getId() + ".");
            }
        }
    }
}
