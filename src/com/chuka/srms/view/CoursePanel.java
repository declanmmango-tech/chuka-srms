package com.chuka.srms.view;

import com.chuka.srms.model.Course;
import com.chuka.srms.service.CourseService;
import com.chuka.srms.util.IdGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CoursePanel extends JPanel {
    private final CourseService service = new CourseService();
    private final JTextField idField = new JTextField(10);
    private final JTextField nameField = new JTextField(20);
    private final JTextField creditsField = new JTextField(5);
    private final JTextField deptField = new JTextField(15);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Name", "Credits", "Department"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public CoursePanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(2, 4, 5, 5));
        form.add(new JLabel("Course ID:")); form.add(idField);
        form.add(new JLabel("Name:")); form.add(nameField);
        form.add(new JLabel("Credits:")); form.add(creditsField);
        form.add(new JLabel("Department:")); form.add(deptField);
        add(form, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout());
        JButton add = new JButton("Add");
        JButton upd = new JButton("Update");
        JButton del = new JButton("Delete");
        JButton all = new JButton("View All");
        JButton clear = new JButton("Clear Form");
        btns.add(add); btns.add(upd); btns.add(del); btns.add(all); btns.add(clear);
        add(btns, BorderLayout.SOUTH);

        add.addActionListener(e -> {
            try { service.addCourse(read()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        upd.addActionListener(e -> {
            try { service.updateCourse(read()); loadAll(); }
            catch (Exception ex) { err(ex); }
        });
        del.addActionListener(e -> {
            try { service.deleteCourse(idField.getText().trim()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        all.addActionListener(e -> loadAll());
        clear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                idField.setText(model.getValueAt(r, 0).toString());
                nameField.setText(model.getValueAt(r, 1).toString());
                creditsField.setText(model.getValueAt(r, 2).toString());
                deptField.setText(model.getValueAt(r, 3).toString());
            }
        });

        loadAll();
        idField.setText(IdGenerator.nextCourseId());
        idField.setEditable(false);
    }

    private Course read() {
        return new Course(idField.getText().trim(), nameField.getText().trim(),
                Integer.parseInt(creditsField.getText().trim()), deptField.getText().trim());
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (Course c : service.getAllCourses())
                model.addRow(new Object[]{c.getCourseId(), c.getCourseName(), c.getCredits(), c.getDepartment()});
        } catch (Exception ex) { err(ex); }
    }

    private void clearForm() {
        idField.setText(IdGenerator.nextCourseId());
        nameField.setText(""); creditsField.setText(""); deptField.setText("");
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}