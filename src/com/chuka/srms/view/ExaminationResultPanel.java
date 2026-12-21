package com.chuka.srms.view;

import com.chuka.srms.model.Enrollment;
import com.chuka.srms.model.ExaminationResult;
import com.chuka.srms.service.EnrollmentService;
import com.chuka.srms.service.ExaminationResultService;
import com.chuka.srms.util.IdGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ExaminationResultPanel extends JPanel {
    private final ExaminationResultService service = new ExaminationResultService();
    private final EnrollmentService enrollmentService = new EnrollmentService();

    private final JTextField resultIdField = new JTextField(12);
    private final JComboBox<String> enrollmentCombo = new JComboBox<>();
    private final JTextField scoreField = new JTextField(5);
    private final JTextField gradeField = new JTextField(5);
    private final JTextField semesterField = new JTextField(5);
    private final JTextField yearField = new JTextField(5);

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Result ID", "Enrollment", "Score", "Grade", "Sem", "Year"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public ExaminationResultPanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.add(new JLabel("Result ID:")); form.add(resultIdField);
        form.add(new JLabel("Enrollment ID:")); form.add(enrollmentCombo);
        form.add(new JLabel("Score:")); form.add(scoreField);
        form.add(new JLabel("Grade:")); form.add(gradeField);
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
            try { service.addResult(read()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        upd.addActionListener(e -> {
            try { service.updateResult(read()); loadAll(); }
            catch (Exception ex) { err(ex); }
        });
        del.addActionListener(e -> {
            try { service.deleteResult(resultIdField.getText().trim()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        all.addActionListener(e -> loadAll());
        clear.addActionListener(e -> clearForm());
        refresh.addActionListener(e -> refreshDropdown());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                resultIdField.setText(model.getValueAt(r, 0).toString());
                enrollmentCombo.setSelectedItem(model.getValueAt(r, 1).toString());
                scoreField.setText(model.getValueAt(r, 2).toString());
                gradeField.setText(model.getValueAt(r, 3).toString());
                semesterField.setText(model.getValueAt(r, 4).toString());
                yearField.setText(model.getValueAt(r, 5).toString());
            }
        });

        refreshDropdown();
        loadAll();
        resultIdField.setText(IdGenerator.nextResultId());
        resultIdField.setEditable(false);
    }

    private void refreshDropdown() {
        try {
            enrollmentCombo.removeAllItems();
            for (Enrollment en : enrollmentService.getAllEnrollments())
                enrollmentCombo.addItem(en.getEnrollmentId());
        } catch (Exception ex) { err(ex); }
    }

    private ExaminationResult read() {
        return new ExaminationResult(
                resultIdField.getText().trim(),
                (String) enrollmentCombo.getSelectedItem(),
                Integer.parseInt(scoreField.getText().trim()),
                gradeField.getText().trim(),
                Integer.parseInt(semesterField.getText().trim()),
                Integer.parseInt(yearField.getText().trim())
        );
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (ExaminationResult r : service.getAllResults())
                model.addRow(new Object[]{r.getResultId(), r.getEnrollmentId(), r.getScore(),
                        r.getGrade(), r.getSemester(), r.getYear()});
        } catch (Exception ex) { err(ex); }
    }

    private void clearForm() {
        resultIdField.setText(IdGenerator.nextResultId());
        scoreField.setText(""); gradeField.setText("");
        semesterField.setText(""); yearField.setText("");
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}