package com.kd.patientrepo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kd.genderenum.BloodGroup;
import com.kd.model.Patient;
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>{
	@Query("SELECT p FROM Patient p WHERE p.name = :name")
    List<Patient> findByName(@Param("name") String name);
	@Query("SELECT p FROM Patient p WHERE p.bloodGroup = :bloodGroup")
	List<Patient> findByBloodGroup(@Param("bloodGroup")BloodGroup bloodGroup);
	
}
