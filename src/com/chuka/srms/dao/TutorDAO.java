package com.chuka.srms.dao;

import com.chuka.srms.model.Tutor;
import java.util.List;
import java.util.Optional;

public interface TutorDAO {
    void addTutor(Tutor t) throws Exception;
    void updateTutor(Tutor t) throws Exception;
    void deleteTutor(String tutorId) throws Exception;
    Optional<Tutor> getTutorById(String tutorId) throws Exception;
    List<Tutor> getAllTutors() throws Exception;
}