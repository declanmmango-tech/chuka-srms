package com.chuka.srms.service;

import com.chuka.srms.dao.StudentDAO;
import com.chuka.srms.model.Student;
import com.chuka.srms.util.DAOFactory;

import java.util.List;
import java.util.Optional;

public class StudentService {
    private final StudentDAO dao = DAOFactory.studentDAO();

    public void addStudent(Student s) throws Exception {
        if (s.getStudentId() == null || s.getStudentId().isBlank())
            throw new IllegalArgumentException("Student ID cannot be empty");
        if (dao.getStudentById(s.getStudentId()).isPresent())
            throw new IllegalArgumentException("Student ID already exists: " + s.getStudentId());
        dao.addStudent(s);
    }

    public void updateStudent(Student s) throws Exception {
        dao.updateStudent(s);
    }

    public void deleteStudent(String id) throws Exception {
        dao.deleteStudent(id);
    }

    public Optional<Student> getStudentById(String id) throws Exception {
        return dao.getStudentById(id);
    }

    public List<Student> getAllStudents() throws Exception {
        return dao.getAllStudents();
    }

    public int countPassedCourses(String studentId, int semester, int year) throws Exception {
        return dao.countPassedCourses(studentId, semester, year);
    }

    public boolean hasMetGraduationRequirements(String studentId) throws Exception {
        return dao.hasMetGraduationRequirements(studentId);
    }
}