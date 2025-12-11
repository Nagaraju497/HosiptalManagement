package com.codengnan.hms.HosiptalManagement.Respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codengnan.hms.HosiptalManagement.Enitity.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Integer>{
	
	

}
