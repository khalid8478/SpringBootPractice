package com.example.StudentCrudBackend.service.impl;

import com.example.StudentCrudBackend.entity.Student;
import com.example.StudentCrudBackend.repository.StudentRepository;
import com.example.StudentCrudBackend.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setFirstname(student.getFirstname());
            existing.setLastname(student.getLastname());
            existing.setDepartment(student.getDepartment());
            existing.setEmail(student.getEmail());
            existing.setAddress(student.getAddress());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}