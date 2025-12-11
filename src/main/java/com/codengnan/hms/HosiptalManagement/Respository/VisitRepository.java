package com.codengnan.hms.HosiptalManagement.Respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codengnan.hms.HosiptalManagement.Enitity.Doctor;
import com.codengnan.hms.HosiptalManagement.Enitity.Patient;
import com.codengnan.hms.HosiptalManagement.Enitity.Visit;

@Repository
public interface VisitRepository extends JpaRepository<Visit,Integer>  {
	
		List<Visit>findAllByPatient(Patient patient);
		List<Visit>findAllByDoctor(Doctor doctor);
		
		List<Visit>findByPatientId(int patient_Id);
		List<Visit>findByDoctorId(int Doctor_Id);


}