package com.govtschemes.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.govtschemes.entity.UserType;
import com.govtschemes.service.UserTypeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1")
public class UserTypeController {
	private static final Logger logger = LoggerFactory.getLogger(UserTypeController.class);

	@Autowired
	private UserTypeService userTypeService;

	@GetMapping("/user-types")
	public ResponseEntity<?> retrieveAllUserTypes() {
		logger.info("Retrieving all user types");
		return new ResponseEntity<>(userTypeService.getAllUserType(), HttpStatus.OK);
	}

	@GetMapping("/user-types/{userTypeId}")
	public ResponseEntity<?> retrieveSingleUserType(@PathVariable Integer userTypeId) {
		logger.info("Retrieving user type with id {}", userTypeId);
		return new ResponseEntity<>(userTypeService.getUserType(userTypeId), HttpStatus.OK);
	}

	@PostMapping("/user-types")
	public ResponseEntity<?> createUserType(@RequestBody UserType userType) {
		logger.info("Creating user type: {}", userType);
		return new ResponseEntity<>(userTypeService.createUserType(userType), HttpStatus.CREATED);
	}

	@DeleteMapping("/user-types/{userTypeId}")
	public ResponseEntity<?> removeUserType(@PathVariable Integer userTypeId) {
		logger.info("Deleting user type with id {}", userTypeId);
		userTypeService.deleteUserType(userTypeId);
		return new ResponseEntity<>("UserType removed successfully!!", HttpStatus.OK);
	}
}
