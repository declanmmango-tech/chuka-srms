package com.chuka.srms.view;

import com.chuka.srms.model.User;
import com.chuka.srms.service.AuthService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserManagementPanel extends JPanel {
    private final AuthService auth = new AuthService();

    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);
    private final JTextField studentIdField = new JTextField(20);

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Username", "Role", "Linked Student ID"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public UserManagementPanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(2, 4, 5, 5));
        form.add(new JLabel("Username:")); form.add(usernameField);
        form.add(new JLabel("Password:")); form.add(passwordField);
        form.add(new JLabel("Student ID (for STUDENT role):")); form.add(studentIdField);
        add(form, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout());
        JButton addStudentUser = new JButton("Create Student User");
        JButton addAdminUser = new JButton("Create Admin User");
        JButton refresh = new JButton("Refresh");
        JButton clear = new JButton("Clear Form");
        btns.add(addStudentUser);
        btns.add(addAdminUser);
        btns.add(refresh);
        btns.add(clear);
        add(btns, BorderLayout.SOUTH);

        addStudentUser.addActionListener(e -> {
            try {
                auth.registerStudent(usernameField.getText().trim(),
                        new String(passwordField.getPassword()),
                        studentIdField.getText().trim());
                loadAll();
                clearForm();
                JOptionPane.showMessageDialog(this, "Student user created.");
            } catch (Exception ex) { err(ex); }
        });

        addAdminUser.addActionListener(e -> {
            try {
                auth.registerAdmin(usernameField.getText().trim(),
                        new String(passwordField.getPassword()));
                loadAll();
                clearForm();
                JOptionPane.showMessageDialog(this, "Admin user created.");
            } catch (Exception ex) { err(ex); }
        });

        refresh.addActionListener(e -> loadAll());
        clear.addActionListener(e -> clearForm());

        loadAll();
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (User u : auth.getAllUsers()) {
                model.addRow(new Object[]{
                        u.getUsername(),
                        u.getRole(),
                        u.getLinkedStudentId() == null ? "" : u.getLinkedStudentId()
                });
            }
        } catch (Exception ex) { err(ex); }
    }
git remote set-url origin https://declanmmango-tech:YOUR_TOKEN@github.com/declanmmango-tech/chuka-srms.git 
    private void clearForm() {
        usernameField.setText("");
        passwordField.setText("");
        studentIdField.setText("");
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}