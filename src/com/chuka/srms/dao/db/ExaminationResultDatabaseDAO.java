package com.chuka.srms.dao.db;

import com.chuka.srms.dao.ExaminationResultDAO;
import com.chuka.srms.model.ExaminationResult;
import com.chuka.srms.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExaminationResultDatabaseDAO implements ExaminationResultDAO {

    @Override
    public void addResult(ExaminationResult r) throws Exception {
        String sql = "INSERT INTO examination_results (result_id, enrollment_id, score, grade, semester, year) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getResultId());
            ps.setString(2, r.getEnrollmentId());
            ps.setInt(3, r.getScore());
            ps.setString(4, r.getGrade());
            ps.setInt(5, r.getSemester());
            ps.setInt(6, r.getYear());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateResult(ExaminationResult r) throws Exception {
        String sql = "UPDATE examination_results SET enrollment_id=?, score=?, grade=?, semester=?, year=? WHERE result_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getEnrollmentId());
            ps.setInt(2, r.getScore());
            ps.setString(3, r.getGrade());
            ps.setInt(4, r.getSemester());
            ps.setInt(5, r.getYear());
            ps.setString(6, r.getResultId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteResult(String resultId) throws Exception {
        String sql = "DELETE FROM examination_results WHERE result_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, resultId);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<ExaminationResult> getResultById(String resultId) throws Exception {
        String sql = "SELECT * FROM examination_results WHERE result_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, resultId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<ExaminationResult> getAllResults() throws Exception {
        List<ExaminationResult> list = new ArrayList<>();
        String sql = "SELECT * FROM examination_results";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    @Override
    public Optional<ExaminationResult> getResultByEnrollment(String enrollmentId) throws Exception {
        String sql = "SELECT * FROM examination_results WHERE enrollment_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, enrollmentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    private ExaminationResult mapRow(ResultSet rs) throws SQLException {
        return new ExaminationResult(
                rs.getString("result_id"),
                rs.getString("enrollment_id"),
                rs.getInt("score"),
                rs.getString("grade"),
                rs.getInt("semester"),
                rs.getInt("year")
        );
    }
}