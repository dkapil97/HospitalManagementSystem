package com.kd.patientservice;

import java.util.List;
import org.springframework.stereotype.Service;

import com.kd.dto.PatientRequest;
import com.kd.dto.PatientResponse;
import com.kd.exception.PatientNotFoundException;
import com.kd.genderenum.BloodGroup;
import com.kd.mapper.PatientMapper;
import com.kd.model.Patient;
import com.kd.patientrepo.PatientRepository;

@Service
public class PatientServiceImple implements PatientService {


	private final PatientRepository patientRepository;

	
	public PatientServiceImple(PatientRepository patientRepository) {
		this.patientRepository = patientRepository;
	}

	@Override
	public Patient savePatient(Patient patient) {
		// TODO Auto-generated method stub
		//Patient save = patientRepository.save(patient);
		
		return patientRepository.save(patient);
	}

	@Override
	public List<Patient> getAllPatient() {
		// TODO Auto-generated method stub
		return patientRepository.findAll();
	}

	@Override
	public Patient updatePatient(Long id, Patient patient) {
		Patient patient2 = patientRepository.findById(id).orElseThrow(()->new PatientNotFoundException(id));
		patient2.setName(patient.getName());
		patient2.setBloodGroup(patient.getBloodGroup());
		patient2.setAddress(patient.getAddress());
		patient2.setLastModifiedAt(patient.getLastModifiedAt());
		return patientRepository.save(patient2);
		
	}

	@Override
	public Patient getPatientById(Long id) {
		// TODO Auto-generated method stub
		return patientRepository.findById(id).orElseThrow(()->new PatientNotFoundException(id));
	}

	@Override
	public void deletePatientById(Long id) {
    patientRepository.deleteById(id);

	}

	@Override
	public List<Patient> findByName(String name) {
		
		return patientRepository.findByName(name);
	}

	@Override
	public List<Patient> findByBloodGroup(BloodGroup bloodGroup) {
		// TODO Auto-generated method stub
		return patientRepository.findByBloodGroup(bloodGroup);
	}

	@Override
	public PatientResponse createPatient(PatientRequest patientRequest) {
		// convert request to entity
		Patient patient = PatientMapper.toEntity(patientRequest);
		// save entity into db
		Patient save = patientRepository.save(patient);
		// convert entity into response
		
		
		return PatientMapper.toResponseDTO(patient);
	}

}
