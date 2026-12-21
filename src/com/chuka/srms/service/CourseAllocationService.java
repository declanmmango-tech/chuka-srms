package com.chuka.srms.service;

import com.chuka.srms.dao.CourseAllocationDAO;
import com.chuka.srms.model.CourseAllocation;
import com.chuka.srms.util.DAOFactory;

import java.util.List;
import java.util.Optional;

public class CourseAllocationService {
    private final CourseAllocationDAO dao = DAOFactory.allocationDAO();

    public void addAllocation(CourseAllocation a) throws Exception {
        dao.addAllocation(a);
    }

    public void updateAllocation(CourseAllocation a) throws Exception {
        dao.updateAllocation(a);
    }

    public void deleteAllocation(String id) throws Exception {
        dao.deleteAllocation(id);
    }

    public Optional<CourseAllocation> getAllocationById(String id) throws Exception {
        return dao.getAllocationById(id);
    }

    public List<CourseAllocation> getAllAllocations() throws Exception {
        return dao.getAllAllocations();
    }

    public List<CourseAllocation> getAllocationsByTutor(String tutorId, int semester, int year) throws Exception {
        return dao.getAllocationsByTutor(tutorId, semester, year);
    }
}