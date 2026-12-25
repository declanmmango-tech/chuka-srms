package com.chuka.srms.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.chuka.srms.model.User;
import com.chuka.srms.service.AuthService;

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
        JButton resetPassword = new JButton("Reset Password");
        JButton refresh = new JButton("Refresh");
        JButton clear = new JButton("Clear Form");
        btns.add(addStudentUser);
        btns.add(addAdminUser);
        btns.add(resetPassword);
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

        resetPassword.addActionListener(e -> doResetPassword());
        refresh.addActionListener(e -> loadAll());
        clear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                usernameField.setText(model.getValueAt(r, 0).toString());
                studentIdField.setText(
                        model.getValueAt(r, 2) == null ? "" : model.getValueAt(r, 2).toString());
            }
        });

        loadAll();
    }

    private void doResetPassword() {
        String target = usernameField.getText().trim();
        if (target.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Select a user in the table or enter a username first.",
                    "Reset Password", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String newPw = JOptionPane.showInputDialog(this,
                "Enter new password for '" + target + "':",
                "Reset Password", JOptionPane.PLAIN_MESSAGE);
        if (newPw == null) return;

        try {
            auth.adminResetPassword(target, newPw);
            JOptionPane.showMessageDialog(this,
                    "Password reset for user: " + target);
        } catch (Exception ex) { err(ex); }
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

    private void clearForm() {
        usernameField.setText("");
        passwordField.setText("");
        studentIdField.setText("");
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}