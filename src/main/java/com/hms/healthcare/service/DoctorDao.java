package com.hms.healthcare.service;

import org.springframework.stereotype.Repository;

import com.hms.healthcare.entity.Doctor;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor

public class DoctorDao {
	private final DoctorRepository doctorRepository; 
	
	public void save(Doctor doctor) {
		doctorRepository.save(doctor);
	}


}

