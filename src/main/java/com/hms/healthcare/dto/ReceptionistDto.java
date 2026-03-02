package com.hms.healthcare.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReceptionistDto {
	@NotEmpty(message = "Name is requied")
	private String name;
	@NotNull(message = "Experience is requied")
	private Integer experince;
	@NotEmpty(message = "Email is requied")
	private String email;
	@NotEmpty(message = "Phone number is requied")
	private Long phoneNumber;
	@NotEmpty(message = "Password is requied")
	private String password;
	@NotEmpty(message = "Address number is requied")
	private String address;


	
	
	
}
