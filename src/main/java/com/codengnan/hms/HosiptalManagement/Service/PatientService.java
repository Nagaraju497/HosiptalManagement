package com.codengnan.hms.HosiptalManagement.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codengnan.hms.HosiptalManagement.Enitity.Patient;
import com.codengnan.hms.HosiptalManagement.Exception.InvalidPatientIdException;
import com.codengnan.hms.HosiptalManagement.Respository.Patientrespository;
@Service
public class PatientService {
	private Patientrespository patientrepository;
	
	public PatientService(Patientrespository patientrespository) {
		this.patientrepository=patientrespository;
	}
	
	public Patient addPatient(Patient patient) {
		return patientrepository.save(patient);
		
	}
	
	public Patient findPatientById(int id) throws InvalidPatientIdException {
		Optional<Patient>op=patientrepository.findById(id);	
	if(op.isEmpty()) {
		throw new InvalidPatientIdException("Patient ID is NOT Found:"+id+"is NOT VALID ");
	}
		return op.get();
	}
	
	public List<Patient> findallPatients(){
		return patientrepository.findAll();
	}
	
	
	public Patient updatePatient(Patient patient) {
		return patientrepository.save(patient);
	}
	
	public Patient deletePatient(int id) throws InvalidPatientIdException {
		Patient patient=findPatientById(id);
		patientrepository.delete(patient);
		return patient;
		
	}
	
	
}
