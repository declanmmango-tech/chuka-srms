package com.chuka.srms.model;

import java.time.LocalDate;
import java.util.Objects;

public class Enrollment {
    private String enrollmentId, studentId, courseId;
    private int semester, year;
    private LocalDate enrollmentDate;

    public Enrollment(String enrollmentId, String studentId, String courseId,
                      int semester, int year, LocalDate enrollmentDate) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.semester = semester;
        this.year = year;
        this.enrollmentDate = enrollmentDate;
    }

    public String getEnrollmentId()      { return enrollmentId; }
    public String getStudentId()         { return studentId; }
    public String getCourseId()          { return courseId; }
    public int getSemester()             { return semester; }
    public int getYear()                 { return year; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }

    public void setEnrollmentId(String v)      { this.enrollmentId = v; }
    public void setStudentId(String v)         { this.studentId = v; }
    public void setCourseId(String v)          { this.courseId = v; }
    public void setSemester(int v)             { this.semester = v; }
    public void setYear(int v)                 { this.year = v; }
    public void setEnrollmentDate(LocalDate v) { this.enrollmentDate = v; }

    @Override
    public String toString() {
        return String.join(",", enrollmentId, studentId, courseId,
                String.valueOf(semester), String.valueOf(year), enrollmentDate.toString());
    }

    public static Enrollment fromString(String line) {
        String[] p = line.split(",");
        if (p.length != 6)
            throw new IllegalArgumentException("Invalid Enrollment data format: " + line);
        return new Enrollment(p[0], p[1], p[2], Integer.parseInt(p[3]),
                Integer.parseInt(p[4]), LocalDate.parse(p[5]));
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Enrollment && enrollmentId.equals(((Enrollment) o).enrollmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enrollmentId);
    }
}