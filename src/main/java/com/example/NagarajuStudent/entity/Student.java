package com.example.NagarajuStudent.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;


@Entity
@Table(name="student")
public class Student {
	@Id
	Long id;
	String name;
	String course;
	Double fee;
	public Long getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getCourse() {
		return course;
	}
	
	public Double getFee() {
		return fee;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public void setFee(Double fee) {
		this.fee = fee;
	}
	
	/*
	 * public Student() {
    }

    // Parameterized constructor
    public Student(Long id, String name, String course, Double fee) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.fee = fee;
    }

	 * 
	 * 
	 * 
	 * */
	

}
