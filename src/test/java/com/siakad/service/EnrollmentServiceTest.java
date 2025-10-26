package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EnrollmentServiceTest {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;

    @BeforeEach
    void setUp() {
        studentRepository = mock(StudentRepository.class);
        courseRepository = mock(CourseRepository.class);
        notificationService = mock(NotificationService.class);
        gradeCalculator = mock(GradeCalculator.class);

        enrollmentService = new EnrollmentService(
                studentRepository, courseRepository, notificationService, gradeCalculator
        );
    }

    // -------------------------
    // TEST ENROLL COURSE (MOCK)
    // -------------------------
    @Test
    void testEnrollCourse_Success() {
        Student student = new Student();
        student.setStudentId("S001");
        student.setEmail("student@example.com");
        student.setAcademicStatus("ACTIVE");

        Course course = new Course();
        course.setCourseCode("CS101");
        course.setCourseName("Pemrograman");
        course.setCapacity(40);
        course.setEnrolledCount(35);

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(true);

        Enrollment enrollment = enrollmentService.enrollCourse("S001", "CS101");

        assertNotNull(enrollment.getEnrollmentId());
        assertEquals("S001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals("APPROVED", enrollment.getStatus());
        assertTrue(enrollment.getEnrollmentDate().isBefore(LocalDateTime.now().plusSeconds(5)));

        verify(courseRepository, times(1)).update(course);
        verify(notificationService, times(1)).sendEmail(
                eq("student@example.com"),
                eq("Enrollment Confirmation"),
                contains("Pemrograman")
        );
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_StudentSuspended() {
        Student s = new Student();
        s.setStudentId("S001");
        s.setAcademicStatus("SUSPENDED");
        when(studentRepository.findById("S001")).thenReturn(s);

        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_CourseNotFound() {
        Student s = new Student();
        s.setStudentId("S001");
        s.setAcademicStatus("ACTIVE");
        when(studentRepository.findById("S001")).thenReturn(s);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        Student s = new Student();
        s.setStudentId("S001");
        s.setAcademicStatus("ACTIVE");

        Course c = new Course();
        c.setCourseCode("CS101");
        c.setCapacity(30);
        c.setEnrolledCount(30);

        when(studentRepository.findById("S001")).thenReturn(s);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(c);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        Student s = new Student();
        s.setStudentId("S001");
        s.setAcademicStatus("ACTIVE");

        Course c = new Course();
        c.setCourseCode("CS101");
        c.setCapacity(30);
        c.setEnrolledCount(10);

        when(studentRepository.findById("S001")).thenReturn(s);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(c);
        when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("S001", "CS101"));
    }

    // -------------------------
    // TEST VALIDATE CREDIT LIMIT (STUB)
    // -------------------------
    @Test
    void testValidateCreditLimit_WithinLimit() {
        Student student = new Student();
        student.setStudentId("S001");
        student.setGpa(3.2);

        when(studentRepository.findById("S001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(3.2)).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertTrue(result);
    }

    @Test
    void testValidateCreditLimit_ExceedsLimit() {
        Student student = new Student();
        student.setStudentId("S001");
        student.setGpa(2.1);

        when(studentRepository.findById("S001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(2.1)).thenReturn(18);

        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertFalse(result);
    }

    @Test
    void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("S001", 18));
    }

    // -------------------------
    // TEST DROP COURSE (STUB)
    // -------------------------
    @Test
    void testDropCourse_Success() {
        Student student = new Student();
        student.setStudentId("S001");
        student.setEmail("mail@test.com");

        Course course = new Course();
        course.setCourseCode("CS101");
        course.setCourseName("Algoritma");
        course.setEnrolledCount(10);

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

        enrollmentService.dropCourse("S001", "CS101");

        ArgumentCaptor<Course> courseCaptor = ArgumentCaptor.forClass(Course.class);
        verify(courseRepository).update(courseCaptor.capture());
        assertEquals(9, courseCaptor.getValue().getEnrolledCount());

        verify(notificationService).sendEmail(
                eq("mail@test.com"),
                eq("Course Drop Confirmation"),
                contains("Algoritma")
        );
    }

    @Test
    void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "CS101"));
    }

    @Test
    void testDropCourse_CourseNotFound() {
        Student s = new Student();
        s.setStudentId("S001");
        when(studentRepository.findById("S001")).thenReturn(s);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "CS101"));
    }
}
