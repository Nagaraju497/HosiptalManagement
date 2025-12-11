package com.codengnan.hms.HosiptalManagement.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class CustomExceptionHandler {
	@ExceptionHandler(InvalidDoctorIdException.class)
	public ResponseEntity<ErrorResponse>method(InvalidDoctorIdException e){
		ErrorResponse errorresponse=new ErrorResponse(HttpStatus.NOT_FOUND,e.getMessage());
		ResponseEntity<ErrorResponse>response=
				new ResponseEntity<ErrorResponse>(errorresponse,HttpStatus.NOT_FOUND);
		return response;
	}
	@ExceptionHandler(InvalidPatientIdException.class)
	public ResponseEntity<ErrorResponse>method1(InvalidPatientIdException e){
		ErrorResponse errorresponse=new ErrorResponse(HttpStatus.NOT_FOUND,e.getMessage());
		ResponseEntity<ErrorResponse>response=
				new ResponseEntity<ErrorResponse>(errorresponse,HttpStatus.NOT_FOUND);
		
		
		return response ;
	}
	
	
	@ExceptionHandler(InvalidVisitIdException.class)
	public ResponseEntity<ErrorResponse>method2(InvalidVisitIdException e){
		ErrorResponse errorresponse=new ErrorResponse(HttpStatus.NOT_FOUND,e.getMessage());
		ResponseEntity<ErrorResponse>response=
				new ResponseEntity<ErrorResponse>(errorresponse,HttpStatus.NOT_FOUND);
		
		
		return response ;
	}

	
	
}
