package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exceptions.EntityNotFoundException;
import com.airtribe.learntrack.exceptions.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

/**
 * Business rules for enrolling students in courses and changing enrollment status.
 */
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enrolls a student in a course. Both must exist and be active, and the student
     * must not already have an ACTIVE enrollment in the same course.
     */
    public Enrollment enrollStudent(int studentId, int courseId) throws EntityNotFoundException, InvalidInputException {
        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (!student.isActive()) {
            throw new InvalidInputException("Student " + studentId + " is inactive and cannot be enrolled.");
        }
        if (!course.isActive()) {
            throw new InvalidInputException("Course " + courseId + " is inactive and is not accepting enrollments.");
        }
        if (hasActiveEnrollment(studentId, courseId)) {
            throw new InvalidInputException("Student " + studentId + " is already enrolled in course " + courseId + ".");
        }

        Enrollment enrollment = new Enrollment(IdGenerator.getNextEnrollmentId(), studentId, courseId);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public Enrollment findEnrollmentById(int id) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment", id);
        }
        return enrollment;
    }

    /** All enrollments of one student. Throws if the student does not exist. */
    public List<Enrollment> getEnrollmentsForStudent(int studentId) throws EntityNotFoundException {
        studentService.findStudentById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> listEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment markCompleted(int enrollmentId) throws EntityNotFoundException, InvalidInputException {
        return changeStatus(enrollmentId, EnrollmentStatus.COMPLETED);
    }

    public Enrollment cancelEnrollment(int enrollmentId) throws EntityNotFoundException, InvalidInputException {
        return changeStatus(enrollmentId, EnrollmentStatus.CANCELLED);
    }

    /** Only an ACTIVE enrollment can move to COMPLETED or CANCELLED. */
    private Enrollment changeStatus(int enrollmentId, EnrollmentStatus newStatus)
            throws EntityNotFoundException, InvalidInputException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (!enrollment.isActive()) {
            throw new InvalidInputException("Enrollment " + enrollmentId + " is already " + enrollment.getStatus()
                    + "; only ACTIVE enrollments can be changed.");
        }
        enrollment.setStatus(newStatus);
        return enrollment;
    }

    private boolean hasActiveEnrollment(int studentId, int courseId) {
        for (Enrollment enrollment : enrollmentRepository.findByStudentId(studentId)) {
            if (enrollment.getCourseId() == courseId && enrollment.isActive()) {
                return true;
            }
        }
        return false;
    }
}
