package com.chuka.srms.view;

import com.chuka.srms.model.Course;
import com.chuka.srms.model.CourseAllocation;
import com.chuka.srms.model.Tutor;
import com.chuka.srms.service.CourseAllocationService;
import com.chuka.srms.service.CourseService;
import com.chuka.srms.service.TutorService;
import com.chuka.srms.util.IdGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CourseAllocationPanel extends JPanel {
    private final CourseAllocationService service = new CourseAllocationService();
    private final CourseService courseService = new CourseService();
    private final TutorService tutorService = new TutorService();

    private final JTextField allocationIdField = new JTextField(12);
    private final JComboBox<String> courseCombo = new JComboBox<>();
    private final JComboBox<String> tutorCombo = new JComboBox<>();
    private final JTextField semesterField = new JTextField(5);
    private final JTextField yearField = new JTextField(5);

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Allocation ID", "Course", "Tutor", "Sem", "Year"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public CourseAllocationPanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.add(new JLabel("Allocation ID:")); form.add(allocationIdField);
        form.add(new JLabel("Course:")); form.add(courseCombo);
        form.add(new JLabel("Tutor:")); form.add(tutorCombo);
        form.add(new JLabel("Semester:")); form.add(semesterField);
        form.add(new JLabel("Year:")); form.add(yearField);
        add(form, BorderLayout.NORTH);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout());
        JButton add = new JButton("Add");
        JButton upd = new JButton("Update");
        JButton del = new JButton("Delete");
        JButton all = new JButton("View All");
        JButton clear = new JButton("Clear Form");
        JButton refresh = new JButton("Refresh Lists");
        btns.add(add); btns.add(upd); btns.add(del); btns.add(all);
        btns.add(clear); btns.add(refresh);
        add(btns, BorderLayout.SOUTH);

        add.addActionListener(e -> {
            try { service.addAllocation(read()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        upd.addActionListener(e -> {
            try { service.updateAllocation(read()); loadAll(); }
            catch (Exception ex) { err(ex); }
        });
        del.addActionListener(e -> {
            try { service.deleteAllocation(allocationIdField.getText().trim()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        all.addActionListener(e -> loadAll());
        clear.addActionListener(e -> clearForm());
        refresh.addActionListener(e -> refreshDropdowns());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                allocationIdField.setText(model.getValueAt(r, 0).toString());
                courseCombo.setSelectedItem(model.getValueAt(r, 1).toString());
                tutorCombo.setSelectedItem(model.getValueAt(r, 2).toString());
                semesterField.setText(model.getValueAt(r, 3).toString());
                yearField.setText(model.getValueAt(r, 4).toString());
            }
        });

        refreshDropdowns();
        loadAll();
        allocationIdField.setText(IdGenerator.nextAllocationId());
        allocationIdField.setEditable(false);
    }

    private void refreshDropdowns() {
        try {
            courseCombo.removeAllItems();
            for (Course c : courseService.getAllCourses()) courseCombo.addItem(c.getCourseId());

            tutorCombo.removeAllItems();
            for (Tutor t : tutorService.getAllTutors()) tutorCombo.addItem(t.getTutorId());
        } catch (Exception ex) { err(ex); }
    }

    private CourseAllocation read() {
        return new CourseAllocation(
                allocationIdField.getText().trim(),
                (String) courseCombo.getSelectedItem(),
                (String) tutorCombo.getSelectedItem(),
                Integer.parseInt(semesterField.getText().trim()),
                Integer.parseInt(yearField.getText().trim())
        );
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (CourseAllocation a : service.getAllAllocations())
                model.addRow(new Object[]{a.getAllocationId(), a.getCourseId(),
                        a.getTutorId(), a.getSemester(), a.getYear()});
        } catch (Exception ex) { err(ex); }
    }

    private void clearForm() {
        allocationIdField.setText(IdGenerator.nextAllocationId());
        semesterField.setText(""); yearField.setText("");
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}