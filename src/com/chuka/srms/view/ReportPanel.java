package com.chuka.srms.view;

import com.chuka.srms.model.User;
import com.chuka.srms.service.AuthService;
import com.chuka.srms.service.ReportService;

import javax.swing.*;
import java.awt.*;

public class ReportPanel extends JPanel {
    private final ReportService service = new ReportService();

    private final JTextField arg1Field = new JTextField(15);
    private final JTextField arg2Field = new JTextField(5);
    private final JTextField arg3Field = new JTextField(5);

    private final JTextArea output = new JTextArea();

    public ReportPanel() {
        setLayout(new BorderLayout(5, 5));

        JPanel form = new JPanel(new FlowLayout());
        form.add(new JLabel("ID (Student/Course/Tutor):")); form.add(arg1Field);
        form.add(new JLabel("Semester:")); form.add(arg2Field);
        form.add(new JLabel("Year:")); form.add(arg3Field);
        add(form, BorderLayout.NORTH);

        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(new JScrollPane(output), BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout());
        JButton transcript = new JButton("Student Transcript");
        JButton courseReport = new JButton("Course Enrollment");
        JButton tutorReport = new JButton("Tutor Load");
        JButton gradReport = new JButton("Graduation Eligibility");
        JButton probReport = new JButton("On Probation");
        JButton clear = new JButton("Clear Output");

        btns.add(transcript);
        btns.add(courseReport);
        btns.add(tutorReport);
        btns.add(gradReport);
        btns.add(probReport);
        btns.add(clear);
        add(btns, BorderLayout.SOUTH);

        transcript.addActionListener(e -> {
            try {
                output.setText(service.generateStudentTranscript(arg1Field.getText().trim()));
            } catch (Exception ex) { err(ex); }
        });

        courseReport.addActionListener(e -> {
            try {
                output.setText(service.generateCourseEnrollmentReport(
                        arg1Field.getText().trim(),
                        Integer.parseInt(arg2Field.getText().trim()),
                        Integer.parseInt(arg3Field.getText().trim())));
            } catch (Exception ex) { err(ex); }
        });

        tutorReport.addActionListener(e -> {
            try {
                output.setText(service.generateTutorCourseLoadReport(
                        arg1Field.getText().trim(),
                        Integer.parseInt(arg2Field.getText().trim()),
                        Integer.parseInt(arg3Field.getText().trim())));
            } catch (Exception ex) { err(ex); }
        });

        gradReport.addActionListener(e -> {
            try {
                output.setText(service.generateGraduationEligibilityReport());
            } catch (Exception ex) { err(ex); }
        });

        probReport.addActionListener(e -> {
            try {
                output.setText(service.generateProbationReport());
            } catch (Exception ex) { err(ex); }
        });

        clear.addActionListener(e -> output.setText(""));

        // Role-based lock for STUDENT users
        User current = AuthService.getCurrentUser();
        if (current != null && current.getRole() == User.Role.STUDENT) {
            String linkedId = current.getLinkedStudentId();
            arg1Field.setText(linkedId != null ? linkedId : "");
            arg1Field.setEditable(false);

            // Disable admin-only reports
            courseReport.setEnabled(false);
            tutorReport.setEnabled(false);
            gradReport.setEnabled(false);
            probReport.setEnabled(false);
        }
    }

    private void err(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}