package com.example.mapping.Entity;

import jakarta.persistence.*;

@Entity
public class Enrollment {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    private Student student;

    @ManyToOne(optional = false)
    private Course course;

    private String semester;
    private String grade;
    private Double gradePoints;

    public Enrollment() {}
    
    public Enrollment(Student student, Course course, String semester, String grade, Double gradePoints) {
        this.student = student;
        this.course = course;
        this.semester = semester;
        this.grade = grade;
        this.gradePoints = gradePoints;
    }
    
    // Getters and setters remain the same
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public Double getGradePoints() { return gradePoints; }
    public void setGradePoints(Double gradePoints) { this.gradePoints = gradePoints; }
}