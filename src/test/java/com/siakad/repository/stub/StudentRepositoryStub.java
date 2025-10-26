package com.siakad.repository.stub;

import com.siakad.model.Course;
import com.siakad.model.Student;
import com.siakad.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Stub untuk StudentRepository.
 * Mengembalikan data statis (dummy) agar bisa digunakan untuk unit test tanpa database.
 */
public class StudentRepositoryStub implements StudentRepository {

    @Override
    public Student findById(String studentId) {
        // Data dummy — seolah-olah mahasiswa ditemukan di database
        return new Student(
                studentId,
                "Bintang Saputra",
                "bintang@example.com",
                "Teknik Informatika",
                5,
                3.75,
                "ACTIVE"
        );
    }

    @Override
    public void update(Student student) {
        // Tidak ada aksi sungguhan — hanya simulasi
        System.out.println("Stub: Data mahasiswa berhasil di-update (dummy).");
    }

    @Override
    public List<Course> getCompletedCourses(String studentId) {
        // Mengembalikan daftar mata kuliah dummy
        List<Course> courses = new ArrayList<>();

        // Contoh data statis (sesuaikan dengan konstruktor di Course.java)
        courses.add(new Course(
                "IF101", "Algoritma dan Pemrograman", 3,
                30, 25, "Pak Budi"
        ));
        courses.add(new Course(
                "IF202", "Struktur Data", 3,
                40, 35, "Bu Sari"
        ));

        return courses;
    }
}
