
package com.chuka.srms.service;

import com.chuka.srms.model.Student;

public class AcademicProgressionService {
    private final StudentService studentService = new StudentService();
    private final EnrollmentService enrollmentService = new EnrollmentService();

    public void promoteStudent(String studentId) throws Exception {
        Student s = studentService.getStudentById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));

        int registered = enrollmentService.getEnrollmentsByStudentSemester(
                studentId, s.getCurrentSemester(), s.getCurrentYear()).size();

        if (registered < EnrollmentService.MIN_COURSES_PER_SEMESTER)
            throw new IllegalStateException("Cannot promote: registered courses (" + registered
                    + ") less than minimum " + EnrollmentService.MIN_COURSES_PER_SEMESTER);

        int passed = studentService.countPassedCourses(
                studentId, s.getCurrentSemester(), s.getCurrentYear());

        if (passed < registered)
            throw new IllegalStateException("Cannot promote: only passed " + passed
                    + " of " + registered + " registered courses");

        if (s.getCurrentSemester() == 1) {
            s.setCurrentSemester(2);
        } else {
            s.setCurrentSemester(1);
            s.setCurrentYear(s.getCurrentYear() + 1);
        }
        studentService.updateStudent(s);
    }

    public void clearForGraduation(String studentId) throws Exception {
        Student s = studentService.getStudentById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));

        if (s.getCurrentYear() < 4)
            throw new IllegalStateException("Cannot clear for graduation: current year is "
                    + s.getCurrentYear() + ", need at least year 4");

        if (!studentService.hasMetGraduationRequirements(studentId))
            throw new IllegalStateException("Graduation requirements not met (check passed courses)");

        s.setAcademicStatus("Cleared for Graduation");
        studentService.updateStudent(s);
    }
}