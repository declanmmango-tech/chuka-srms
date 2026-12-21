package com.chuka.srms.service;

import com.chuka.srms.dao.ExaminationResultDAO;
import com.chuka.srms.model.ExaminationResult;
import com.chuka.srms.util.DAOFactory;

import java.util.List;
import java.util.Optional;

public class ExaminationResultService {
    private final ExaminationResultDAO dao = DAOFactory.resultDAO();

    public static String calculateGrade(int score) {
        if (score >= 70) return "A";
        if (score >= 60) return "B";
        if (score >= 50) return "C";
        if (score >= 40) return "D";
        return "F";
    }

    public void addResult(ExaminationResult r) throws Exception {
        r.setGrade(calculateGrade(r.getScore()));
        dao.addResult(r);
    }

    public void updateResult(ExaminationResult r) throws Exception {
        r.setGrade(calculateGrade(r.getScore()));
        dao.updateResult(r);
    }

    public void deleteResult(String id) throws Exception {
        dao.deleteResult(id);
    }

    public Optional<ExaminationResult> getResultById(String id) throws Exception {
        return dao.getResultById(id);
    }

    public List<ExaminationResult> getAllResults() throws Exception {
        return dao.getAllResults();
    }

    public Optional<ExaminationResult> getResultByEnrollment(String enrollmentId) throws Exception {
        return dao.getResultByEnrollment(enrollmentId);
    }
}