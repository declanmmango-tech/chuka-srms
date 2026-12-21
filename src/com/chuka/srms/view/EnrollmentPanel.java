package com.chuka.srms.view;

import com.chuka.srms.model.Course;
import com.chuka.srms.model.Enrollment;
import com.chuka.srms.model.Student;
import com.chuka.srms.service.CourseService;
import com.chuka.srms.service.EnrollmentService;
import com.chuka.srms.service.StudentService;
import com.chuka.srms.util.IdGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class EnrollmentPanel extends JPanel {
    private final EnrollmentService service = new EnrollmentService();
    private final StudentService studentService = new StudentService();
    private final CourseService courseService = new CourseService();

    private final JTextField enrollmentIdField = new JTextField(12);
    private final JComboBox<String> studentCombo = new JComboBox<>();
    private final JComboBox<String> courseCombo = new JComboBox<>();
    private final JTextField semesterField = new JTextField(5);
    private final JTextField yearField = new JTextField(5);
    private final JTextField dateField = new JTextField(12); // yyyy-MM-dd

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Enrollment ID", "Student", "Course", "Sem", "Year", "Date"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public EnrollmentPanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.add(new JLabel("Enrollment ID:")); form.add(enrollmentIdField);
        form.add(new JLabel("Student:")); form.add(studentCombo);
        form.add(new JLabel("Course:")); form.add(courseCombo);
        form.add(new JLabel("Semester:")); form.add(semesterField);
        form.add(new JLabel("Year:")); form.add(yearField);
        form.add(new JLabel("Date (yyyy-MM-dd):")); form.add(dateField);
        add(form, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout());
        JButton add = new JButton("Add");
        JButton upd = new JButton("Update");
        JButton del = new JButton("Delete");
        JButton all = new JButton("View All");
        JButton clear = new JButton("Clear Form");
        JButton refreshCombos = new JButton("Refresh Lists");
        btns.add(add); btns.add(upd); btns.add(del); btns.add(all);
        btns.add(clear); btns.add(refreshCombos);
        add(btns, BorderLayout.SOUTH);

        add.addActionListener(e -> {
            try { service.addEnrollment(read()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        upd.addActionListener(e -> {
            try { service.updateEnrollment(read()); loadAll(); }
            catch (Exception ex) { err(ex); }
        });
        del.addActionListener(e -> {
            try { service.deleteEnrollment(enrollmentIdField.getText().trim()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        all.addActionListener(e -> loadAll());
        clear.addActionListener(e -> clearForm());
        refreshCombos.addActionListener(e -> refreshDropdowns());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                enrollmentIdField.setText(model.getValueAt(r, 0).toString());
                studentCombo.setSelectedItem(model.getValueAt(r, 1).toString());
                courseCombo.setSelectedItem(model.getValueAt(r, 2).toString());
                semesterField.setText(model.getValueAt(r, 3).toString());
                yearField.setText(model.getValueAt(r, 4).toString());
                dateField.setText(model.getValueAt(r, 5).toString());
            }
        });

        refreshDropdowns();
        loadAll();
        enrollmentIdField.setText(IdGenerator.nextEnrollmentId());
        enrollmentIdField.setEditable(false);
    }

    private void refreshDropdowns() {
        try {
            studentCombo.removeAllItems();
            for (Student s : studentService.getAllStudents()) studentCombo.addItem(s.getStudentId());

            courseCombo.removeAllItems();
            for (Course c : courseService.getAllCourses()) courseCombo.addItem(c.getCourseId());
        } catch (Exception ex) { err(ex); }
    }

    private Enrollment read() {
        return new Enrollment(
                enrollmentIdField.getText().trim(),
                (String) studentCombo.getSelectedItem(),
                (String) courseCombo.getSelectedItem(),
                Integer.parseInt(semesterField.getText().trim()),
                Integer.parseInt(yearField.getText().trim()),
                LocalDate.parse(dateField.getText().trim())
        );
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (Enrollment e : service.getAllEnrollments())
                model.addRow(new Object[]{e.getEnrollmentId(), e.getStudentId(), e.getCourseId(),
                        e.getSemester(), e.getYear(), e.getEnrollmentDate()});
        } catch (Exception ex) { err(ex); }
    }

    private void clearForm() {
        enrollmentIdField.setText(IdGenerator.nextEnrollmentId());
        semesterField.setText(""); yearField.setText(""); dateField.setText("");
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}