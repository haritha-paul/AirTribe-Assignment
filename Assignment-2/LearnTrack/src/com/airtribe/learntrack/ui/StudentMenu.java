package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exceptions.EntityNotFoundException;
import com.airtribe.learntrack.exceptions.InvalidInputException;
import com.airtribe.learntrack.service.StudentService;

/**
 * Console screens for managing students.
 */
class StudentMenu {

    private final StudentService studentService;
    private final ConsoleInput input;

    StudentMenu(StudentService studentService, ConsoleInput input) {
        this.studentService = studentService;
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
        ConsoleOutput.printHeader("Student Management");
        System.out.println(MenuOptions.STUDENT_ADD + ". Add new student");
        System.out.println(MenuOptions.STUDENT_VIEW_ALL + ". View all students");
        System.out.println(MenuOptions.STUDENT_SEARCH_BY_ID + ". Search student by ID");
        System.out.println(MenuOptions.STUDENT_UPDATE + ". Update student details");
        System.out.println(MenuOptions.STUDENT_DEACTIVATE + ". Deactivate student");
        System.out.println(MenuOptions.STUDENT_REMOVE + ". Remove student (only if never enrolled)");
        System.out.println(MenuOptions.BACK_OR_EXIT + ". Back to main menu");
    }

    private void handleChoice(int choice) {
        try {
            switch (choice) {
                case MenuOptions.STUDENT_ADD:
                    addStudent();
                    break;
                case MenuOptions.STUDENT_VIEW_ALL:
                    viewAllStudents();
                    break;
                case MenuOptions.STUDENT_SEARCH_BY_ID:
                    searchStudentById();
                    break;
                case MenuOptions.STUDENT_UPDATE:
                    updateStudent();
                    break;
                case MenuOptions.STUDENT_DEACTIVATE:
                    deactivateStudent();
                    break;
                case MenuOptions.STUDENT_REMOVE:
                    removeStudent();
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

    private void addStudent() throws InvalidInputException {
        String firstName = input.readLine("First name: ");
        String lastName = input.readLine("Last name: ");
        String email = input.readLine("Email (optional, press Enter to skip): ");
        String batch = input.readLine("Batch: ");

        Student student;
        if (email.isEmpty()) {
            student = studentService.addStudent(firstName, lastName, batch);
        } else {
            student = studentService.addStudent(firstName, lastName, email, batch);
        }
        ConsoleOutput.printSuccess("Added " + student.getDisplayName() + " with ID " + student.getId() + ".");
    }

    private void viewAllStudents() {
        ConsoleOutput.printList(studentService.listStudents(), "No students yet. Add one first.");
    }

    private void searchStudentById() throws EntityNotFoundException {
        int id = input.readInt("Student ID: ", "Student ID");
        System.out.println("  " + studentService.findStudentById(id));
    }

    private void updateStudent() throws EntityNotFoundException, InvalidInputException {
        int id = input.readInt("Student ID: ", "Student ID");
        Student current = studentService.findStudentById(id);
        System.out.println("  Current: " + current);
        System.out.println("  Press Enter on any field to keep its current value.");

        String firstName = input.readLine("First name [" + current.getFirstName() + "]: ");
        String lastName = input.readLine("Last name [" + current.getLastName() + "]: ");
        String currentEmail = (current.getEmail() == null) ? AppConstants.NOT_AVAILABLE : current.getEmail();
        String email = input.readLine("Email [" + currentEmail + "]: ");
        String batch = input.readLine("Batch [" + current.getBatch() + "]: ");

        Student updated = studentService.updateStudent(id, firstName, lastName, email, batch);
        ConsoleOutput.printSuccess("Updated: " + updated);
    }

    private void deactivateStudent() throws EntityNotFoundException, InvalidInputException {
        int id = input.readInt("Student ID to deactivate: ", "Student ID");
        Student student = studentService.deactivateStudent(id);
        ConsoleOutput.printSuccess(student.getDisplayName() + " is now inactive.");
    }

    private void removeStudent() throws EntityNotFoundException, InvalidInputException {
        int id = input.readInt("Student ID to remove: ", "Student ID");
        Student student = studentService.ensureRemovable(id);
        if (!input.readYesNo("Permanently remove " + student.getDisplayName() + "?")) {
            System.out.println("Removal cancelled.");
            return;
        }
        studentService.removeStudent(id);
        ConsoleOutput.printSuccess("Removed " + student.getDisplayName() + ".");
    }
}
