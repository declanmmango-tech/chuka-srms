package com.chuka.srms.model;

import java.time.LocalDate;
import java.util.Objects;

public class Student {
    private String studentId, firstName, lastName, major, academicStatus;
    private LocalDate dateOfBirth;
    private int currentSemester, currentYear;

    public Student(String studentId, String firstName, String lastName,
                   LocalDate dateOfBirth, String major, int currentSemester,
                   int currentYear, String academicStatus) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.major = major;
        this.currentSemester = currentSemester;
        this.currentYear = currentYear;
        this.academicStatus = academicStatus;
    }

    public String getStudentId()     { return studentId; }
    public String getFirstName()     { return firstName; }
    public String getLastName()      { return lastName; }
    public LocalDate getDateOfBirth(){ return dateOfBirth; }
    public String getMajor()         { return major; }
    public int getCurrentSemester()  { return currentSemester; }
    public int getCurrentYear()      { return currentYear; }
    public String getAcademicStatus(){ return academicStatus; }

    public void setStudentId(String v)      { this.studentId = v; }
    public void setFirstName(String v)      { this.firstName = v; }
    public void setLastName(String v)       { this.lastName = v; }
    public void setDateOfBirth(LocalDate v) { this.dateOfBirth = v; }
    public void setMajor(String v)          { this.major = v; }
    public void setCurrentSemester(int v)   { this.currentSemester = v; }
    public void setCurrentYear(int v)       { this.currentYear = v; }
    public void setAcademicStatus(String v) { this.academicStatus = v; }

    @Override
    public String toString() {
        return String.join(",", studentId, firstName, lastName,
                dateOfBirth.toString(), major, String.valueOf(currentSemester),
                String.valueOf(currentYear), academicStatus);
    }

    public static Student fromString(String line) {
        String[] p = line.split(",");
        if (p.length != 8)
            throw new IllegalArgumentException("Invalid Student data format: " + line);
        return new Student(p[0], p[1], p[2], LocalDate.parse(p[3]), p[4],
                Integer.parseInt(p[5]), Integer.parseInt(p[6]), p[7]);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Student && studentId.equals(((Student) o).studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}