package com.chuka.srms.dao.file;

import com.chuka.srms.dao.CourseDAO;
import com.chuka.srms.model.Course;
import com.chuka.srms.util.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class CourseFileDAO implements CourseDAO {
    private static final Path FILE = Paths.get("data/courses.txt");

    @Override
    public void addCourse(Course c) throws Exception {
        FileUtil.writeLine(FILE, c.toString(), true);
    }

    @Override
    public void updateCourse(Course c) throws Exception {
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String l : FileUtil.readAllLines(FILE)) {
            Course e = Course.fromString(l);
            if (e.getCourseId().equals(c.getCourseId())) {
                out.add(c.toString());
                found = true;
            } else {
                out.add(l);
            }
        }
        if (!found) throw new NoSuchElementException("Course not found: " + c.getCourseId());
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public void deleteCourse(String id) throws Exception {
        List<String> out = new ArrayList<>();
        for (String l : FileUtil.readAllLines(FILE)) {
            if (!Course.fromString(l).getCourseId().equals(id)) out.add(l);
        }
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public Optional<Course> getCourseById(String id) throws Exception {
        return getAllCourses().stream()
                .filter(c -> c.getCourseId().equals(id))
                .findFirst();
    }

    @Override
    public List<Course> getAllCourses() throws Exception {
        return FileUtil.readAllLines(FILE).stream()
                .filter(l -> !l.isBlank())
                .map(Course::fromString)
                .collect(Collectors.toList());
    }
}