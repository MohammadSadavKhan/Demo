package com.example.demo.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "stu_laptop")
public class Laptop implements Serializable {

	private static final long serialVersionUID = -6404615782535742655L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "model")
	private String model;
	
	@Column(name = "brand")
	private String brand;
	
//	@OneToOne
//	@JoinColumn(name = "student_id", referencedColumnName = "id")
	
//	@OneToMany(fetch = FetchType.LAZY)
//  @JoinColumn(name = "student_id", referencedColumnName = "id" , nullable = false)
/*	@OneToOne(mappedBy = "laptop")
	private Student student; */
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
/*	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	} */
}