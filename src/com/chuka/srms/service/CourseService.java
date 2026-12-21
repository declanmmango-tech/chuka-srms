package com.chuka.srms.service;

import com.chuka.srms.dao.CourseDAO;
import com.chuka.srms.model.Course;
import com.chuka.srms.util.DAOFactory;

import java.util.List;
import java.util.Optional;

public class CourseService {
    private final CourseDAO dao = DAOFactory.courseDAO();

    public void addCourse(Course c) throws Exception {
        if (c.getCourseId() == null || c.getCourseId().isBlank())
            throw new IllegalArgumentException("Course ID cannot be empty");
        if (dao.getCourseById(c.getCourseId()).isPresent())
            throw new IllegalArgumentException("Course ID already exists: " + c.getCourseId());
        dao.addCourse(c);
    }

    public void updateCourse(Course c) throws Exception {
        dao.updateCourse(c);
    }

    public void deleteCourse(String id) throws Exception {
        dao.deleteCourse(id);
    }

    public Optional<Course> getCourseById(String id) throws Exception {
        return dao.getCourseById(id);
    }

    public List<Course> getAllCourses() throws Exception {
        return dao.getAllCourses();
    }
}