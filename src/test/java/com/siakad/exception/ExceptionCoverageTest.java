package com.siakad.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Menguji seluruh custom exception untuk memastikan konstruktor, pesan, dan penyebab (cause)
 * berfungsi dengan benar serta dapat dilempar (throw) dalam konteks nyata.
 */
public class ExceptionCoverageTest {

    @Test
    @DisplayName("Test CourseFullException constructors & throw")
    void testCourseFullException() {
        CourseFullException e1 = new CourseFullException("Course is full");
        assertEquals("Course is full", e1.getMessage());

        Throwable cause = new RuntimeException("Root cause");
        CourseFullException e2 = new CourseFullException("Full", cause);
        assertEquals("Full", e2.getMessage());
        assertEquals(cause, e2.getCause());

        // Uji exception benar-benar dilempar
        Exception thrown = assertThrows(CourseFullException.class, () -> {
            throw new CourseFullException("Capacity reached");
        });
        assertEquals("Capacity reached", thrown.getMessage());
    }

    @Test
    @DisplayName("Test CourseNotFoundException constructors & throw")
    void testCourseNotFoundException() {
        CourseNotFoundException e1 = new CourseNotFoundException("Course not found");
        assertEquals("Course not found", e1.getMessage());

        Throwable cause = new RuntimeException("Root cause");
        CourseNotFoundException e2 = new CourseNotFoundException("Not found", cause);
        assertEquals("Not found", e2.getMessage());
        assertEquals(cause, e2.getCause());

        Exception thrown = assertThrows(CourseNotFoundException.class, () -> {
            throw new CourseNotFoundException("Course missing");
        });
        assertEquals("Course missing", thrown.getMessage());
    }

    @Test
    @DisplayName("Test EnrollmentException constructors & throw")
    void testEnrollmentException() {
        EnrollmentException e1 = new EnrollmentException("Enrollment failed");
        assertEquals("Enrollment failed", e1.getMessage());

        Throwable cause = new RuntimeException("Root cause");
        EnrollmentException e2 = new EnrollmentException("Enroll error", cause);
        assertEquals("Enroll error", e2.getMessage());
        assertEquals(cause, e2.getCause());

        Exception thrown = assertThrows(EnrollmentException.class, () -> {
            throw new EnrollmentException("Invalid enrollment data");
        });
        assertEquals("Invalid enrollment data", thrown.getMessage());
    }

    @Test
    @DisplayName("Test PrerequisiteNotMetException constructors & throw")
    void testPrerequisiteNotMetException() {
        PrerequisiteNotMetException e1 = new PrerequisiteNotMetException("Prerequisite not met");
        assertEquals("Prerequisite not met", e1.getMessage());

        Throwable cause = new RuntimeException("Root cause");
        PrerequisiteNotMetException e2 = new PrerequisiteNotMetException("Not met", cause);
        assertEquals("Not met", e2.getMessage());
        assertEquals(cause, e2.getCause());

        Exception thrown = assertThrows(PrerequisiteNotMetException.class, () -> {
            throw new PrerequisiteNotMetException("CS101 not completed");
        });
        assertEquals("CS101 not completed", thrown.getMessage());
    }

    @Test
    @DisplayName("Test StudentNotFoundException constructors & throw")
    void testStudentNotFoundException() {
        StudentNotFoundException e1 = new StudentNotFoundException("Student not found");
        assertEquals("Student not found", e1.getMessage());

        Throwable cause = new RuntimeException("Root cause");
        StudentNotFoundException e2 = new StudentNotFoundException("Not found", cause);
        assertEquals("Not found", e2.getMessage());
        assertEquals(cause, e2.getCause());

        Exception thrown = assertThrows(StudentNotFoundException.class, () -> {
            throw new StudentNotFoundException("Student ID S001 not found");
        });
        assertEquals("Student ID S001 not found", thrown.getMessage());
    }
}
