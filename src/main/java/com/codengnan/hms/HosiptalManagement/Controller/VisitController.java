package com.codengnan.hms.HosiptalManagement.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codengnan.hms.HosiptalManagement.Enitity.Patient;
import com.codengnan.hms.HosiptalManagement.Enitity.Visit;
import com.codengnan.hms.HosiptalManagement.Exception.InvalidVisitIdException;
import com.codengnan.hms.HosiptalManagement.Service.VisitService;

@RestController
@RequestMapping("/visit")
public class VisitController {
	
	private VisitService vs;

	
	public VisitController(VisitService vs) {
		this.vs=vs;
	
	}
	
	//http://localhost:8080/visit/add
	@PostMapping("/add")
	public ResponseEntity<Visit>add(@RequestBody Visit visit){
		return ResponseEntity.ok(vs.addVisit(visit));
	}
	
	
	
	//http://localhost:8080/visit/all

	@GetMapping("/all")
	public ResponseEntity<List<Visit>>All(){
		return ResponseEntity.ok(vs.allVisits());
	}
	
	
	//http://localhost:8080/12/patient
	@GetMapping("/{id}/patient")
	public ResponseEntity<List<Visit>>FindByPatID(@PathVariable int id){
		return ResponseEntity.ok(vs.findByPatientID(id));
	}
	
	
	//	//http://localhost:8080/12/doctor

	@GetMapping("/{id}/doctor")
	public ResponseEntity<List<Visit>>FindByDocID(@PathVariable int id){
		return ResponseEntity.ok(vs.findByDoctorID(id));
	}
	
	
	
	//http://localhost:8080/delete/12

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Visit>Delete(@PathVariable int id) throws InvalidVisitIdException{
		return ResponseEntity.ok(vs.deleteVisit(id));
	}
	
	
	
	//http://localhost:8080/visit/122
	@GetMapping("/{id}")
	public ResponseEntity<Visit>FindById(@PathVariable int id) throws InvalidVisitIdException{
		return ResponseEntity.ok(vs.findById(id));
	}
	
	
	
	//http://localhost:8080/visit/bypatient

	@GetMapping("/bypatient")
	public ResponseEntity<List<Visit>>findallvisitsbyPatient(Patient patient){
		return ResponseEntity.ok(vs.findVisitsByPatient(patient));
	}
	
	
	
	
	

}
