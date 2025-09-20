package com.kd.patientservice;

import java.util.List;

import com.kd.dto.PatientRequest;
import com.kd.dto.PatientResponse;
import com.kd.genderenum.BloodGroup;
import com.kd.model.Patient;

public interface PatientService {

	Patient savePatient(Patient patient);
	List<Patient> getAllPatient();
	Patient updatePatient(Long id,Patient patient);
	Patient getPatientById(Long id);
	void deletePatientById(Long id);
	List<Patient> findByName(String name);
	List<Patient> findByBloodGroup(BloodGroup bloodGroup);
	
	PatientResponse createPatient(PatientRequest patientRequest);
}
