package com.example.mapping.controller;

import org.springframework.web.bind.annotation.*;

import com.example.mapping.Entity.Enrollment;
import com.example.mapping.repository.EnrollmentRepository;

import java.util.*;

@RestController
@RequestMapping("/api")
//@CrossOrigin(origins = "http://localhost:4200")
public class EnrollmentController {
    private final EnrollmentRepository repo;
    
    public EnrollmentController(EnrollmentRepository repo) { 
        this.repo = repo; 
    }

    @GetMapping("/student/{id}")
    public List<Enrollment> getByStudentId(@PathVariable Integer id) {
        return repo.findByStudentId(id);
    }

    @PostMapping("/enrollments")
    public Enrollment createEnrollment(@RequestBody Enrollment e) {
        return repo.save(e);
    }
    
    @GetMapping("/getalldata")
    public List<Enrollment> getAllEnrollments() {
        return repo.findAll();
    }
}