package com.chuka.srms.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExaminationResultServiceTest {

    @Test
    void gradeAFor70AndAbove() {
        assertEquals("A", ExaminationResultService.calculateGrade(70));
        assertEquals("A", ExaminationResultService.calculateGrade(100));
    }

    @Test
    void gradeBFor60To69() {
        assertEquals("B", ExaminationResultService.calculateGrade(60));
        assertEquals("B", ExaminationResultService.calculateGrade(69));
    }

    @Test
    void gradeCFor50To59() {
        assertEquals("C", ExaminationResultService.calculateGrade(50));
        assertEquals("C", ExaminationResultService.calculateGrade(59));
    }

    @Test
    void gradeDFor40To49() {
        assertEquals("D", ExaminationResultService.calculateGrade(40));
        assertEquals("D", ExaminationResultService.calculateGrade(49));
    }

    @Test
    void gradeFForBelow40() {
        assertEquals("F", ExaminationResultService.calculateGrade(0));
        assertEquals("F", ExaminationResultService.calculateGrade(39));
    }
}