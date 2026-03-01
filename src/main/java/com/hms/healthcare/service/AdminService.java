package com.hms.healthcare.service;

import java.security.Principal;
import java.util.Map;

import com.hms.healthcare.dto.ReceptionistDto;
import com.hms.healthcare.dto.DoctorDto;
import com.hms.healthcare.dto.PasswordDto;

import jakarta.validation.Valid;

public interface AdminService {

	Map<String, Object> enrollDoctor(DoctorDto doctorDto);
	
	Map<String, Object> enrollReceptionist(@Valid ReceptionistDto receptionistDto);

	Map<String, Object> changePassword(@Valid PasswordDto passwordDto, Principal principal);

	Map<String, Object> getAllDoctors();

	Map<String, Object> getAllReceptionists();

	Map<String, Object> getAllPatients();

	Map<String, Object> blockUser(Long id);

	Map<String, Object> unblockUser(Long id);

}
