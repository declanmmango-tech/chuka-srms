package com.chuka.srms.view;

import com.chuka.srms.model.User;
import com.chuka.srms.service.AuthService;
import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {
    private final AuthService auth = new AuthService();

    public MainFrame() {
        setTitle("Chuka University - Student Records Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        User current = AuthService.getCurrentUser();
        boolean isAdmin = current != null && current.getRole() == User.Role.ADMIN;

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton changePwdBtn = new JButton("Change Password");
        changePwdBtn.addActionListener(e -> showChangePasswordDialog());
        topBar.add(changePwdBtn);
        add(topBar, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Students", new StudentPanel());
        tabbedPane.addTab("Courses", new CoursePanel());
        tabbedPane.addTab("Tutors", new TutorPanel());
        tabbedPane.addTab("Enrollments", new EnrollmentPanel());
        tabbedPane.addTab("Examination Results", new ExaminationResultPanel());
        tabbedPane.addTab("Course Allocation", new CourseAllocationPanel());
        tabbedPane.addTab("Reports", new ReportPanel());
        tabbedPane.addTab("User Management", new UserManagementPanel());

        if (!isAdmin) {
            for (int i = 0; i < tabbedPane.getTabCount(); i++) {
                String title = tabbedPane.getTitleAt(i);
                if (!title.equals("Reports")) {
                    tabbedPane.setEnabledAt(i, false);
                }
            }
            tabbedPane.setSelectedIndex(6);
        }

        add(tabbedPane, BorderLayout.CENTER);

        if (current != null) {
            setTitle(getTitle() + " - Logged in as " + current.getUsername()
                    + " (" + current.getRole() + ")");
        }
    }

    private void showChangePasswordDialog() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        JPasswordField oldPw = new JPasswordField(15);
        JPasswordField newPw = new JPasswordField(15);
        JPasswordField confirmPw = new JPasswordField(15);

        panel.add(new JLabel("Current password:"));
        panel.add(oldPw);
        panel.add(new JLabel("New password:"));
        panel.add(newPw);
        panel.add(new JLabel("Confirm new password:"));
        panel.add(confirmPw);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "Change Password", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        String new1 = new String(newPw.getPassword());
        String new2 = new String(confirmPw.getPassword());
        if (!new1.equals(new2)) {
            JOptionPane.showMessageDialog(this, "New passwords do not match.",
                    "Change Password", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            auth.changePassword(new String(oldPw.getPassword()), new1);
            JOptionPane.showMessageDialog(this, "Password changed successfully.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}