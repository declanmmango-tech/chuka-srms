package com.chuka.srms.model;

import java.util.Objects;

public class ExaminationResult {
    private String resultId, enrollmentId, grade;
    private int score, semester, year;

    public ExaminationResult(String resultId, String enrollmentId, int score,
                             String grade, int semester, int year) {
        this.resultId = resultId;
        this.enrollmentId = enrollmentId;
        this.score = score;
        this.grade = grade;
        this.semester = semester;
        this.year = year;
    }

    public String getResultId()     { return resultId; }
    public String getEnrollmentId() { return enrollmentId; }
    public int getScore()           { return score; }
    public String getGrade()        { return grade; }
    public int getSemester()        { return semester; }
    public int getYear()            { return year; }

    public void setResultId(String v)     { this.resultId = v; }
    public void setEnrollmentId(String v) { this.enrollmentId = v; }
    public void setScore(int v)           { this.score = v; }
    public void setGrade(String v)        { this.grade = v; }
    public void setSemester(int v)        { this.semester = v; }
    public void setYear(int v)            { this.year = v; }

    @Override
    public String toString() {
        return String.join(",", resultId, enrollmentId, String.valueOf(score),
                grade, String.valueOf(semester), String.valueOf(year));
    }

    public static ExaminationResult fromString(String line) {
        String[] p = line.split(",");
        if (p.length != 6)
            throw new IllegalArgumentException("Invalid ExaminationResult data format: " + line);
        return new ExaminationResult(p[0], p[1], Integer.parseInt(p[2]), p[3],
                Integer.parseInt(p[4]), Integer.parseInt(p[5]));
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExaminationResult && resultId.equals(((ExaminationResult) o).resultId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resultId);
    }
}