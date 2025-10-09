package com.example.mapping.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.mapping.Entity.Enrollment;
import com.example.mapping.repository.EnrollmentRepository;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository repo;

    public EnrollmentServiceImpl(EnrollmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Enrollment> getAllEnrollments() {
        return repo.findAll();
    }

    @Override
    public Enrollment getEnrollmentById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Enrollment> getByStudentId(Integer studentId) {
        return repo.findByStudentId(studentId);
    }

    @Override
    public Enrollment addEnrollment(Enrollment enrollment) {
        return repo.save(enrollment);
    }

    @Override
    public void deleteEnrollment(Integer id) {
        repo.deleteById(id);
    }
}
