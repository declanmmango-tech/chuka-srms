package com.chuka.srms.dao.file;

import com.chuka.srms.dao.CourseAllocationDAO;
import com.chuka.srms.model.CourseAllocation;
import com.chuka.srms.util.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class CourseAllocationFileDAO implements CourseAllocationDAO {
    private static final Path FILE = Paths.get("data/course_allocations.txt");

    @Override
    public void addAllocation(CourseAllocation a) throws Exception {
        FileUtil.writeLine(FILE, a.toString(), true);
    }

    @Override
    public void updateAllocation(CourseAllocation a) throws Exception {
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String l : FileUtil.readAllLines(FILE)) {
            CourseAllocation x = CourseAllocation.fromString(l);
            if (x.getAllocationId().equals(a.getAllocationId())) {
                out.add(a.toString());
                found = true;
            } else {
                out.add(l);
            }
        }
        if (!found) throw new NoSuchElementException("Allocation not found: " + a.getAllocationId());
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public void deleteAllocation(String id) throws Exception {
        List<String> out = new ArrayList<>();
        for (String l : FileUtil.readAllLines(FILE)) {
            if (!CourseAllocation.fromString(l).getAllocationId().equals(id)) out.add(l);
        }
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public Optional<CourseAllocation> getAllocationById(String id) throws Exception {
        return getAllAllocations().stream()
                .filter(a -> a.getAllocationId().equals(id))
                .findFirst();
    }

    @Override
    public List<CourseAllocation> getAllAllocations() throws Exception {
        return FileUtil.readAllLines(FILE).stream()
                .filter(l -> !l.isBlank())
                .map(CourseAllocation::fromString)
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseAllocation> getAllocationsByTutor(String tutorId, int semester, int year) throws Exception {
        return getAllAllocations().stream()
                .filter(a -> a.getTutorId().equals(tutorId)
                        && a.getSemester() == semester
                        && a.getYear() == year)
                .collect(Collectors.toList());
    }
}