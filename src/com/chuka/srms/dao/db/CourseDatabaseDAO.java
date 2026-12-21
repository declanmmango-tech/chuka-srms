package com.chuka.srms.dao.db;

import com.chuka.srms.dao.CourseDAO;
import com.chuka.srms.model.Course;
import com.chuka.srms.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseDatabaseDAO implements CourseDAO {

    @Override
    public void addCourse(Course c) throws Exception {
        String sql = "INSERT INTO courses (course_id, course_name, credits, department) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCourseId());
            ps.setString(2, c.getCourseName());
            ps.setInt(3, c.getCredits());
            ps.setString(4, c.getDepartment());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateCourse(Course c) throws Exception {
        String sql = "UPDATE courses SET course_name=?, credits=?, department=? WHERE course_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCourseName());
            ps.setInt(2, c.getCredits());
            ps.setString(3, c.getDepartment());
            ps.setString(4, c.getCourseId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteCourse(String courseId) throws Exception {
        String sql = "DELETE FROM courses WHERE course_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, courseId);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Course> getCourseById(String courseId) throws Exception {
        String sql = "SELECT * FROM courses WHERE course_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Course(
                            rs.getString("course_id"),
                            rs.getString("course_name"),
                            rs.getInt("credits"),
                            rs.getString("department")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Course> getAllCourses() throws Exception {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Course(
                        rs.getString("course_id"),
                        rs.getString("course_name"),
                        rs.getInt("credits"),
                        rs.getString("department")
                ));
            }
        }
        return list;
    }
}