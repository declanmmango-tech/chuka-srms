package com.chuka.srms.dao.db;

import com.chuka.srms.dao.StudentDAO;
import com.chuka.srms.model.Student;
import com.chuka.srms.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class StudentDatabaseDAO implements StudentDAO {

    @Override
    public void addStudent(Student s) throws Exception {
        String sql = "INSERT INTO students (student_id, first_name, last_name, date_of_birth, major, current_semester, current_year, academic_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getStudentId());
            ps.setString(2, s.getFirstName());
            ps.setString(3, s.getLastName());
            ps.setDate(4, s.getDateOfBirth() != null ? java.sql.Date.valueOf(s.getDateOfBirth()) : null);
            ps.setString(5, s.getMajor());
            ps.setInt(6, s.getCurrentSemester());
            ps.setInt(7, s.getCurrentYear());
            ps.setString(8, s.getAcademicStatus());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateStudent(Student s) throws Exception {
        String sql = "UPDATE students SET first_name=?, last_name=?, date_of_birth=?, major=?, current_semester=?, current_year=?, academic_status=? WHERE student_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getFirstName());
            ps.setString(2, s.getLastName());
            ps.setDate(3, s.getDateOfBirth() != null ? java.sql.Date.valueOf(s.getDateOfBirth()) : null);
            ps.setString(4, s.getMajor());
            ps.setInt(5, s.getCurrentSemester());
            ps.setInt(6, s.getCurrentYear());
            ps.setString(7, s.getAcademicStatus());
            ps.setString(8, s.getStudentId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteStudent(String studentId) throws Exception {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Student> getStudentById(String studentId) throws Exception {
        String sql = "SELECT * FROM students WHERE student_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Student> getAllStudents() throws Exception {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    @Override
    public int countPassedCourses(String studentId, int semester, int year) throws Exception {
        String sql = "SELECT COUNT(*) FROM examination_results er " +
                     "JOIN enrollments e ON er.enrollment_id = e.enrollment_id " +
                     "WHERE e.student_id = ? AND e.semester = ? AND e.year = ? AND er.score > 40";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            ps.setInt(2, semester);
            ps.setInt(3, year);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    @Override
    public boolean hasMetGraduationRequirements(String studentId) throws Exception {
        Optional<Student> opt = getStudentById(studentId);
        if (opt.isEmpty()) return false;
        Student s = opt.get();
        if (s.getCurrentYear() < 4) return false;

        String sql = "SELECT e.year, e.semester, COUNT(*) AS passed " +
                     "FROM examination_results er " +
                     "JOIN enrollments e ON er.enrollment_id = e.enrollment_id " +
                     "WHERE e.student_id = ? AND er.score > 40 " +
                     "GROUP BY e.year, e.semester";
        Map<String, Integer> passedByTerm = new HashMap<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String key = "Y" + rs.getInt("year") + "S" + rs.getInt("semester");
                    passedByTerm.put(key, rs.getInt("passed"));
                }
            }
        }
        return !passedByTerm.isEmpty() && passedByTerm.values().stream().allMatch(c -> c >= 10);
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        Date d = rs.getDate("date_of_birth");
        LocalDate dob = d != null ? d.toLocalDate() : null;
        return new Student(
                rs.getString("student_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                dob,
                rs.getString("major"),
                rs.getInt("current_semester"),
                rs.getInt("current_year"),
                rs.getString("academic_status")
        );
    }
}