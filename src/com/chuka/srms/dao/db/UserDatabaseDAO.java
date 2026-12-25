package com.chuka.srms.dao.db;

import com.chuka.srms.dao.UserDAO;
import com.chuka.srms.model.User;
import com.chuka.srms.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDatabaseDAO implements UserDAO {

    @Override
    public void addUser(User user) throws Exception {
        String sql = "INSERT INTO users (username, password_hash, role, linked_student_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getRole().name());
            ps.setString(4, user.getLinkedStudentId());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateUser(User user) throws Exception {
        String sql = "UPDATE users SET password_hash=?, role=?, linked_student_id=? WHERE username=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getPasswordHash());
            ps.setString(2, user.getRole().name());
            ps.setString(3, user.getLinkedStudentId());
            ps.setString(4, user.getUsername());
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<User> getUserByUsername(String username) throws Exception {
        String sql = "SELECT * FROM users WHERE username=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new User(
                            rs.getString("username"),
                            rs.getString("password_hash"),
                            User.Role.valueOf(rs.getString("role")),
                            rs.getString("linked_student_id")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<User> getAllUsers() throws Exception {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new User(
                        rs.getString("username"),
                        rs.getString("password_hash"),
                        User.Role.valueOf(rs.getString("role")),
                        rs.getString("linked_student_id")
                ));
            }
        }
        return list;
    }
}