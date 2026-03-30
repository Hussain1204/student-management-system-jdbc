package com.student.dao;

import com.student.model.Student;

import java.sql.SQLException;
import java.util.List;

/**
 * DAO contract for student operations.
 */
public interface StudentDAO {
    boolean addStudent(Student student) throws SQLException;

    List<Student> getAllStudents(int limit, int offset, String sortBy) throws SQLException;

    Student getStudentById(int id) throws SQLException;

    List<Student> searchStudentsByName(String name) throws SQLException;

    boolean updateStudent(Student student) throws SQLException;

    boolean deleteStudent(int id) throws SQLException;

    double getAverageMarks() throws SQLException;

    int getStudentCount() throws SQLException;
}
