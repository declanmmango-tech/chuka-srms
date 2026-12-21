package com.chuka.srms.view;

import com.chuka.srms.model.Student;
import com.chuka.srms.service.AcademicProgressionService;
import com.chuka.srms.service.StudentService;
import com.chuka.srms.util.IdGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class StudentPanel extends JPanel {
    private final StudentService service = new StudentService();
    private final AcademicProgressionService progressionService = new AcademicProgressionService();

    private final JTextField idField = new JTextField(15);
    private final JTextField firstField = new JTextField(15);
    private final JTextField lastField = new JTextField(15);
    private final JTextField dobField = new JTextField(15);
    private final JTextField majorField = new JTextField(15);
    private final JTextField semField = new JTextField(5);
    private final JTextField yearField = new JTextField(5);
    private final JTextField statusField = new JTextField(15);

    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JTextField searchField = new JTextField(15);

    public StudentPanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(4, 4, 5, 5));
        form.add(new JLabel("Student ID:")); form.add(idField);
        form.add(new JLabel("First Name:")); form.add(firstField);
        form.add(new JLabel("Last Name:")); form.add(lastField);
        form.add(new JLabel("DOB (yyyy-MM-dd):")); form.add(dobField);
        form.add(new JLabel("Major:")); form.add(majorField);
        form.add(new JLabel("Semester:")); form.add(semField);
        form.add(new JLabel("Year:")); form.add(yearField);
        form.add(new JLabel("Status:")); form.add(statusField);
        add(form, BorderLayout.NORTH);

        String[] cols = {"ID", "First", "Last", "DOB", "Major", "Sem", "Year", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewAllBtn = new JButton("View All");
        JButton clearBtn = new JButton("Clear Form");
        JButton promoteBtn = new JButton("Promote");
        JButton gradBtn = new JButton("Clear for Graduation");
        JButton searchBtn = new JButton("Search");

        buttons.add(addBtn); buttons.add(updateBtn); buttons.add(deleteBtn);
        buttons.add(viewAllBtn); buttons.add(clearBtn);
        buttons.add(promoteBtn); buttons.add(gradBtn);
        buttons.add(new JLabel("Search:")); buttons.add(searchField); buttons.add(searchBtn);
        add(buttons, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> doAdd());
        updateBtn.addActionListener(e -> doUpdate());
        deleteBtn.addActionListener(e -> doDelete());
        viewAllBtn.addActionListener(e -> loadAll());
        clearBtn.addActionListener(e -> clearForm());
        promoteBtn.addActionListener(e -> doPromote());
        gradBtn.addActionListener(e -> doGraduate());
        searchBtn.addActionListener(e -> doSearch());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                idField.setText(tableModel.getValueAt(r, 0).toString());
                firstField.setText(tableModel.getValueAt(r, 1).toString());
                lastField.setText(tableModel.getValueAt(r, 2).toString());
                dobField.setText(tableModel.getValueAt(r, 3).toString());
                majorField.setText(tableModel.getValueAt(r, 4).toString());
                semField.setText(tableModel.getValueAt(r, 5).toString());
                yearField.setText(tableModel.getValueAt(r, 6).toString());
                statusField.setText(tableModel.getValueAt(r, 7).toString());
            }
        });

        loadAll();
        idField.setText(IdGenerator.nextStudentId()); 
        idField.setEditable(false); 
    }

    private Student readForm() {
        return new Student(
                idField.getText().trim(),
                firstField.getText().trim(),
                lastField.getText().trim(),
                LocalDate.parse(dobField.getText().trim()),
                majorField.getText().trim(),
                Integer.parseInt(semField.getText().trim()),
                Integer.parseInt(yearField.getText().trim()),
                statusField.getText().trim()
        );
    }

    private void doAdd() {
        try {
            service.addStudent(readForm());
            loadAll();
            clearForm();
            JOptionPane.showMessageDialog(this, "Student added.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void doUpdate() {
        try {
            service.updateStudent(readForm());
            loadAll();
            JOptionPane.showMessageDialog(this, "Student updated.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void doDelete() {
        try {
            service.deleteStudent(idField.getText().trim());
            loadAll();
            clearForm();
            JOptionPane.showMessageDialog(this, "Student deleted.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void doPromote() {
        try {
            progressionService.promoteStudent(idField.getText().trim());
            loadAll();
            JOptionPane.showMessageDialog(this, "Student promoted.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void doGraduate() {
        try {
            progressionService.clearForGraduation(idField.getText().trim());
            loadAll();
            JOptionPane.showMessageDialog(this, "Cleared for graduation.");
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void doSearch() {
        String q = searchField.getText().trim().toLowerCase();
        try {
            List<Student> all = service.getAllStudents();
            tableModel.setRowCount(0);
            for (Student s : all) {
                if (s.getStudentId().toLowerCase().contains(q)
                        || s.getFirstName().toLowerCase().contains(q)
                        || s.getLastName().toLowerCase().contains(q)) {
                    addRow(s);
                }
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void loadAll() {
        try {
            tableModel.setRowCount(0);
            for (Student s : service.getAllStudents()) addRow(s);
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void addRow(Student s) {
        tableModel.addRow(new Object[]{
                s.getStudentId(), s.getFirstName(), s.getLastName(),
                s.getDateOfBirth(), s.getMajor(), s.getCurrentSemester(),
                s.getCurrentYear(), s.getAcademicStatus()
        });
    }

    private void clearForm() {
        idField.setText(IdGenerator.nextStudentId()); // re-generate next ID
        firstField.setText(""); lastField.setText("");
        dobField.setText(""); majorField.setText(""); semField.setText("");
        yearField.setText(""); statusField.setText("");
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage() != null ? ex.getMessage() : ex.toString(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}