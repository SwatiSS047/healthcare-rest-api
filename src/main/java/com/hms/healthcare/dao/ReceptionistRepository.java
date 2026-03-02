package com.hms.healthcare.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.healthcare.entity.Receptionist;

public interface ReceptionistRepository extends JpaRepository<Receptionist, Long> {

	Receptionist save(Receptionist receptionist);

}
