package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Student;

/**
 * In-memory storage for students. Only this class touches the ArrayList directly;
 * services call these methods instead.
 */
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public void save(Student student) {
        students.add(student);
    }

    /** Returns the matching student, or null if there is none. */
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    /** Returns a copy so callers cannot add or remove items behind the repository's back. */
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public boolean delete(Student student) {
        return students.remove(student);
    }
}
