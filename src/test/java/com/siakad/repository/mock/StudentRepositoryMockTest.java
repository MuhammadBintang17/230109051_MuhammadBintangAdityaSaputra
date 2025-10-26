package com.siakad.repository.mock;

import com.siakad.model.Course;
import com.siakad.model.Student;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StudentRepositoryMockTest {

    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository = Mockito.mock(StudentRepository.class);
    }

    @Test
    void testFindById_Mock() {
        Student dummyStudent = new Student(
                "S001",
                "Bintang",
                "bintang@example.com",
                "Informatika",
                5,
                3.8,
                "ACTIVE"
        );

        when(studentRepository.findById("S001")).thenReturn(dummyStudent);

        Student result = studentRepository.findById("S001");

        assertNotNull(result);
        assertEquals("Bintang", result.getName());
        verify(studentRepository, times(1)).findById("S001");
    }

    @Test
    void testGetCompletedCourses_Mock() {
        List<Course> dummyCourses = Arrays.asList(
                new Course("IF101", "Algoritma", 3, 40, 35, "Pak Budi"),
                new Course("IF102", "Struktur Data", 3, 40, 30, "Bu Sari")
        );

        when(studentRepository.getCompletedCourses("S001")).thenReturn(dummyCourses);

        List<Course> result = studentRepository.getCompletedCourses("S001");

        assertEquals(2, result.size());
        assertEquals("Algoritma", result.get(0).getCourseName());
        assertEquals("Struktur Data", result.get(1).getCourseName());

        verify(studentRepository, times(1)).getCompletedCourses("S001");
    }
}
