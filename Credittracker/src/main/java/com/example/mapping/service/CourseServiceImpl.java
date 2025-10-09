package com.example.mapping.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.mapping.Entity.Course;
import com.example.mapping.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repo;

    public CourseServiceImpl(CourseRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    @Override
    public Course getCourseById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    @Override
    public void deleteCourse(Integer id) {
        repo.deleteById(id);
    }
}
