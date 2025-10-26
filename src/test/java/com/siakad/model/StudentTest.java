package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student("S001", "Budi Santoso", "budi@campus.ac.id",
                "Informatika", 5, 3.75, "ACTIVE");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("S001", student.getStudentId());
        assertEquals("Budi Santoso", student.getName());
        assertEquals("budi@campus.ac.id", student.getEmail());
        assertEquals("Informatika", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(3.75, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testSetters() {
        student.setStudentId("S002");
        student.setName("Siti Aminah");
        student.setEmail("siti@campus.ac.id");
        student.setMajor("Sistem Informasi");
        student.setSemester(3);
        student.setGpa(3.25);
        student.setAcademicStatus("PROBATION");

        assertEquals("S002", student.getStudentId());
        assertEquals("Siti Aminah", student.getName());
        assertEquals("siti@campus.ac.id", student.getEmail());
        assertEquals("Sistem Informasi", student.getMajor());
        assertEquals(3, student.getSemester());
        assertEquals(3.25, student.getGpa());
        assertEquals("PROBATION", student.getAcademicStatus());
    }

    @Test
    void testDefaultConstructor() {
        Student s = new Student();

        assertNull(s.getStudentId());
        assertNull(s.getName());
        assertNull(s.getEmail());
        assertNull(s.getMajor());
        assertEquals(0, s.getSemester());
        assertEquals(0.0, s.getGpa());
        assertNull(s.getAcademicStatus());
    }
}
