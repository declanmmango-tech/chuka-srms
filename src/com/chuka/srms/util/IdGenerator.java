package com.chuka.srms.util;

import com.chuka.srms.dao.file.*;
import com.chuka.srms.model.*;

import java.util.List;

public final class IdGenerator {
    private IdGenerator() {}

    public static String nextStudentId() {
        try {
            List<Student> all = new StudentFileDAO().getAllStudents();
            int max = 0;
            for (Student s : all) {
                String id = s.getStudentId();
                int slash = id.lastIndexOf('/');
                if (slash >= 0 && slash < id.length() - 1) {
                    try {
                        int n = Integer.parseInt(id.substring(slash + 1));
                        if (n > max) max = n;
                    } catch (NumberFormatException ignored) {}
                }
            }
            return String.format("CHUKA/COMP/2023/%03d", max + 1);
        } catch (Exception e) {
            return "CHUKA/COMP/2023/001";
        }
    }

    public static String nextCourseId() {
        try {
            List<Course> all = new CourseFileDAO().getAllCourses();
            int max = 0;
            for (Course c : all) {
                String id = c.getCourseId();
                if (id != null && id.toUpperCase().startsWith("CRS")) {
                    try { max = Math.max(max, Integer.parseInt(id.substring(3))); }
                    catch (NumberFormatException ignored) {}
                }
            }
            return String.format("CRS%03d", max + 1);
        } catch (Exception e) {
            return "CRS001";
        }
    }

    public static String nextTutorId() {
        try {
            List<Tutor> all = new TutorFileDAO().getAllTutors();
            int max = 0;
            for (Tutor t : all) {
                String id = t.getTutorId();
                if (id != null && id.toUpperCase().startsWith("TUT")) {
                    try { max = Math.max(max, Integer.parseInt(id.substring(3))); }
                    catch (NumberFormatException ignored) {}
                }
            }  
            return String.format("TUT%03d", max + 1);
        } catch (Exception e) {
            return "TUT001";
        }
    }

    public static String nextEnrollmentId() {
        try {
            List<Enrollment> all = new EnrollmentFileDAO().getAllEnrollments();
            int max = 0;
            for (Enrollment e : all) {
                String id = e.getEnrollmentId();
                if (id != null && id.toUpperCase().startsWith("ENR")) {
                    try { max = Math.max(max, Integer.parseInt(id.substring(3))); }
                    catch (NumberFormatException ignored) {}
                }
            }
            return String.format("ENR%03d", max + 1);
        } catch (Exception e) {
            return "ENR001";
        }
    }

    public static String nextResultId() {
        try {
            List<ExaminationResult> all = new ExaminationResultFileDAO().getAllResults();
            int max = 0;
            for (ExaminationResult r : all) {
                String id = r.getResultId();
                if (id != null && id.toUpperCase().startsWith("RES")) {
                    try { max = Math.max(max, Integer.parseInt(id.substring(3))); }
                    catch (NumberFormatException ignored) {}
                }
            }
            return String.format("RES%03d", max + 1);
        } catch (Exception e) {
            return "RES001";
        }
    }

    public static String nextAllocationId() {
        try {
            List<CourseAllocation> all = new CourseAllocationFileDAO().getAllAllocations();
            int max = 0;
            for (CourseAllocation a : all) {
                String id = a.getAllocationId();
                if (id != null && id.toUpperCase().startsWith("ALC")) {
                    try { max = Math.max(max, Integer.parseInt(id.substring(3))); }
                    catch (NumberFormatException ignored) {}
                }
            }
            return String.format("ALC%03d", max + 1);
        } catch (Exception e) {
            return "ALC001";
        }
    }
}