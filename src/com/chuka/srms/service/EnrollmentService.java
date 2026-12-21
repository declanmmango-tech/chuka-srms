package com.chuka.srms.service;

import com.chuka.srms.dao.EnrollmentDAO;
import com.chuka.srms.model.Enrollment;
import com.chuka.srms.util.DAOFactory;

import java.util.List;
import java.util.Optional;

public class EnrollmentService {
    private final EnrollmentDAO dao = DAOFactory.enrollmentDAO();
    public static final int MIN_COURSES_PER_SEMESTER = 10;

    public void addEnrollment(Enrollment e) throws Exception {
        List<Enrollment> existing = dao.getEnrollmentsByStudentSemester(
                e.getStudentId(), e.getSemester(), e.getYear());
        for (Enrollment x : existing) {
            if (x.getCourseId().equals(e.getCourseId()))
                throw new IllegalArgumentException("Student already enrolled in this course this semester");
        }
        dao.addEnrollment(e);
    }

    public void updateEnrollment(Enrollment e) throws Exception {
        dao.updateEnrollment(e);
    }

    public void deleteEnrollment(String id) throws Exception {
        dao.deleteEnrollment(id);
    }

    public Optional<Enrollment> getEnrollmentById(String id) throws Exception {
        return dao.getEnrollmentById(id);
    }

    public List<Enrollment> getAllEnrollments() throws Exception {
        return dao.getAllEnrollments();
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentId) throws Exception {
        return dao.getEnrollmentsByStudent(studentId);
    }

    public List<Enrollment> getEnrollmentsByStudentSemester(String studentId, int semester, int year) throws Exception {
        return dao.getEnrollmentsByStudentSemester(studentId, semester, year);
    }

    public boolean meetsMinimumLoad(String studentId, int semester, int year) throws Exception {
        return getEnrollmentsByStudentSemester(studentId, semester, year).size() >= MIN_COURSES_PER_SEMESTER;
    }
}