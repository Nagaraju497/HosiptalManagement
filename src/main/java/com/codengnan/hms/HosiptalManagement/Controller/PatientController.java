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

import com.codengnan.hms.HosiptalManagement.Enitity.Patient;
import com.codengnan.hms.HosiptalManagement.Enitity.Visit;
import com.codengnan.hms.HosiptalManagement.Exception.InvalidPatientIdException;
import com.codengnan.hms.HosiptalManagement.Service.PatientService;
import com.codengnan.hms.HosiptalManagement.Service.VisitService;

@RestController
@RequestMapping("/patient")
public class PatientController {

	private PatientService patientservice;
	private VisitService visitservice;
	
	public PatientController(PatientService patientservice,VisitService visitservice)
	{
		this.patientservice=patientservice;
		this.visitservice=visitservice;
	}
	
	//http://localhost:8080/patient/add
		@PostMapping("/add")
		public ResponseEntity<Patient> addPatient(@RequestBody Patient patient) {
			return ResponseEntity.ok(patientservice.addPatient(patient));
		}
		
		
		//http://localhost:8080/patient/1
		@GetMapping("/{id}")
		public ResponseEntity<Patient>findPatientID(@PathVariable int id) throws InvalidPatientIdException{
			return ResponseEntity.ok(patientservice.findPatientById(id));
		}
		
		
		//http://localhost:8080/patient/all
		@GetMapping("/all")
		public ResponseEntity <List<Patient>>allPatients(){
			return ResponseEntity.ok(patientservice.findallPatients());
			
		}
		

		//http:localhost:8080/patient/update
		@PutMapping("/update")
		public ResponseEntity<Patient> Update(@RequestBody Patient patient) {
			return ResponseEntity.ok(patientservice.updatePatient(patient));
			
		}
		
		
		
		@GetMapping("/{id}/visits")
		
		public ResponseEntity<List<Visit>>getallVisits(@PathVariable int id) throws InvalidPatientIdException{
			
			Patient patient=patientservice.findPatientById(id);
			return ResponseEntity.ok(visitservice.findVisitsByPatient(patient));
		}
		
		
		
		
		
		//http:localhost:8080/patient/delete
		@DeleteMapping("/delete/{id}")
		public ResponseEntity<Patient>Del(@PathVariable int id) throws InvalidPatientIdException {
			return ResponseEntity.ok(patientservice.deletePatient(id));
		}
		
 
	
}
