package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exceptions.EntityNotFoundException;
import com.airtribe.learntrack.exceptions.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;

/**
 * Console screens for managing courses.
 */
class CourseMenu {

    private final CourseService courseService;
    private final ConsoleInput input;

    CourseMenu(CourseService courseService, ConsoleInput input) {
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
        ConsoleOutput.printHeader("Course Management");
        System.out.println(MenuOptions.COURSE_ADD + ". Add new course");
        System.out.println(MenuOptions.COURSE_VIEW_ALL + ". View all courses");
        System.out.println(MenuOptions.COURSE_ACTIVATE + ". Activate course");
        System.out.println(MenuOptions.COURSE_DEACTIVATE + ". Deactivate course");
        System.out.println(MenuOptions.BACK_OR_EXIT + ". Back to main menu");
    }

    private void handleChoice(int choice) {
        try {
            switch (choice) {
                case MenuOptions.COURSE_ADD:
                    addCourse();
                    break;
                case MenuOptions.COURSE_VIEW_ALL:
                    viewAllCourses();
                    break;
                case MenuOptions.COURSE_ACTIVATE:
                    activateCourse();
                    break;
                case MenuOptions.COURSE_DEACTIVATE:
                    deactivateCourse();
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

    private void addCourse() throws InvalidInputException {
        String name = input.readLine("Course name: ");
        String description = input.readLine("Description (optional): ");
        int weeks = input.readInt("Duration in weeks: ", "Duration in weeks");

        Course course = courseService.addCourse(name, description, weeks);
        ConsoleOutput.printSuccess("Added course '" + course.getCourseName() + "' with ID " + course.getId() + ".");
    }

    private void viewAllCourses() {
        ConsoleOutput.printList(courseService.listCourses(), "No courses yet. Add one first.");
    }

    private void activateCourse() throws EntityNotFoundException, InvalidInputException {
        int id = input.readInt("Course ID to activate: ", "Course ID");
        Course course = courseService.activateCourse(id);
        ConsoleOutput.printSuccess("'" + course.getCourseName() + "' is now ACTIVE.");
    }

    private void deactivateCourse() throws EntityNotFoundException, InvalidInputException {
        int id = input.readInt("Course ID to deactivate: ", "Course ID");
        Course course = courseService.deactivateCourse(id);
        ConsoleOutput.printSuccess("'" + course.getCourseName() + "' is now INACTIVE.");
    }
}
