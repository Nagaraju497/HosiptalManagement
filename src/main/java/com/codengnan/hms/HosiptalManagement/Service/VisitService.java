package com.codengnan.hms.HosiptalManagement.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codengnan.hms.HosiptalManagement.Enitity.Doctor;
import com.codengnan.hms.HosiptalManagement.Enitity.Patient;
import com.codengnan.hms.HosiptalManagement.Enitity.Visit;
import com.codengnan.hms.HosiptalManagement.Exception.InvalidVisitIdException;
import com.codengnan.hms.HosiptalManagement.Respository.DoctorRepository;
import com.codengnan.hms.HosiptalManagement.Respository.Patientrespository;
import com.codengnan.hms.HosiptalManagement.Respository.VisitRepository;

@Service
public class VisitService {
	
	private VisitRepository vr;
	
	
	public VisitService(VisitRepository vr) {
		this.vr=vr;
	
	}
	
	
	public Visit addVisit(Visit visit) {
		return vr.save(visit);
	}
	
		
	public Visit deleteVisit(int id) throws InvalidVisitIdException {
		Visit visit=findById(id);
		vr.deleteById(id);
		return visit;
	}
	
	public Visit findById(int id) throws InvalidVisitIdException {
	Optional<Visit>opt=vr.findById(id);
	if(opt.isEmpty()) {
		throw new InvalidVisitIdException("ID NOT FOUND In the VISIT CLASS");
	}
		return opt.get();
	}


	public List<Visit>allVisits(){
		return vr.findAll();
	}
	
	
	public List<Visit>findVisitsByPatient(Patient patient){
		return vr.findAllByPatient(patient);
	}
	
	
	public List<Visit>findVisitsByDoctor(Doctor doctor){
		return vr.findAllByDoctor(doctor);
		
	}
	
	
	public List<Visit> findByPatientID(int id){
		
	return vr.findByPatientId(id);
		
	}
	
	
	public List<Visit> findByDoctorID(int id){
		
	return vr.findByDoctorId(id);
		
	}
	
	
}
