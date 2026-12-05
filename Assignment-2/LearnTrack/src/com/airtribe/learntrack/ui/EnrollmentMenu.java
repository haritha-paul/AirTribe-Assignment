package com.airtribe.learntrack.ui;

import java.util.List;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exceptions.EntityNotFoundException;
import com.airtribe.learntrack.exceptions.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

/**
 * Console screens for enrolling students and updating enrollment status.
 */
class EnrollmentMenu {

    private final EnrollmentService enrollmentService;
    private final StudentService studentService;
    private final CourseService courseService;
    private final ConsoleInput input;

    EnrollmentMenu(EnrollmentService enrollmentService,
                   StudentService studentService,
                   CourseService courseService,
                   ConsoleInput input) {
        this.enrollmentService = enrollmentService;
        this.studentService = studentService;
        this.courseService = courseService;
        this.input = input;
    }

    void show() {
        int choice;
        do {
            printOptions();
            choice = input.readInt("Choose an option: ", "Menu option");
            handleChoice(choice);
        } while (choice != MenuOptions.BACK_OR_EXIT);
    }

    private void printOptions() {
        ConsoleOutput.printHeader("Enrollment Management");
        System.out.println(MenuOptions.ENROLLMENT_ENROLL + ". Enroll a student in a course");
        System.out.println(MenuOptions.ENROLLMENT_VIEW_FOR_STUDENT + ". View enrollments for a student");
        System.out.println(MenuOptions.ENROLLMENT_VIEW_ALL + ". View all enrollments");
        System.out.println(MenuOptions.ENROLLMENT_MARK_COMPLETED + ". Mark enrollment as completed");
        System.out.println(MenuOptions.ENROLLMENT_CANCEL + ". Cancel enrollment");
        System.out.println(MenuOptions.BACK_OR_EXIT + ". Back to main menu");
    }

    private void handleChoice(int choice) {
        try {
            switch (choice) {
                case MenuOptions.ENROLLMENT_ENROLL:
                    enrollStudent();
                    break;
                case MenuOptions.ENROLLMENT_VIEW_FOR_STUDENT:
                    viewEnrollmentsForStudent();
                    break;
                case MenuOptions.ENROLLMENT_VIEW_ALL:
                    printEnrollments(enrollmentService.listEnrollments(), "No enrollments yet.");
                    break;
                case MenuOptions.ENROLLMENT_MARK_COMPLETED:
                    markCompleted();
                    break;
                case MenuOptions.ENROLLMENT_CANCEL:
                    cancelEnrollment();
                    break;
                case MenuOptions.BACK_OR_EXIT:
                    break;
                default:
                    ConsoleOutput.printOptionNotFound(choice);
            }
        } catch (EntityNotFoundException | InvalidInputException e) {
            ConsoleOutput.printError(e.getMessage());
        }
    }

    private void enrollStudent() throws EntityNotFoundException, InvalidInputException {
        List<Student> activeStudents = studentService.listStudents(true);
        List<Course> activeCourses = courseService.listCourses(true);
        if (activeStudents.isEmpty() || activeCourses.isEmpty()) {
            System.out.println("You need at least one active student and one active course before enrolling.");
            return;
        }

        System.out.println("Active students:");
        ConsoleOutput.printList(activeStudents, "");
        int studentId = input.readInt("Student ID: ", "Student ID");

        System.out.println("Active courses:");
        ConsoleOutput.printList(activeCourses, "");
        int courseId = input.readInt("Course ID: ", "Course ID");

        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        ConsoleOutput.printSuccess("Enrollment " + enrollment.getId() + " created: "
                + studentService.findStudentById(studentId).getDisplayName()
                + " -> " + courseService.findCourseById(courseId).getCourseName() + ".");
    }

    private void viewEnrollmentsForStudent() throws EntityNotFoundException {
        int studentId = input.readInt("Student ID: ", "Student ID");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
        System.out.println("Enrollments for " + studentService.findStudentById(studentId).getDisplayName() + ":");
        printEnrollments(enrollments, "  This student has no enrollments.");
    }

    private void markCompleted() throws EntityNotFoundException, InvalidInputException {
        int id = input.readInt("Enrollment ID to mark completed: ", "Enrollment ID");
        Enrollment enrollment = enrollmentService.markCompleted(id);
        ConsoleOutput.printSuccess("Enrollment " + enrollment.getId() + " is now " + enrollment.getStatus() + ".");
    }

    private void cancelEnrollment() throws EntityNotFoundException, InvalidInputException {
        int id = input.readInt("Enrollment ID to cancel: ", "Enrollment ID");
        Enrollment enrollment = enrollmentService.cancelEnrollment(id);
        ConsoleOutput.printSuccess("Enrollment " + enrollment.getId() + " is now " + enrollment.getStatus() + ".");
    }

    /** Prints enrollments with the course name added, which is easier to read than a bare ID. */
    private void printEnrollments(List<Enrollment> enrollments, String emptyMessage) {
        if (enrollments.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println("  " + enrollment + " | Course: " + courseNameFor(enrollment.getCourseId()));
        }
    }

    private String courseNameFor(int courseId) {
        try {
            return courseService.findCourseById(courseId).getCourseName();
        } catch (EntityNotFoundException e) {
            return "(unknown course)";
        }
    }
}
