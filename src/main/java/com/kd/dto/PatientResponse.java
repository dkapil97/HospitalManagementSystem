package com.kd.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.kd.genderenum.BloodGroup;
import com.kd.genderenum.Gender;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class PatientResponse {

	private Long id;
	private String name;
	private String address;
	private LocalDate dateOfBirth;
	private LocalDateTime createdAt;
	private LocalDateTime lastModifiedAt;
	private BloodGroup bloodGroup;
	private String email;
	private Gender gender;
}
