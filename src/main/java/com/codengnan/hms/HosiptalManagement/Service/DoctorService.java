package com.codengnan.hms.HosiptalManagement.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codengnan.hms.HosiptalManagement.Enitity.Doctor;
import com.codengnan.hms.HosiptalManagement.Exception.InvalidDoctorIdException;
import com.codengnan.hms.HosiptalManagement.Respository.DoctorRepository;

@Service
public class DoctorService {

	private DoctorRepository doctorrepository;
	
	public DoctorService(DoctorRepository doctorrepository) {
		this.doctorrepository=doctorrepository;
	}
	
	public Doctor hireDoctor(Doctor doctor) {
		return doctorrepository.save(doctor);
		
	}
	public Doctor findDoctorById(int id) throws InvalidDoctorIdException{
		Optional<Doctor>opt=doctorrepository.findById(id);
		if(opt.isEmpty()) {
			throw new InvalidDoctorIdException("Doctor ID NOT FOUND"+id+"is inavalid");
		}
		return opt.get();
	}
	
	public List<Doctor>findAll(){
		return doctorrepository.findAll();
	}
	
	public Doctor updateDoctor(Doctor doctor) {
		return doctorrepository.save(doctor);
	}
	
	public Doctor deleteDoctor(int id) throws InvalidDoctorIdException {
		Doctor doctor=findDoctorById(id);
		 doctorrepository.delete(doctor);
		return doctor;
	}
	
		
}
