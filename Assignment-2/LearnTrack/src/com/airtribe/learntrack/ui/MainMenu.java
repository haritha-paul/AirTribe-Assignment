package com.airtribe.learntrack.ui;

import java.util.Scanner;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

/**
 * Top-level console menu. It only shows options, reads the choice and hands off
 * to the matching sub-menu; all business logic lives in the service classes.
 */
public class MainMenu {

    private final StudentMenu studentMenu;
    private final CourseMenu courseMenu;
    private final EnrollmentMenu enrollmentMenu;
    private final ConsoleInput input;

    public MainMenu(StudentService studentService,
                    CourseService courseService,
                    EnrollmentService enrollmentService,
                    Scanner scanner) {
        this.input = new ConsoleInput(scanner);
        this.studentMenu = new StudentMenu(studentService, input);
        this.courseMenu = new CourseMenu(courseService, input);
        this.enrollmentMenu = new EnrollmentMenu(enrollmentService, studentService, courseService, input);
    }

    public void start() {
        System.out.println("Welcome to " + AppConstants.APP_NAME + " - Student & Course Management");

        boolean running = true;
        while (running) {
            printOptions();
            int choice = input.readInt("Choose an option: ", "Menu option");

            switch (choice) {
                case MenuOptions.STUDENT_MANAGEMENT:
                    studentMenu.show();
                    break;
                case MenuOptions.COURSE_MANAGEMENT:
                    courseMenu.show();
                    break;
                case MenuOptions.ENROLLMENT_MANAGEMENT:
                    enrollmentMenu.show();
                    break;
                case MenuOptions.BACK_OR_EXIT:
                    running = false;
                    break;
                default:
                    ConsoleOutput.printOptionNotFound(choice);
            }
        }
        System.out.println("Goodbye from " + AppConstants.APP_NAME + "!");
    }

    private void printOptions() {
        ConsoleOutput.printHeader(AppConstants.APP_NAME + " Main Menu");
        System.out.println(MenuOptions.STUDENT_MANAGEMENT + ". Student Management");
        System.out.println(MenuOptions.COURSE_MANAGEMENT + ". Course Management");
        System.out.println(MenuOptions.ENROLLMENT_MANAGEMENT + ". Enrollment Management");
        System.out.println(MenuOptions.BACK_OR_EXIT + ". Exit");
    }
}
