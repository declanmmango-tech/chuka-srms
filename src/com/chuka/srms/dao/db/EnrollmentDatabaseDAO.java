package com.chuka.srms.dao.db;

import com.chuka.srms.dao.EnrollmentDAO;
import com.chuka.srms.model.Enrollment;
import com.chuka.srms.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentDatabaseDAO implements EnrollmentDAO {

    @Override
    public void addEnrollment(Enrollment e) throws Exception {
        String sql = "INSERT INTO enrollments (enrollment_id, student_id, course_id, semester, year, enrollment_date) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getEnrollmentId());
            ps.setString(2, e.getStudentId());
            ps.setString(3, e.getCourseId());
            ps.setInt(4, e.getSemester());
            ps.setInt(5, e.getYear());
            ps.setDate(6, java.sql.Date.valueOf(e.getEnrollmentDate()));
            ps.executeUpdate();
        }
    }

    @Override
    public void updateEnrollment(Enrollment e) throws Exception {
        String sql = "UPDATE enrollments SET student_id=?, course_id=?, semester=?, year=?, enrollment_date=? WHERE enrollment_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getStudentId());
            ps.setString(2, e.getCourseId());
            ps.setInt(3, e.getSemester());
            ps.setInt(4, e.getYear());
            ps.setDate(5, java.sql.Date.valueOf(e.getEnrollmentDate()));
            ps.setString(6, e.getEnrollmentId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteEnrollment(String enrollmentId) throws Exception {
        String sql = "DELETE FROM enrollments WHERE enrollment_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, enrollmentId);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Enrollment> getEnrollmentById(String enrollmentId) throws Exception {
        String sql = "SELECT * FROM enrollments WHERE enrollment_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, enrollmentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Enrollment> getAllEnrollments() throws Exception {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollments";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudent(String studentId) throws Exception {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE student_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudentSemester(String studentId, int semester, int year) throws Exception {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE student_id=? AND semester=? AND year=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            ps.setInt(2, semester);
            ps.setInt(3, year);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    private Enrollment mapRow(ResultSet rs) throws SQLException {
        Date d = rs.getDate("enrollment_date");
        LocalDate ld = d != null ? d.toLocalDate() : LocalDate.now();
        return new Enrollment(
                rs.getString("enrollment_id"),
                rs.getString("student_id"),
                rs.getString("course_id"),
                rs.getInt("semester"),
                rs.getInt("year"),
                ld
        );
    }
}