package com.chuka.srms.service;

import java.util.List;
import java.util.Optional;

import com.chuka.srms.dao.UserDAO;
import com.chuka.srms.model.User;
import com.chuka.srms.util.DAOFactory;
import com.chuka.srms.util.LoggingUtil;
import com.chuka.srms.util.PasswordUtil;

public class AuthService {
    private static User currentUser;
    private final UserDAO dao = DAOFactory.userDAO();

    public boolean login(String username, String password) throws Exception {
        Optional<User> opt = dao.getUserByUsername(username);
        if (opt.isEmpty()) {
            LoggingUtil.warning("Login failed: user not found -> " + username);
            return false;
        }
        User u = opt.get();
        if (PasswordUtil.matches(password, u.getPasswordHash())) {
            if (u.getPasswordHash() != null && !u.getPasswordHash().startsWith("$2")) {
                u.setPasswordHash(PasswordUtil.hash(password));
                dao.updateUser(u);
                LoggingUtil.info("Upgraded password hash to BCrypt for " + username);
            }
            currentUser = u;
            LoggingUtil.info("Login successful: " + username + " (" + u.getRole() + ")");
            return true;
        }
        LoggingUtil.warning("Login failed: wrong password for " + username);
        return false;
    }

    public void logout() {
        if (currentUser != null) {
            LoggingUtil.info("Logout: " + currentUser.getUsername());
        }
        currentUser = null;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public void changePassword(String oldPassword, String newPassword) throws Exception {
        if (currentUser == null)
            throw new IllegalStateException("No user is logged in.");
        if (!PasswordUtil.matches(oldPassword, currentUser.getPasswordHash()))
            throw new IllegalArgumentException("Current password is incorrect.");
        if (newPassword == null || newPassword.length() < 4)
            throw new IllegalArgumentException("New password must be at least 4 characters.");

        currentUser.setPasswordHash(PasswordUtil.hash(newPassword));
        dao.updateUser(currentUser);
        LoggingUtil.info("Password changed for user: " + currentUser.getUsername());
    }

    /**
     * Admin-only: reset any user's password without knowing the old one.
     */
    public void adminResetPassword(String targetUsername, String newPassword) throws Exception {
        if (currentUser == null || currentUser.getRole() != User.Role.ADMIN)
            throw new IllegalStateException("Only an admin can reset passwords.");
        if (newPassword == null || newPassword.length() < 4)
            throw new IllegalArgumentException("New password must be at least 4 characters.");

        Optional<User> opt = dao.getUserByUsername(targetUsername);
        if (opt.isEmpty())
            throw new IllegalArgumentException("User not found: " + targetUsername);

        User target = opt.get();
        target.setPasswordHash(PasswordUtil.hash(newPassword));
        dao.updateUser(target);
        LoggingUtil.info("Admin reset password for user: " + targetUsername);
    }

    public void registerAdmin(String username, String password) throws Exception {
        if (dao.getUserByUsername(username).isPresent())
            throw new IllegalArgumentException("Username already exists");
        User u = new User(username, PasswordUtil.hash(password), User.Role.ADMIN, null);
        dao.addUser(u);
        LoggingUtil.info("Registered ADMIN user: " + username);
    }

    public void registerStudent(String username, String password, String studentId) throws Exception {
        if (dao.getUserByUsername(username).isPresent())
            throw new IllegalArgumentException("Username already exists");
        User u = new User(username, PasswordUtil.hash(password), User.Role.STUDENT, studentId);
        dao.addUser(u);
        LoggingUtil.info("Registered STUDENT user: " + username + " linked to " + studentId);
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