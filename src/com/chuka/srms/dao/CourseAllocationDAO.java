package com.chuka.srms.dao;

import com.chuka.srms.model.CourseAllocation;
import java.util.List;
import java.util.Optional;

public interface CourseAllocationDAO {
    void addAllocation(CourseAllocation a) throws Exception;
    void updateAllocation(CourseAllocation a) throws Exception;
    void deleteAllocation(String allocationId) throws Exception;
    Optional<CourseAllocation> getAllocationById(String allocationId) throws Exception;
    List<CourseAllocation> getAllAllocations() throws Exception;
    List<CourseAllocation> getAllocationsByTutor(String tutorId, int semester, int year) throws Exception;
}