package com.example.mapping.service;

import java.util.List;

import com.example.mapping.Entity.Course;

public interface CourseService {

    List<Course> getAllCourses();

    Course getCourseById(Integer id);

    Course addCourse(Course course);

    void deleteCourse(Integer id);
}
