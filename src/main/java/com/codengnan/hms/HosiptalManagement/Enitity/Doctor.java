package com.codengnan.hms.HosiptalManagement.Enitity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity


public class Doctor extends Person {
	@OneToMany(mappedBy = "doctor", cascade = CascadeType.REMOVE)
	private List<Visit> visits;
private	String Specilization;
	private int experience;
	private String degrees;
	private double salary;
	
	
	public Doctor(int id, String name, String email, String mobile, String gender,String specilization, int experience, String degrees, double salary) {
		super(id,name,email,mobile,gender);
		Specilization = specilization;
		this.experience = experience;
		this.degrees = degrees;
		this.salary = salary;
	}
	
	public Doctor( String name, String email, String mobile, String gender,String specilization, int experience, String degrees, double salary) {
		super(name,email,mobile,gender);
		Specilization = specilization;
		this.experience = experience;
		this.degrees = degrees;
		this.salary = salary;
	}

	public Doctor() {
		super();
	}
	
	
	
	public String getSpecilization() {
		return Specilization;
	}
	public void setSpecilization(String specilization) {
		Specilization = specilization;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public String getDegrees() {
		return degrees;
	}
	public void setDegrees(String degrees) {
		this.degrees = degrees;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	/**
	 * @param specilization
	 * @param experience
	 * @param degrees
	 * @param salary
	 */

	
	
	

	
	
}
	