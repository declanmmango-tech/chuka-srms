package com.chuka.srms.model;

import java.util.Objects;

public class Course {
    private String courseId, courseName, department;
    private int credits;

    public Course(String courseId, String courseName, int credits, String department) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
    }

    public String getCourseId()   { return courseId; }
    public String getCourseName() { return courseName; }
    public int getCredits()       { return credits; }
    public String getDepartment() { return department; }

    public void setCourseId(String v)   { this.courseId = v; }
    public void setCourseName(String v) { this.courseName = v; }
    public void setCredits(int v)       { this.credits = v; }
    public void setDepartment(String v) { this.department = v; }

    @Override
    public String toString() {
        return String.join(",", courseId, courseName,
                String.valueOf(credits), department);
    }

    public static Course fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4)
            throw new IllegalArgumentException("Invalid Course data format: " + line);
        return new Course(parts[0], parts[1],
                Integer.parseInt(parts[2]), parts[3]);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Course && courseId.equals(((Course) o).courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}