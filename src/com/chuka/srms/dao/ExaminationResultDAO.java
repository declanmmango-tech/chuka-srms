package com.chuka.srms.dao;

import com.chuka.srms.model.ExaminationResult;
import java.util.List;
import java.util.Optional;

public interface ExaminationResultDAO {
    void addResult(ExaminationResult r) throws Exception;
    void updateResult(ExaminationResult r) throws Exception;
    void deleteResult(String resultId) throws Exception;
    Optional<ExaminationResult> getResultById(String resultId) throws Exception;
    List<ExaminationResult> getAllResults() throws Exception;
    Optional<ExaminationResult> getResultByEnrollment(String enrollmentId) throws Exception;
}