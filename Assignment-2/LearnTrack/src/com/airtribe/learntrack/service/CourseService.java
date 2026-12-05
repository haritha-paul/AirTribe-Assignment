package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exceptions.EntityNotFoundException;
import com.airtribe.learntrack.exceptions.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

/**
 * Business rules for courses: validation, lookups and activation.
 */
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) throws InvalidInputException {
        String validName = InputValidator.requireNonBlank(courseName, "Course name");
        String validDescription = InputValidator.isBlank(description) ? AppConstants.NOT_AVAILABLE : description.trim();
        int validDuration = InputValidator.requireInRange(durationInWeeks,
                AppConstants.MIN_COURSE_WEEKS, AppConstants.MAX_COURSE_WEEKS, "Duration in weeks");

        Course course = new Course(IdGenerator.getNextCourseId(), validName, validDescription, validDuration);
        courseRepository.save(course);
        return course;
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    /** Lists courses, optionally only the active ones. */
    public List<Course> listCourses(boolean activeOnly) {
        if (!activeOnly) {
            return listCourses();
        }
        List<Course> activeCourses = new ArrayList<>();
        for (Course course : courseRepository.findAll()) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }

    public Course activateCourse(int id) throws EntityNotFoundException, InvalidInputException {
        return changeActiveFlag(id, true);
    }

    public Course deactivateCourse(int id) throws EntityNotFoundException, InvalidInputException {
        return changeActiveFlag(id, false);
    }

    private Course changeActiveFlag(int id, boolean active) throws EntityNotFoundException, InvalidInputException {
        Course course = findCourseById(id);
        if (course.isActive() == active) {
            throw new InvalidInputException("Course " + id + " is already " + course.getStatus() + ".");
        }
        course.setActive(active);
        return course;
    }
}
