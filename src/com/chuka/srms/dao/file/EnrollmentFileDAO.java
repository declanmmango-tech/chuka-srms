package com.chuka.srms.dao.file;

import com.chuka.srms.dao.EnrollmentDAO;
import com.chuka.srms.model.Enrollment;
import com.chuka.srms.util.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class EnrollmentFileDAO implements EnrollmentDAO {
    private static final Path FILE = Paths.get("data/enrollments.txt");

    @Override
    public void addEnrollment(Enrollment e) throws Exception {
        FileUtil.writeLine(FILE, e.toString(), true);
    }

    @Override
    public void updateEnrollment(Enrollment e) throws Exception {
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String l : FileUtil.readAllLines(FILE)) {
            Enrollment x = Enrollment.fromString(l);
            if (x.getEnrollmentId().equals(e.getEnrollmentId())) {
                out.add(e.toString());
                found = true;
            } else {
                out.add(l);
            }
        }
        if (!found) throw new NoSuchElementException("Enrollment not found: " + e.getEnrollmentId());
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public void deleteEnrollment(String id) throws Exception {
        List<String> out = new ArrayList<>();
        for (String l : FileUtil.readAllLines(FILE)) {
            if (!Enrollment.fromString(l).getEnrollmentId().equals(id)) out.add(l);
        }
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public Optional<Enrollment> getEnrollmentById(String id) throws Exception {
        return getAllEnrollments().stream()
                .filter(e -> e.getEnrollmentId().equals(id))
                .findFirst();
    }

    @Override
    public List<Enrollment> getAllEnrollments() throws Exception {
        return FileUtil.readAllLines(FILE).stream()
                .filter(l -> !l.isBlank())
                .map(Enrollment::fromString)
                .collect(Collectors.toList());
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudent(String studentId) throws Exception {
        return getAllEnrollments().stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudentSemester(String studentId, int semester, int year) throws Exception {
        return getAllEnrollments().stream()
                .filter(e -> e.getStudentId().equals(studentId)
                        && e.getSemester() == semester
                        && e.getYear() == year)
                .collect(Collectors.toList());
    }
}