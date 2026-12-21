
package com.chuka.srms.dao.file;

import com.chuka.srms.dao.StudentDAO;
import com.chuka.srms.model.Enrollment;
import com.chuka.srms.model.ExaminationResult;
import com.chuka.srms.model.Student;
import com.chuka.srms.util.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentFileDAO implements StudentDAO {
    private static final Path FILE = Paths.get("data/students.txt");

    @Override
    public void addStudent(Student s) throws Exception {
        if (getStudentById(s.getStudentId()).isPresent())
            throw new IllegalArgumentException("Student already exists: " + s.getStudentId());
        FileUtil.writeLine(FILE, s.toString(), true);
    }

    @Override
    public void updateStudent(Student s) throws Exception {
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String l : FileUtil.readAllLines(FILE)) {
            Student e = Student.fromString(l);
            if (e.getStudentId().equals(s.getStudentId())) {
                out.add(s.toString());
                found = true;
            } else {
                out.add(l);
            }
        }
        if (!found) throw new NoSuchElementException("Student not found: " + s.getStudentId());
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public void deleteStudent(String id) throws Exception {
        List<String> out = new ArrayList<>();
        for (String l : FileUtil.readAllLines(FILE)) {
            if (!Student.fromString(l).getStudentId().equals(id)) out.add(l);
        }
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public Optional<Student> getStudentById(String id) throws Exception {
        return getAllStudents().stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst();
    }

    @Override
    public List<Student> getAllStudents() throws Exception {
        return FileUtil.readAllLines(FILE).stream()
                .filter(l -> !l.isBlank())
                .map(Student::fromString)
                .collect(Collectors.toList());
    }

    @Override
    public int countPassedCourses(String studentId, int semester, int year) throws Exception {
        List<Enrollment> enrollments = new EnrollmentFileDAO()
                .getEnrollmentsByStudentSemester(studentId, semester, year);
        ExaminationResultFileDAO resultDAO = new ExaminationResultFileDAO();
        int count = 0;
        for (Enrollment e : enrollments) {
            Optional<ExaminationResult> r = resultDAO.getResultByEnrollment(e.getEnrollmentId());
            if (r.isPresent() && r.get().getScore() > 40) count++;
        }
        return count;
    }

    @Override
    public boolean hasMetGraduationRequirements(String studentId) throws Exception {
        Student s = getStudentById(studentId)
                .orElseThrow(() -> new NoSuchElementException("Student not found: " + studentId));
        if (s.getCurrentYear() < 4) return false;

        List<Enrollment> all = new EnrollmentFileDAO().getEnrollmentsByStudent(studentId);
        Map<String, Integer> passedByTerm = new HashMap<>();
        ExaminationResultFileDAO resultDAO = new ExaminationResultFileDAO();

        for (Enrollment e : all) {
            Optional<ExaminationResult> r = resultDAO.getResultByEnrollment(e.getEnrollmentId());
            if (r.isPresent() && r.get().getScore() > 40) {
                String key = "Y" + e.getYear() + "S" + e.getSemester();
                passedByTerm.merge(key, 1, Integer::sum);
            }
        }
        return !passedByTerm.isEmpty()
                && passedByTerm.values().stream().allMatch(c -> c >= 10);
    }
}