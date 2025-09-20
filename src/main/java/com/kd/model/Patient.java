package com.kd.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.kd.genderenum.BloodGroup;
import com.kd.genderenum.Gender;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "patients",uniqueConstraints = {
		@UniqueConstraint(name="unique_patient_name_blood",columnNames = {"name","bloodGroup"})
		
},indexes = {
		@Index(name="idx_patient_name_dateOfBirth",columnList = "name,dateOfBirth")
})
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String name;
	private String address;
	private LocalDate dateOfBirth;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	private LocalDateTime lastModifiedAt;
	@Enumerated(EnumType.STRING)
	private BloodGroup bloodGroup;
	private String email;
	@Enumerated(EnumType.STRING)
	private Gender gender;

	public Patient(String name, String address, LocalDate dateOfBirth, LocalDateTime createdAt,
			LocalDateTime lastModifiedAt) {
		this.name = name;
		this.address = address;
		this.dateOfBirth = dateOfBirth;
		this.createdAt = createdAt;
		this.lastModifiedAt = lastModifiedAt;
	}

	public Patient(String name, String address, LocalDate dateOfBirth, LocalDateTime createdAt,
			LocalDateTime lastModifiedAt, BloodGroup bloodGroup, String email, Gender gender) {
		super();
		this.name = name;
		this.address = address;
		this.dateOfBirth = dateOfBirth;
		this.createdAt = createdAt;
		this.lastModifiedAt = lastModifiedAt;
		this.bloodGroup = bloodGroup;
		this.email = email;
		this.gender = gender;
	}	
}
