package com.example.mapping.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mapping.Entity.Student;
import com.example.mapping.repository.StudentRepository;

@Service
public abstract class StudentServiceImpl implements StudentService {

	@Autowired
   private StudentRepository studentRepository;

	@Override
	public Student addStudent(Student student) {
		studentRepository.save(student);
		//return "Employee created in database successfully"; 
		return student;
	}

	@Override
	public String updateStudent(int id, Student student){
		// TODO Auto-generated method stub
		if(studentRepository.existsById(id)){
			student.setId(id);
			studentRepository.save(student);
			return "Student updated successfully";
		}else {
			return "Student not found in database";
		}
			
	}

	@Override
	public String deleteStudent(int id){
		 if (studentRepository.existsById(id)) {
		        studentRepository.deleteById(id);
		        return "Student deleted successfully";
		    } else {
		        return "Invalid Student id";
		    }
		}

	@Override
	public void createStudent(List<Student> students) {
		// TODO Auto-generated method stub
		studentRepository.saveAll(students);
	}

	@Override
	public void saveAllStudent(List<Student> students) {
		// TODO Auto-generated method stub
		studentRepository.saveAll(students);
	}

	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}
}
