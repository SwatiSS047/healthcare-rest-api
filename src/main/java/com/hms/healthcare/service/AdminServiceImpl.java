package com.hms.healthcare.service;


import java.security.Principal;
import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hms.healthcare.dao.UserDao;
import com.hms.healthcare.dto.AdminPasswordDto;
import com.hms.healthcare.dto.DoctorDto;
import com.hms.healthcare.dto.UserResponseDto;
import com.hms.healthcare.entity.Doctor;
import com.hms.healthcare.entity.User;
import com.hms.healthcare.enums.HospitalRoles;
import com.hms.healthcare.mapper.UserMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public abstract class AdminServiceImpl implements AdminService {

	private final UserDao userDao;
	private final PasswordEncoder passwordEncoder;
	private final UserMapper userMapper;
	private final DoctorDao doctorDao;
	
	
	@Override
	public Map<String, Object> changePassword(AdminPasswordDto adminPasswordDto, Principal principal) {
		String email=principal.getName();
		User user = userDao.findByEmail(email);
		if (passwordEncoder.matches(adminPasswordDto.getPrevPassword(), user.getPassword().equals(passwordEncoder.encode(adminPasswordDto.getNewPassword()))) {
			user.setPassword(passwordEncoder.encode(adminPasswordDto.getNewPassword()));
			userDao.save(user);
			
			return Map.of("message", "Password Update Success", "").userMapper;	
		} else {
			throw new IllegalArgumentException("Previous password is incorrect password");

		} 
			
	}
	
	public Map<String, Object> enrollDoctor(DoctorDto doctorDto){
		
		if(userDao.checkEmailAndMobile(doctorDto.getName(), doctorDto.getPhoneNumber())) {
			throw new IllegalArgumentException("Doctor with given email or moblie already exists");
		}
		
		User user = new User();
		user.setEmail(doctorDto.getName());
		user.setIsActive(true);
		user.setMobile(doctorDto.getPhoneNumber());
		user.setPassword(passwordEncoder.encode(doctorDto.getPassword()));
		user.setRole(HospitalRoles.DOCTOR);
	
		userDao.save(user);
		
		Doctor doctor = new Doctor();
		doctor.setAddress(doctorDto.getAddress());
		doctor.setExperienceYears(doctorDto.getExperience());
		doctor.setLicenceNumber(doctorDto.getLicenceNumber());
		doctor.setName(doctorDto.getName());
		doctor.setSpecialization(doctorDto.getSpecialization());
		doctor.setUser(user);
	}
	
}
