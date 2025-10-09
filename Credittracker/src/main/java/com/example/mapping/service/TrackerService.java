package com.example.mapping.service;

import org.springframework.stereotype.Service;

import com.example.mapping.Entity.Enrollment;
import com.example.mapping.repository.EnrollmentRepository;

import java.util.*;

@Service
public class TrackerService {
    private final EnrollmentRepository enrollmentRepo;

    public TrackerService(EnrollmentRepository enrollmentRepo) {
        this.enrollmentRepo = enrollmentRepo;
    }

    public Map<String, Object> getSemesterSummary(Integer studentId, String semester) { 
        List<Enrollment> list = enrollmentRepo.findByStudentIdAndSemester(studentId, semester);
        int totalCredits = list.stream().mapToInt(e -> e.getCourse().getCredits()).sum();
        double totalPoints = list.stream()
            .mapToDouble(e -> e.getCourse().getCredits() * e.getGradePoints()).sum();
        double gpa = totalCredits == 0 ? 0.0 : totalPoints / totalCredits;

        Map<String,Object> res = new HashMap<>();
        res.put("semester", semester);
        res.put("totalCredits", totalCredits);
        res.put("gpa", Math.round(gpa * 100.0) / 100.0); 
        return res;
    }

    public Map<String,Object> getCumulativeSummary(Integer studentId) {
        List<Enrollment> list = enrollmentRepo.findByStudentId(studentId);
        int totalCredits = list.stream().mapToInt(e -> e.getCourse().getCredits()).sum();
        double totalPoints = list.stream()
            .mapToDouble(e -> e.getCourse().getCredits() * e.getGradePoints()).sum();
        double cgpa = totalCredits == 0 ? 0.0 : totalPoints / totalCredits;

        Map<String,Object> res = new HashMap<>();
        res.put("totalCredits", totalCredits);
        res.put("cgpa", Math.round(cgpa * 100.0) / 100.0);
        return res;
    }
}