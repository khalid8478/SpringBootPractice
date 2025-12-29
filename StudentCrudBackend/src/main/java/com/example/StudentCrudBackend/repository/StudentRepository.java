package com.example.StudentCrudBackend.repository;


import com.example.StudentCrudBackend.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
