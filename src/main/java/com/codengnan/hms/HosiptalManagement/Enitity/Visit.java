package com.codengnan.hms.HosiptalManagement.Enitity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity



public class Visit {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	@ManyToOne
	@JoinColumn(name="p_id")
	
	private Patient patient;
	
@ManyToOne
@JoinColumn(name="d_id")


	
	private Doctor doctor;
Date date;
String disease;
double weight;
double temperature;
double bp;
String modeOfpayment;

public Visit() {
	
}


public Visit(int id,Patient patient, Doctor doctor, Date date, String disease, double weight, double temperature, double bp,
		String modeOfpayment) {
	super();
this.id=id;
	this.patient = patient;
	this.doctor = doctor;
	this.date = date;
	this.disease = disease;
	this.weight = weight;
	this.temperature = temperature;
	this.bp = bp;
	this.modeOfpayment = modeOfpayment;
}




public Visit(Patient patient, Doctor doctor, Date date, String disease, double weight, double temperature, double bp,
		String modeOfpayment) {
	super();

	this.patient = patient;
	this.doctor = doctor;
	this.date = date;
	this.disease = disease;
	this.weight = weight;
	this.temperature = temperature;
	this.bp = bp;
	this.modeOfpayment = modeOfpayment;
}



	
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getTemperature() {
		return temperature;
	}

	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}

	public double getBp() {
		return bp;
	}

	public void setBp(double bp) {
		this.bp = bp;
	}

	public String getModeOfpayment() {
		return modeOfpayment;
	}

	public void setModeOfpayment(String modeOfpayment) {
		this.modeOfpayment = modeOfpayment;
	}

	
	
	

}
