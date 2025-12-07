package com.java.spring.demo.domain;

import java.util.List;
import java.util.Optional;

import com.java.spring.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> findAll() {
        return repo.findAll();
    }

    public Optional<Student> findById(Long id) {
        return repo.findById(id);
    }

    public Student save(Student student) {
        return repo.save(student);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public void clear() {
        // Using Spring Data JPA deleteAll to clear the table
        repo.deleteAll();
    }
}
