package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test lengkap untuk Course.java
 * Mencakup semua konstruktor, getter, setter, dan percabangan addPrerequisite()
 */
class CourseTest {

    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("CS101", "Pemrograman Dasar", 3, 40, 10, "Dr. Andi");
    }

    @Test
    @DisplayName("Uji konstruktor utama dan semua getter")
    void testConstructorAndGetters() {
        assertEquals("CS101", course.getCourseCode());
        assertEquals("Pemrograman Dasar", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(10, course.getEnrolledCount());
        assertEquals("Dr. Andi", course.getLecturer());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    @DisplayName("Uji semua setter untuk Course")
    void testSetters() {
        course.setCourseCode("CS102");
        course.setCourseName("Struktur Data");
        course.setCredits(4);
        course.setCapacity(35);
        course.setEnrolledCount(20);
        course.setLecturer("Dr. Budi");

        assertEquals("CS102", course.getCourseCode());
        assertEquals("Struktur Data", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(35, course.getCapacity());
        assertEquals(20, course.getEnrolledCount());
        assertEquals("Dr. Budi", course.getLecturer());
    }

    @Test
    @DisplayName("Uji addPrerequisite() saat list tidak null")
    void testAddPrerequisite_Normal() {
        course.addPrerequisite("CS001");
        course.addPrerequisite("CS002");

        List<String> prerequisites = course.getPrerequisites();
        assertEquals(2, prerequisites.size());
        assertTrue(prerequisites.contains("CS001"));
        assertTrue(prerequisites.contains("CS002"));
    }

    @Test
    @DisplayName("Uji setPrerequisites() dengan list baru")
    void testSetPrerequisites() {
        List<String> prereqs = Arrays.asList("CS001", "CS002", "CS003");
        course.setPrerequisites(prereqs);

        assertEquals(3, course.getPrerequisites().size());
        assertEquals("CS002", course.getPrerequisites().get(1));
    }

    @Test
    @DisplayName("Uji konstruktor default")
    void testDefaultConstructor() {
        Course newCourse = new Course();

        assertNotNull(newCourse.getPrerequisites());
        assertTrue(newCourse.getPrerequisites().isEmpty());
    }

    @Test
    @DisplayName("Uji addPrerequisite() ketika prerequisites masih null (branch coverage)")
    void testAddPrerequisite_WhenNullList() {
        Course c = new Course();
        c.setPrerequisites(null); // buat prerequisites null agar if() dieksekusi

        c.addPrerequisite("CS000"); // trigger kondisi if (this.prerequisites == null)

        assertNotNull(c.getPrerequisites());
        assertEquals(1, c.getPrerequisites().size());
        assertEquals("CS000", c.getPrerequisites().get(0));
    }
}
