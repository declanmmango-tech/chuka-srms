package com.chuka.srms.dao.db;

import com.chuka.srms.dao.CourseAllocationDAO;
import com.chuka.srms.model.CourseAllocation;
import com.chuka.srms.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseAllocationDatabaseDAO implements CourseAllocationDAO {

    @Override
    public void addAllocation(CourseAllocation a) throws Exception {
        String sql = "INSERT INTO course_allocations (allocation_id, course_id, tutor_id, semester, year) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getAllocationId());
            ps.setString(2, a.getCourseId());
            ps.setString(3, a.getTutorId());
            ps.setInt(4, a.getSemester());
            ps.setInt(5, a.getYear());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateAllocation(CourseAllocation a) throws Exception {
        String sql = "UPDATE course_allocations SET course_id=?, tutor_id=?, semester=?, year=? WHERE allocation_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getCourseId());
            ps.setString(2, a.getTutorId());
            ps.setInt(3, a.getSemester());
            ps.setInt(4, a.getYear());
            ps.setString(5, a.getAllocationId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteAllocation(String allocationId) throws Exception {
        String sql = "DELETE FROM course_allocations WHERE allocation_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, allocationId);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<CourseAllocation> getAllocationById(String allocationId) throws Exception {
        String sql = "SELECT * FROM course_allocations WHERE allocation_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, allocationId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<CourseAllocation> getAllAllocations() throws Exception {
        List<CourseAllocation> list = new ArrayList<>();
        String sql = "SELECT * FROM course_allocations";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    @Override
    public List<CourseAllocation> getAllocationsByTutor(String tutorId, int semester, int year) throws Exception {
        List<CourseAllocation> list = new ArrayList<>();
        String sql = "SELECT * FROM course_allocations WHERE tutor_id=? AND semester=? AND year=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tutorId);
            ps.setInt(2, semester);
            ps.setInt(3, year);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    private CourseAllocation mapRow(ResultSet rs) throws SQLException {
        return new CourseAllocation(
                rs.getString("allocation_id"),
                rs.getString("course_id"),
                rs.getString("tutor_id"),
                rs.getInt("semester"),
                rs.getInt("year")
        );
    }
}