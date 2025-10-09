package com.example.mapping.service;

import java.util.List;

import com.example.mapping.Entity.Enrollment;

public interface EnrollmentService {

    List<Enrollment> getAllEnrollments();

    Enrollment getEnrollmentById(Integer id);

    List<Enrollment> getByStudentId(Integer studentId);

    Enrollment addEnrollment(Enrollment enrollment);

    void deleteEnrollment(Integer id);
}
