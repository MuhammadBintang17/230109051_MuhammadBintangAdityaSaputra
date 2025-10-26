package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk GradeCalculator
 * Menguji perhitungan IPK, status akademik, dan batas SKS
 */
public class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    // ---------- TEST calculateGPA() ----------

    @Test
    @DisplayName("Hitung IPK dengan beberapa nilai valid")
    void testCalculateGPA_ValidGrades() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("Matematika", 3, 4.0),
                new CourseGrade("Algoritma", 3, 3.0),
                new CourseGrade("Jaringan", 2, 2.0)
        );

        double result = calculator.calculateGPA(grades);
        assertEquals(3.13, result);
    }

    @Test
    @DisplayName("Hitung IPK dengan list kosong harus 0.0")
    void testCalculateGPA_EmptyList() {
        double result = calculator.calculateGPA(Collections.emptyList());
        assertEquals(0.0, result);
    }

    @Test
    @DisplayName("Hitung IPK dengan total SKS nol harus 0.0")
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("Tes", 0, 3.0)
        );
        double result = calculator.calculateGPA(grades);
        assertEquals(0.0, result);
    }

    @Test
    @DisplayName("Harus lempar exception jika grade point > 4.0")
    void testCalculateGPA_GradePointAbove4() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("Tes", 3, 5.0)
        );
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(grades));
    }

    @Test
    @DisplayName("Harus lempar exception jika grade point negatif")
    void testCalculateGPA_GradePointNegative() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("Tes", 3, -1.0)
        );
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(grades));
    }

    @Test
    @DisplayName("Hitung IPK dengan input null harus 0.0")
    void testCalculateGPA_NullInput() {
        double result = calculator.calculateGPA(null);
        assertEquals(0.0, result);
    }

    // ---------- TEST determineAcademicStatus() ----------

    @Test
    @DisplayName("Status semester 1-2: IPK >= 2.0 harus ACTIVE")
    void testDetermineStatus_Semester1to2_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 1));
    }

    @Test
    @DisplayName("Status semester 1-2: IPK < 2.0 harus PROBATION")
    void testDetermineStatus_Semester1to2_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.5, 2));
    }

    @Test
    @DisplayName("Semester 3-4: IPK >= 2.25 → ACTIVE")
    void testDetermineStatus_Semester3to4_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.3, 3));
    }

    @Test
    @DisplayName("Semester 3-4: IPK 2.0-2.24 → PROBATION")
    void testDetermineStatus_Semester3to4_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.1, 4));
    }

    @Test
    @DisplayName("Semester 3-4: IPK < 2.0 → SUSPENDED")
    void testDetermineStatus_Semester3to4_Suspended() {
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.8, 4));
    }

    @Test
    @DisplayName("Semester 5+: IPK >= 2.5 → ACTIVE")
    void testDetermineStatus_Semester5Plus_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(3.0, 6));
    }

    @Test
    @DisplayName("Semester 5+: IPK 2.0-2.49 → PROBATION")
    void testDetermineStatus_Semester5Plus_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.2, 7));
    }

    @Test
    @DisplayName("Semester 5+: IPK < 2.0 → SUSPENDED")
    void testDetermineStatus_Semester5Plus_Suspended() {
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.5, 5));
    }

    @Test
    @DisplayName("Harus lempar exception jika GPA < 0 atau > 4")
    void testDetermineStatus_InvalidGPA() {
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(-1, 1));
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(4.5, 1));
    }

    @Test
    @DisplayName("Harus lempar exception jika semester < 1")
    void testDetermineStatus_InvalidSemester() {
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(3.0, 0));
    }

    // ---------- TEST calculateMaxCredits() ----------

    @Test
    @DisplayName("IPK >= 3.0 → 24 SKS")
    void testCalculateMaxCredits_24() {
        assertEquals(24, calculator.calculateMaxCredits(3.1));
    }

    @Test
    @DisplayName("IPK 2.5–2.99 → 21 SKS")
    void testCalculateMaxCredits_21() {
        assertEquals(21, calculator.calculateMaxCredits(2.7));
    }

    @Test
    @DisplayName("IPK 2.0–2.49 → 18 SKS")
    void testCalculateMaxCredits_18() {
        assertEquals(18, calculator.calculateMaxCredits(2.2));
    }

    @Test
    @DisplayName("IPK < 2.0 → 15 SKS")
    void testCalculateMaxCredits_15() {
        assertEquals(15, calculator.calculateMaxCredits(1.9));
    }

    @Test
    @DisplayName("Harus lempar exception jika GPA tidak valid")
    void testCalculateMaxCredits_InvalidGPA() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(-0.1));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(4.5));
    }
}
