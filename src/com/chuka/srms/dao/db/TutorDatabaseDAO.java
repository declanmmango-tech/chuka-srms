package com.chuka.srms.dao.db;

import com.chuka.srms.dao.TutorDAO;
import com.chuka.srms.model.Tutor;
import com.chuka.srms.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TutorDatabaseDAO implements TutorDAO {

    @Override
    public void addTutor(Tutor t) throws Exception {
        String sql = "INSERT INTO tutors (tutor_id, first_name, last_name, department) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getTutorId());
            ps.setString(2, t.getFirstName());
            ps.setString(3, t.getLastName());
            ps.setString(4, t.getDepartment());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateTutor(Tutor t) throws Exception {
        String sql = "UPDATE tutors SET first_name=?, last_name=?, department=? WHERE tutor_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getFirstName());
            ps.setString(2, t.getLastName());
            ps.setString(3, t.getDepartment());
            ps.setString(4, t.getTutorId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteTutor(String tutorId) throws Exception {
        String sql = "DELETE FROM tutors WHERE tutor_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tutorId);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Tutor> getTutorById(String tutorId) throws Exception {
        String sql = "SELECT * FROM tutors WHERE tutor_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tutorId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Tutor(
                            rs.getString("tutor_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("department")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Tutor> getAllTutors() throws Exception {
        List<Tutor> list = new ArrayList<>();
        String sql = "SELECT * FROM tutors";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Tutor(
                        rs.getString("tutor_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("department")
                ));
            }
        }
        return list;
    }
}