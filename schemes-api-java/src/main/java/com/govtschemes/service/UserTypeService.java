package com.govtschemes.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.govtschemes.entity.UserType;
import com.govtschemes.repository.UserTypeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserTypeService {
	private static final Logger LOGGER = LoggerFactory.getLogger(UserTypeService.class);

	@Autowired
	private UserTypeRepository userTypeRepository;

	public UserType getUserType(Integer userTypeId) {
		LOGGER.info("Getting userType with id {}", userTypeId);
		return userTypeRepository.findById(userTypeId).orElseThrow(() -> new RuntimeException("userType Not Found"));
	}

	public List<UserType> getAllUserType() {
		LOGGER.info("Getting all user types");
		return userTypeRepository.findAll();
	}

	public UserType createUserType(UserType userType) {
		LOGGER.info("Creating userType {}", userType);
		return userTypeRepository.save(userType);
	}

	public void deleteUserType(Integer userTypeId) {
		LOGGER.info("Deleting userType with id {}", userTypeId);
		UserType userType = userTypeRepository.findById(userTypeId)
				.orElseThrow(() -> new RuntimeException("userType Not Found"));
		userTypeRepository.delete(userType);
	}
}
