package com.hms.healthcare.dao;

import org.springframework.stereotype.Repository;

import com.hms.healthcare.entity.User;
import com.hms.healthcare.exception.DataNotFoundException;
import com.hms.healthcare.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserDao {

	private final UserRepository userRepository;
	
	public User findByEmail(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(()->new DataNotFoundException("No User found with email: " + email));
	}

	public void save(User user) {
		userRepository.save(user);
		
	}
	
	public boolean checkEmailAndMobile(String email, Long mobile) {
		return userRepository.existsByEmailOrMobile(email, mobile);
	}

	public boolean checkDuplicateEmailAndMobile(String name, Long phoneNumber) {
		// TODO Auto-generated method stub
		return false;
	}

	public User findById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
