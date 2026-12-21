package com.chuka.srms.dao;

import com.chuka.srms.model.Enrollment;
import java.util.List;
import java.util.Optional;

public interface EnrollmentDAO {
    void addEnrollment(Enrollment e) throws Exception;
    void updateEnrollment(Enrollment e) throws Exception;
    void deleteEnrollment(String enrollmentId) throws Exception;
    Optional<Enrollment> getEnrollmentById(String enrollmentId) throws Exception;
    List<Enrollment> getAllEnrollments() throws Exception;
    List<Enrollment> getEnrollmentsByStudent(String studentId) throws Exception;
    List<Enrollment> getEnrollmentsByStudentSemester(String studentId, int semester, int year) throws Exception;
}