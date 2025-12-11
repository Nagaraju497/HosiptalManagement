package com.codengnan.hms.HosiptalManagement.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codengnan.hms.HosiptalManagement.Enitity.Doctor;
import com.codengnan.hms.HosiptalManagement.Enitity.Visit;
import com.codengnan.hms.HosiptalManagement.Exception.InvalidDoctorIdException;
import com.codengnan.hms.HosiptalManagement.Service.DoctorService;
import com.codengnan.hms.HosiptalManagement.Service.VisitService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	
	private DoctorService doctorservice;
	private VisitService visitservice;
	
	public DoctorController(DoctorService doctorservice,VisitService visitservice) {
		this.doctorservice=doctorservice;
		this.visitservice=visitservice;
	}
	//http://localhost:8080/doctor/add
	@PostMapping("/add")
	public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
		return ResponseEntity.ok(doctorservice.hireDoctor(doctor));
	}
	
	
	//http://localhost:8080/doctor/1
	@GetMapping("/{id}")
	public ResponseEntity<Doctor>findDoctor(@PathVariable int id) throws InvalidDoctorIdException{
		return ResponseEntity.ok(doctorservice.findDoctorById(id));
	}
	
	
	//http://localhost:8080/doctor/all
	@GetMapping("/all")
	public ResponseEntity <List<Doctor>>allDoctors(){
		return ResponseEntity.ok(doctorservice.findAll());
		
	}
	
	//http://localhost:8080/doctor/2/visits
	@GetMapping("/{id}/visits")
	
	public ResponseEntity<List<Visit>>getVisitesByDoctor(@PathVariable int id) throws InvalidDoctorIdException{
		Doctor doctor=doctorservice.findDoctorById(id);
	return ResponseEntity.ok(visitservice.findVisitsByDoctor(doctor));
	}
	
	//http:localhost:8080/doctor/update
	@PutMapping("/update")
	public ResponseEntity<Doctor> Update(@RequestBody Doctor doctor) {
		return ResponseEntity.ok(doctorservice.updateDoctor(doctor));
		
	}
	
	//http:localhost:8080/doctor/delete
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Doctor>Del(@PathVariable int id) throws InvalidDoctorIdException{
		
		return ResponseEntity.ok(doctorservice.deleteDoctor(id));
	}
	
	
	
	

}
