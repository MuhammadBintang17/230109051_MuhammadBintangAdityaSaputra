package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseGradeTest {

    private CourseGrade courseGrade;

    @BeforeEach
    void setUp() {
        courseGrade = new CourseGrade("CS101", 3, 4.0);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("CS101", courseGrade.getCourseCode());
        assertEquals(3, courseGrade.getCredits());
        assertEquals(4.0, courseGrade.getGradePoint());
    }

    @Test
    void testSetters() {
        courseGrade.setCourseCode("CS202");
        courseGrade.setCredits(4);
        courseGrade.setGradePoint(3.5);

        assertEquals("CS202", courseGrade.getCourseCode());
        assertEquals(4, courseGrade.getCredits());
        assertEquals(3.5, courseGrade.getGradePoint());
    }

    @Test
    void testDefaultConstructor() {
        CourseGrade cg = new CourseGrade();

        // Nilai awal harus null/0 sesuai tipe data default Java
        assertNull(cg.getCourseCode());
        assertEquals(0, cg.getCredits());
        assertEquals(0.0, cg.getGradePoint());
    }
}
