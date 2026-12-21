package com.chuka.srms.view;

import com.chuka.srms.model.User;
import com.chuka.srms.service.AuthService;

import javax.swing.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Chuka University - Student Records Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        User current = AuthService.getCurrentUser();
        boolean isAdmin = current != null && current.getRole() == User.Role.ADMIN;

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
            tabbedPane.setSelectedIndex(6); // Reports tab
        }

        add(tabbedPane);

        if (current != null) {
            setTitle(getTitle() + " - Logged in as " + current.getUsername()
                    + " (" + current.getRole() + ")");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}