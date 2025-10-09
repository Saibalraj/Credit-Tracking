package com.example.mapping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mapping.Entity.Student;
import com.example.mapping.service.StudentService;

@RestController
@RequestMapping("/api")

public class StudentController {


	@Autowired
	private StudentService studentService;
	

	
	
	
	//create Student
	@PostMapping("/student")
    public Student addStudent(@RequestBody Student st) {
        return studentService.addStudent(st);
    }
		
	@GetMapping("/getAllstudents")
	public List<Student> getAllstudents() {
		return studentService.getAllStudents();
	}

	//update Student
	@PutMapping("/updatestudents/{id}")
	public String updatestudent(@PathVariable int id,@RequestBody Student st) {
		return studentService.updateStudent(id,st);
	} 
	
	//delete Student
	@DeleteMapping("/stu/{id}")
	public String deleteStudent(@PathVariable int id) {
		return studentService.deleteStudent(id);
	}
	
	@PostMapping("/StuAll")
	public String createMultipleStudent(@RequestBody String students) {
		studentService.saveAllStudent(students);
		return"all student saved";
		
		
		
		
		
		
	}
}