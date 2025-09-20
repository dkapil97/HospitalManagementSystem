package com.kd.controller;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.kd.dto.PatientRequest;
import com.kd.dto.PatientResponse;
import com.kd.genderenum.BloodGroup;
import com.kd.model.Patient;
import com.kd.patientservice.PatientService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/hospital")
@RequiredArgsConstructor
public class PatientController {

	private final PatientService patientService;

	
	public  PatientResponse toResponse(Patient patient) {
		PatientResponse patientResponse=new PatientResponse();
		patientResponse.setId(patient.getId());
		patientResponse.setName(patient.getName());
		patientResponse.setAddress(patient.getAddress());
		patientResponse.setBloodGroup(patient.getBloodGroup());
		patientResponse.setDateOfBirth(patient.getDateOfBirth());
		patientResponse.setCreatedAt(patient.getCreatedAt());
		patientResponse.setGender(patient.getGender());
		patientResponse.setEmail(patient.getEmail());
		return patientResponse;
	}
	
	public  Patient toEntity(PatientRequest patientRequest) {
		return new Patient(patientRequest.getName(),patientRequest.getAddress(),patientRequest.getDateOfBirth()
				,patientRequest.getCreatedAt(),patientRequest.getLastModifiedAt(),patientRequest.getBloodGroup()
				,patientRequest.getEmail(),patientRequest.getGender());
		
	}
	@PostMapping("/savepatient")
	public ResponseEntity<PatientResponse> savePatient(@Valid @RequestBody PatientRequest patientRequest,UriComponentsBuilder uriComponentsBuilder){
		Patient savePatient = patientService.savePatient(toEntity(patientRequest));
		URI location = uriComponentsBuilder.path("/api/hospital/{id}").buildAndExpand(savePatient.getId()).toUri();
		return ResponseEntity.created(location).body(toResponse(savePatient));
	}
	
	@GetMapping("/")
	public List<PatientResponse> getAllPatientDetails(){
		return patientService.getAllPatient().stream().map(this::toResponse).collect(Collectors.toList());
	}
	
	@GetMapping("/id/{id}")
	public PatientResponse getPatientById(@PathVariable Long id) {
		return toResponse(patientService.getPatientById(id));
	}
	
	@GetMapping("/by-name")
	public List<Patient> getPatientByName(@RequestParam String name) {
	    return patientService.findByName(name);
	}
	@DeleteMapping("/{id}")
	public void deletePatient(@PathVariable Long id) {
		patientService.deletePatientById(id);
	}
	
	@GetMapping("/blood/{bloodGroup}")
	public List<Patient> getPatientByBloodGroup(@PathVariable BloodGroup bloodGroup)
	{
		return patientService.findByBloodGroup(bloodGroup);
	}
	
	@PostMapping("/createPatient")
	public ResponseEntity<PatientResponse> savePatientDetails(@RequestBody PatientRequest patientRequest){
		PatientResponse patientResponse = patientService.createPatient(patientRequest);
		return ResponseEntity.status(HttpStatus.CREATED).body(patientResponse);
	}
}













