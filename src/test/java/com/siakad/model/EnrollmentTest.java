package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    private Enrollment enrollment;
    private LocalDateTime now;

    @BeforeEach
    void setUp() {
        now = LocalDateTime.now();
        enrollment = new Enrollment("E001", "S123", "CS101", now, "APPROVED");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("E001", enrollment.getEnrollmentId());
        assertEquals("S123", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void testSetters() {
        LocalDateTime newDate = LocalDateTime.now().plusDays(1);

        enrollment.setEnrollmentId("E002");
        enrollment.setStudentId("S456");
        enrollment.setCourseCode("CS202");
        enrollment.setEnrollmentDate(newDate);
        enrollment.setStatus("PENDING");

        assertEquals("E002", enrollment.getEnrollmentId());
        assertEquals("S456", enrollment.getStudentId());
        assertEquals("CS202", enrollment.getCourseCode());
        assertEquals(newDate, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testDefaultConstructor() {
        Enrollment e = new Enrollment();
        assertNull(e.getEnrollmentId());
        assertNull(e.getStudentId());
        assertNull(e.getCourseCode());
        assertNull(e.getEnrollmentDate());
        assertNull(e.getStatus());
    }
}
