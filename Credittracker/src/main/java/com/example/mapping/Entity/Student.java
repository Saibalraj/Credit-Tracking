package com.example.mapping.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; 
    private int rollNo;
    private String name;
    private String program;
    private int requiredCredits;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getProgram() {
		return program;
	}
	public void setProgram(String program) {
		this.program = program;
	}
	public int getRequiredCredits() {
		return requiredCredits;
	}
	public void setRequiredCredits(int requiredCredits) {
		this.requiredCredits = requiredCredits;
	}
	public Student(int id, int rollNo, String name, String program, int requiredCredits) {
		super();
		this.id = id;
		this.rollNo = rollNo;
		this.name = name;
		this.program = program;
		this.requiredCredits = requiredCredits;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", rollNo=" + rollNo + ", name=" + name + ", program=" + program
				+ ", requiredCredits=" + requiredCredits + "]";
	}
	
}