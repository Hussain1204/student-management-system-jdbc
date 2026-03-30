package com.student.service;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Service layer: business rules + validation.
 */
public class StudentService {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private final StudentDAO studentDAO;

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public boolean addStudent(Student student) throws SQLException {
        validateStudent(student);
        return studentDAO.addStudent(student);
    }

    public List<Student> getAllStudents(int limit, int offset, String sortBy) throws SQLException {
        return studentDAO.getAllStudents(limit, offset, sortBy);
    }

    public Student getStudentById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than 0.");
        }
        return studentDAO.getStudentById(id);
    }

    public List<Student> searchStudentsByName(String name) throws SQLException {
        if (isBlank(name)) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        return studentDAO.searchStudentsByName(name.trim());
    }

    public boolean updateStudent(Student student) throws SQLException {
        if (student.getId() <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than 0.");
        }

        validateStudent(student);
        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than 0.");
        }

        return studentDAO.deleteStudent(id);
    }

    public double getAverageMarks() throws SQLException {
        return studentDAO.getAverageMarks();
    }

    public int getStudentCount() throws SQLException {
        return studentDAO.getStudentCount();
    }

    private void validateStudent(Student student) {
        if (isBlank(student.getName())) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (isBlank(student.getEmail()) || !EMAIL_PATTERN.matcher(student.getEmail()).matches()) {
            throw new IllegalArgumentException("Please enter a valid email.");
        }

        if (isBlank(student.getCourse())) {
            throw new IllegalArgumentException("Course cannot be empty.");
        }

        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
