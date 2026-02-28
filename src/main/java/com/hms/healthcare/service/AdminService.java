package com.hms.healthcare.service;

import java.security.Principal;
import java.util.Map;

import com.hms.healthcare.dto.AdminPasswordDto;
import com.hms.healthcare.dto.UserResponseDto;

public interface AdminService {

	UserResponseDto changePassword(AdminPasswordDto adminPasswordDto);

	Map<String, Object> changePassword(AdminPasswordDto adminPasswordDto, Principal principal);

	Map<String, Object> enrollDoctor(Map<String, Object> dotorDetails, Principal principal);

}
