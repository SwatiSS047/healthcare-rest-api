package com.hms.healthcare.dao;

import org.springframework.stereotype.Repository;

import com.hms.healthcare.entity.Doctor;
import com.hms.healthcare.repository.DoctorRepository;
import com.hms.healthcare.entity.User;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor

public class DoctorDao {
	private final DoctorRepository doctorRepository; 
	
	public void save(Doctor doctor) {
		doctorRepository.save(doctor);
	}

	public void save(User user) {
		// TODO Auto-generated method stub
		
	}

	public Object findAll() {
		// TODO Auto-generated method stub
		return null;
	}


}