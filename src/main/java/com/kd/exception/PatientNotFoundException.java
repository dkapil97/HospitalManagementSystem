package com.kd.exception;

public class PatientNotFoundException extends RuntimeException{

	public PatientNotFoundException(Long id) {
		super("Patient is not found "+id);
		// TODO Auto-generated constructor stub
	}

	
}
