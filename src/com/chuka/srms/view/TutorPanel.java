package com.chuka.srms.view;

import com.chuka.srms.model.Tutor;
import com.chuka.srms.service.TutorService;
import com.chuka.srms.util.IdGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TutorPanel extends JPanel {
    private final TutorService service = new TutorService();
    private final JTextField idField = new JTextField(10);
    private final JTextField firstField = new JTextField(10);
    private final JTextField lastField = new JTextField(10);
    private final JTextField deptField = new JTextField(15);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "First", "Last", "Department"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public TutorPanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new GridLayout(2, 4, 5, 5));
        form.add(new JLabel("Tutor ID:")); form.add(idField);
        form.add(new JLabel("First Name:")); form.add(firstField);
        form.add(new JLabel("Last Name:")); form.add(lastField);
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
            try { service.addTutor(read()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        upd.addActionListener(e -> {
            try { service.updateTutor(read()); loadAll(); }
            catch (Exception ex) { err(ex); }
        });
        del.addActionListener(e -> {
            try { service.deleteTutor(idField.getText().trim()); loadAll(); clearForm(); }
            catch (Exception ex) { err(ex); }
        });
        all.addActionListener(e -> loadAll());
        clear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                idField.setText(model.getValueAt(r, 0).toString());
                firstField.setText(model.getValueAt(r, 1).toString());
                lastField.setText(model.getValueAt(r, 2).toString());
                deptField.setText(model.getValueAt(r, 3).toString());
            }
        });

        loadAll();
        idField.setText(IdGenerator.nextTutorId());
        idField.setEditable(false);
    }

    private Tutor read() {
        return new Tutor(idField.getText().trim(), firstField.getText().trim(),
                lastField.getText().trim(), deptField.getText().trim());
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (Tutor t : service.getAllTutors())
                model.addRow(new Object[]{t.getTutorId(), t.getFirstName(), t.getLastName(), t.getDepartment()});
        } catch (Exception ex) { err(ex); }
    }

    private void clearForm() {
        idField.setText(IdGenerator.nextTutorId());
        firstField.setText(""); lastField.setText(""); deptField.setText("");
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}