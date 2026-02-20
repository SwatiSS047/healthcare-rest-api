package com.hms.healthcare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoginDto {
	@NotNull(message = "Email cannot be null")
	@Email(message = "Invalid email format")
	private String email;
	@NotNull(message = "Password cannot be Empty")
	private String password;
	
}
