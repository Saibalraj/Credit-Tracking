package com.example.mapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mapping.Entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
}