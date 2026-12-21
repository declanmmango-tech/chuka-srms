package com.chuka.srms.dao.file;

import com.chuka.srms.dao.ExaminationResultDAO;
import com.chuka.srms.model.ExaminationResult;
import com.chuka.srms.util.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class ExaminationResultFileDAO implements ExaminationResultDAO {
    private static final Path FILE = Paths.get("data/examination_results.txt");

    @Override
    public void addResult(ExaminationResult r) throws Exception {
        FileUtil.writeLine(FILE, r.toString(), true);
    }

    @Override
    public void updateResult(ExaminationResult r) throws Exception {
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String l : FileUtil.readAllLines(FILE)) {
            ExaminationResult x = ExaminationResult.fromString(l);
            if (x.getResultId().equals(r.getResultId())) {
                out.add(r.toString());
                found = true;
            } else {
                out.add(l);
            }
        }
        if (!found) throw new NoSuchElementException("Result not found: " + r.getResultId());
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public void deleteResult(String id) throws Exception {
        List<String> out = new ArrayList<>();
        for (String l : FileUtil.readAllLines(FILE)) {
            if (!ExaminationResult.fromString(l).getResultId().equals(id)) out.add(l);
        }
        FileUtil.writeAllLines(FILE, out);
    }

    @Override
    public Optional<ExaminationResult> getResultById(String id) throws Exception {
        return getAllResults().stream()
                .filter(r -> r.getResultId().equals(id))
                .findFirst();
    }

    @Override
    public List<ExaminationResult> getAllResults() throws Exception {
        return FileUtil.readAllLines(FILE).stream()
                .filter(l -> !l.isBlank())
                .map(ExaminationResult::fromString)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ExaminationResult> getResultByEnrollment(String enrollmentId) throws Exception {
        return getAllResults().stream()
                .filter(r -> r.getEnrollmentId().equals(enrollmentId))
                .findFirst();
    }
}