package com.chuka.srms.model;

import java.util.Objects;

public class CourseAllocation {
    private String allocationId, courseId, tutorId;
    private int semester, year;

    public CourseAllocation(String allocationId, String courseId, String tutorId,
                            int semester, int year) {
        this.allocationId = allocationId;
        this.courseId = courseId;
        this.tutorId = tutorId;
        this.semester = semester;
        this.year = year;
    }

    public String getAllocationId() { return allocationId; }
    public String getCourseId()     { return courseId; }
    public String getTutorId()      { return tutorId; }
    public int getSemester()        { return semester; }
    public int getYear()            { return year; }

    public void setAllocationId(String v) { this.allocationId = v; }
    public void setCourseId(String v)     { this.courseId = v; }
    public void setTutorId(String v)      { this.tutorId = v; }
    public void setSemester(int v)        { this.semester = v; }
    public void setYear(int v)            { this.year = v; }

    @Override
    public String toString() {
        return String.join(",", allocationId, courseId, tutorId,
                String.valueOf(semester), String.valueOf(year));
    }

    public static CourseAllocation fromString(String line) {
        String[] p = line.split(",");
        if (p.length != 5)
            throw new IllegalArgumentException("Invalid CourseAllocation data format: " + line);
        return new CourseAllocation(p[0], p[1], p[2], Integer.parseInt(p[3]), Integer.parseInt(p[4]));
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CourseAllocation && allocationId.equals(((CourseAllocation) o).allocationId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allocationId);
    }
}