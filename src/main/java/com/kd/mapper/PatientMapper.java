package com.kd.mapper;

import com.kd.dto.PatientRequest;
import com.kd.dto.PatientResponse;
import com.kd.model.Patient;

public class PatientMapper {
	
	public static Patient toEntity(PatientRequest dto) {
    Patient patient = new Patient();
    patient.setName(dto.getName());
    patient.setAddress(dto.getAddress());
    patient.setDateOfBirth(dto.getDateOfBirth()); // convert string to date
    patient.setBloodGroup(dto.getBloodGroup());
    patient.setEmail(dto.getEmail());
    patient.setGender(dto.getGender());
    return patient;
}

public static PatientResponse toResponseDTO(Patient patient) {
    PatientResponse dto = new PatientResponse();
    dto.setId(patient.getId());
    dto.setName(patient.getName());
    dto.setAddress(patient.getAddress());
    dto.setDateOfBirth(patient.getDateOfBirth());
    dto.setBloodGroup(patient.getBloodGroup());
    dto.setEmail(patient.getEmail());
    dto.setGender(patient.getGender());
    dto.setCreatedAt(patient.getCreatedAt());
    dto.setLastModifiedAt(patient.getLastModifiedAt());
    return dto;
}}
