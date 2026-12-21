package com.chuka.srms.service;

import com.chuka.srms.dao.UserDAO;
import com.chuka.srms.dao.file.UserFileDAO;
import com.chuka.srms.model.User;
import com.chuka.srms.util.PasswordUtil;

import java.util.List;
import java.util.Optional;

public class AuthService {
    private static User currentUser;
    private final UserDAO dao = new UserFileDAO();

    public boolean login(String username, String password) throws Exception {
        Optional<User> opt = dao.getUserByUsername(username);
        if (opt.isEmpty()) return false;
        User u = opt.get();
        if (PasswordUtil.matches(password, u.getPasswordHash())) {
            currentUser = u;
            return true;
        }
        return false;
    }

    public void logout() {
        currentUser = null;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public void registerAdmin(String username, String password) throws Exception {
        if (dao.getUserByUsername(username).isPresent())
            throw new IllegalArgumentException("Username already exists");
        User u = new User(username, PasswordUtil.hash(password), User.Role.ADMIN, null);
        dao.addUser(u);
    }

    public void registerStudent(String username, String password, String studentId) throws Exception {
        if (dao.getUserByUsername(username).isPresent())
            throw new IllegalArgumentException("Username already exists");
        User u = new User(username, PasswordUtil.hash(password), User.Role.STUDENT, studentId);
        dao.addUser(u);
    }

    public List<User> getAllUsers() throws Exception {
        return dao.getAllUsers();
    }

    public void ensureDefaultAdmin() throws Exception {
        if (dao.getAllUsers().isEmpty()) {
            registerAdmin("admin", "admin123");
            System.out.println("Created default admin user (admin / admin123)");
        }
    }
}