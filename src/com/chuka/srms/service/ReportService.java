package com.chuka.srms.service;

import com.chuka.srms.model.*;

import java.util.List;

public class ReportService {
    private final StudentService studentService = new StudentService();
    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final ExaminationResultService resultService = new ExaminationResultService();
    private final CourseService courseService = new CourseService();
    private final CourseAllocationService allocationService = new CourseAllocationService();
    private final TutorService tutorService = new TutorService();

    public String generateStudentTranscript(String studentId) throws Exception {
        Student s = studentService.getStudentById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));

        StringBuilder sb = new StringBuilder();
        sb.append("=== Transcript for ").append(s.getFirstName()).append(" ")
          .append(s.getLastName()).append(" (").append(studentId).append(") ===\n");
        sb.append("Major: ").append(s.getMajor())
          .append(" | Year: ").append(s.getCurrentYear())
          .append(" | Semester: ").append(s.getCurrentSemester())
          .append(" | Status: ").append(s.getAcademicStatus()).append("\n\n");

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        for (Enrollment e : enrollments) {
            Course c = courseService.getCourseById(e.getCourseId()).orElse(null);
            ExaminationResult r = resultService.getResultByEnrollment(e.getEnrollmentId()).orElse(null);
            sb.append(String.format("Year %d Sem %d | %s %s | ",
                    e.getYear(), e.getSemester(),
                    e.getCourseId(), c != null ? c.getCourseName() : "?"));
            if (r != null) {
                sb.append("Score: ").append(r.getScore()).append(" Grade: ").append(r.getGrade());
            } else {
                sb.append("No result yet");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String generateCourseEnrollmentReport(String courseId, int semester, int year) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Enrollment Report: ").append(courseId)
          .append(" Sem ").append(semester).append(" Year ").append(year).append(" ===\n");
        List<Enrollment> all = enrollmentService.getAllEnrollments();
        for (Enrollment e : all) {
            if (e.getCourseId().equals(courseId) && e.getSemester() == semester && e.getYear() == year) {
                Student s = studentService.getStudentById(e.getStudentId()).orElse(null);
                sb.append(e.getStudentId()).append(" - ")
                  .append(s != null ? s.getFirstName() + " " + s.getLastName() : "?")
                  .append("\n");
            }
        }
        return sb.toString();
    }

    public String generateTutorCourseLoadReport(String tutorId, int semester, int year) throws Exception {
        Tutor t = tutorService.getTutorById(tutorId).orElse(null);
        StringBuilder sb = new StringBuilder();
        sb.append("=== Tutor Load: ").append(tutorId)
          .append(t != null ? " (" + t.getFirstName() + " " + t.getLastName() + ")" : "")
          .append(" Sem ").append(semester).append(" Year ").append(year).append(" ===\n");
        List<CourseAllocation> allocs = allocationService.getAllocationsByTutor(tutorId, semester, year);
        for (CourseAllocation a : allocs) {
            Course c = courseService.getCourseById(a.getCourseId()).orElse(null);
            sb.append(a.getCourseId()).append(" - ")
              .append(c != null ? c.getCourseName() : "?")
              .append(" (").append(c != null ? c.getCredits() : "?").append(" credits)\n");
        }
        if (allocs.isEmpty()) sb.append("No allocations found.\n");
        return sb.toString();
    }
        /** Graduation Eligibility Report: students in year >= 4 who meet graduation requirements */
    public String generateGraduationEligibilityReport() throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Graduation Eligibility Report ===\n");
        List<Student> all = studentService.getAllStudents();
        boolean any = false;
        for (Student s : all) {
            if (s.getCurrentYear() >= 4 && studentService.hasMetGraduationRequirements(s.getStudentId())) {
                sb.append(s.getStudentId()).append(" - ")
                  .append(s.getFirstName()).append(" ").append(s.getLastName())
                  .append(" (").append(s.getMajor()).append(")\n");
                any = true;
            }
        }
        if (!any) sb.append("No students currently meet graduation requirements.\n");
        return sb.toString();
    }

    /** Students on Probation Report */
    public String generateProbationReport() throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Students on Probation Report ===\n");
        List<Student> all = studentService.getAllStudents();
        boolean any = false;
        for (Student s : all) {
            if ("On Probation".equalsIgnoreCase(s.getAcademicStatus())) {
                sb.append(s.getStudentId()).append(" - ")
                  .append(s.getFirstName()).append(" ").append(s.getLastName())
                  .append(" (Year ").append(s.getCurrentYear())
                  .append(", Sem ").append(s.getCurrentSemester()).append(")\n");
                any = true;
            }
        }
        if (!any) sb.append("No students are currently on probation.\n");
        return sb.toString();
    }
}