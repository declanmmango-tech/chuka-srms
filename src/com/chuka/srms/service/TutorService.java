package com.chuka.srms.service;

import com.chuka.srms.dao.TutorDAO;
import com.chuka.srms.model.Tutor;
import com.chuka.srms.util.DAOFactory;

import java.util.List;
import java.util.Optional;

public class TutorService {
    private final TutorDAO dao = DAOFactory.tutorDAO();

    public void addTutor(Tutor t) throws Exception {
        if (t.getTutorId() == null || t.getTutorId().isBlank())
            throw new IllegalArgumentException("Tutor ID cannot be empty");
        if (dao.getTutorById(t.getTutorId()).isPresent())
            throw new IllegalArgumentException("Tutor ID already exists: " + t.getTutorId());
        dao.addTutor(t);
    }

    public void updateTutor(Tutor t) throws Exception {
        dao.updateTutor(t);
    }

    public void deleteTutor(String id) throws Exception {
        dao.deleteTutor(id);
    }

    public Optional<Tutor> getTutorById(String id) throws Exception {
        return dao.getTutorById(id);
    }

    public List<Tutor> getAllTutors() throws Exception {
        return dao.getAllTutors();
    }
}