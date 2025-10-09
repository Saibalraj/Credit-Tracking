package com.example.mapping.service;

import java.util.List;

import com.example.mapping.Entity.Student;

public interface StudentService {

	Student addStudent(Student st);

	List<Student> getAllStudents();

	String updateStudent(int id, Student st);

	String deleteStudent(int id);

	void saveAllStudent(String students);

	void createStudent(List<Student> students);

	void saveAllStudent(List<Student> students);

	





}
