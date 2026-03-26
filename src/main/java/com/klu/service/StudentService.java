package com.klu.service;

import org.springframework.stereotype.Service;

import com.klu.repository.StudentRepository;
import com.klu.student.Student;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student save(Student student) {
        return repo.save(student);
    }

    public Student update(Long id, Student student) {
        Student s = repo.findById(id).orElseThrow();
        s.setFirstName(student.getFirstName());
        s.setLastName(student.getLastName());
        s.setEmail(student.getEmail());
        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}