package com.example.mapping.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {

	  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    private String code;
	    private String title;
	    private String type;  
	    private int credits;
	    private int semesterOffered;

	    public Course() {}
	    public Course(String code, String title, String type, int credits, int semesterOffered) {
	        this.code = code;
	        this.title = title;
	        this.type = type;
	        this.credits = credits;
	        this.semesterOffered = semesterOffered;  
	        
	    }
		public Integer getId() {
			return id;
		}
		public void setId(Integer id) {
			this.id = id;
		}
		public String getCode() {
			return code;
		}
		public void setCode(String code) {
			this.code = code;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public int getCredits() {
			return credits;
		}
		public void setCredits(int credits) {
			this.credits = credits;
		}
		public int getSemesterOffered() {
			return semesterOffered;
		}
		public void setSemesterOffered(int semesterOffered) {
			this.semesterOffered = semesterOffered;
		}
		
		
		public Course(Integer id, String code, String title, String type, int credits, int semesterOffered) {
			super();
			this.id = id;
			this.code = code;
			this.title = title;
			this.type = type;
			this.credits = credits;
			this.semesterOffered = semesterOffered;
		}
		
		@Override
		public String toString() {
			return "Course [id=" + id + ", code=" + code + ", title=" + title + ", type=" + type + ", credits="
					+ credits + ", semesterOffered=" + semesterOffered + "]";
		}
	
}
