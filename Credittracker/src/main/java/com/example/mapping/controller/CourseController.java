package com.example.mapping.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.example.mapping.Entity.Course;
import com.example.mapping.service.CourseService;

@RestController
@RequestMapping("/api")
//@CrossOrigin(origins = "http://localhost:4200")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Integer id) {
        return service.getCourseById(id);
    }

    @PostMapping("/course")
    public Course addCourse(@RequestBody Course course) {
        return service.addCourse(course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Integer id) {
        service.deleteCourse(id);
    }
}
