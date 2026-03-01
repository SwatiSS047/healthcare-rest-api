package com.hms.healthcare.Controller;

import java.security.Principal;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.hms.healthcare.dto.PasswordDto;
import com.hms.healthcare.dto.ReceptionistDto;
import com.hms.healthcare.dto.DoctorDto;
import com.hms.healthcare.service.AdminService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {
	
	private final AdminService adminService;
	
	@PutMapping("/password")
	@PreAuthorize("hasRole('ADMIN')")
	@ResponseStatus(HttpStatus.OK)
	public Map<String, Object> changePassword(@Valid @RequestBody PasswordDto passwordDto,
			Principal principal) {
		return adminService.changePassword(passwordDto, principal);
	}
	
	@PostMapping("/enroll/doctor")
	@PreAuthorize("hasRole('ADMIN')")
	@ResponseStatus(HttpStatus.CREATED)
	public Map<String, Object> enrollDoctor(@Valid @RequestBody DoctorDto doctorDto){
		return adminService.enrollDoctor(doctorDto);
	}
	
	@PostMapping("/enroll/receptionist")
	@PreAuthorize("hasRole('ADMIN')")
	@ResponseStatus(HttpStatus.CREATED)
	public Map<String, Object> enrollReceptionist(@Valid @RequestBody ReceptionistDto receptionistDto){
		return adminService.enrollReceptionist(receptionistDto);
	}
		
}
