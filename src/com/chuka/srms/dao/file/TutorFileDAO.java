package com.chuka.srms.dao.file;

import com.chuka.srms.dao.TutorDAO;
import com.chuka.srms.model.Tutor;
import com.chuka.srms.util.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class TutorFileDAO implements TutorDAO {
    private static final Path FILE = Paths.get("data/tutors.txt");

    @Override
    public void addTutor(Tutor t) throws Exception {
        FileUtil.writeLine(FILE, t.toString(), true);
    }

    @Override
    public void updateTutor(Tutor t) throws Exception {
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String l : FileUtil.readAllLines(FILE)) {
            Tutor e = Tutor.fromString(l);
            if (e.getTutorId().equals(t.getTutorId())) {
                out.add(t.toString());
                found = true;
            } else {
                out.add(l);
            }
        }
        if (!found) throw new NoSuchElementException("Tutor not found: " + t.getTutorId());
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public void deleteTutor(String id) throws Exception {
        List<String> out = new ArrayList<>();
        for (String l : FileUtil.readAllLines(FILE)) {
            if (!Tutor.fromString(l).getTutorId().equals(id)) out.add(l);
        }
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public Optional<Tutor> getTutorById(String id) throws Exception {
        return getAllTutors().stream()
                .filter(t -> t.getTutorId().equals(id))
                .findFirst();
    }

    @Override
    public List<Tutor> getAllTutors() throws Exception {
        return FileUtil.readAllLines(FILE).stream()
                .filter(l -> !l.isBlank())
                .map(Tutor::fromString)
                .collect(Collectors.toList());
    }
}