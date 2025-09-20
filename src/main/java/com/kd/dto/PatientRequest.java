package com.kd.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.kd.genderenum.BloodGroup;
import com.kd.genderenum.Gender;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PatientRequest {

	private String name;
	private String address;
	private LocalDate dateOfBirth;
	private LocalDateTime createdAt;
	private LocalDateTime lastModifiedAt;
	private BloodGroup bloodGroup;
	private String email;
	private Gender gender;
}
