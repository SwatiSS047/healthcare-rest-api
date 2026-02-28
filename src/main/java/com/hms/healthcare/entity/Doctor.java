package com.hms.healthcare.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String name;
	private String phoneNumber;
	private String specialization;
	private Integer experienceYears;
	private String address;
	private String licenceNumber;
	
	@OneToOne(fetch = FetchType.LAZY)
	private User user;
	
}
