package com.airtribe.learntrack;

import java.util.Scanner;

import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.ui.MainMenu;

/**
 * Entry point. Creates the repositories and services, connects them,
 * and starts the console menu.
 */
public class Main {

    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

        StudentService studentService = new StudentService(studentRepository, enrollmentRepository);
        CourseService courseService = new CourseService(courseRepository);
        EnrollmentService enrollmentService =
                new EnrollmentService(enrollmentRepository, studentService, courseService);

        Scanner scanner = new Scanner(System.in);
        MainMenu mainMenu = new MainMenu(studentService, courseService, enrollmentService, scanner);
        mainMenu.start();
        scanner.close();
    }
}
