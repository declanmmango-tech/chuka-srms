package com.chuka.srms.util;

import com.chuka.srms.dao.*;
import com.chuka.srms.dao.db.*;
import com.chuka.srms.dao.file.*;

public final class DAOFactory {
    public enum Mode { FILE, DATABASE }

    public static Mode MODE = "DATABASE".equalsIgnoreCase(Config.getMode())
            ? Mode.DATABASE : Mode.FILE;

    private DAOFactory() {}

    public static StudentDAO studentDAO() {
        return MODE == Mode.FILE ? new StudentFileDAO() : new StudentDatabaseDAO();
    }
    public static CourseDAO courseDAO() {
        return MODE == Mode.FILE ? new CourseFileDAO() : new CourseDatabaseDAO();
    }
    public static TutorDAO tutorDAO() {
        return MODE == Mode.FILE ? new TutorFileDAO() : new TutorDatabaseDAO();
    }
    public static EnrollmentDAO enrollmentDAO() {
        return MODE == Mode.FILE ? new EnrollmentFileDAO() : new EnrollmentDatabaseDAO();
    }
    public static ExaminationResultDAO resultDAO() {
        return MODE == Mode.FILE ? new ExaminationResultFileDAO() : new ExaminationResultDatabaseDAO();
    }
    public static CourseAllocationDAO allocationDAO() {
        return MODE == Mode.FILE ? new CourseAllocationFileDAO() : new CourseAllocationDatabaseDAO();
    }
    public static UserDAO userDAO() {
        return MODE == Mode.FILE ? new UserFileDAO() : new UserDatabaseDAO();
    }
}