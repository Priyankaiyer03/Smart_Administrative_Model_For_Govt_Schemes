package com.govtschemes.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.govtschemes.entity.Admin;
import com.govtschemes.repository.AdminRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1")
public class AdminController {
	private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

	@Autowired
	private AdminRepository adminRepository;

	@PostMapping("/admin/login")
	public ResponseEntity<?> adminLogin(@RequestBody Admin admin) {
		logger.info("Admin login requested for admin ID: {}", admin.getId());
		Admin existingAdmin = adminRepository.findById(admin.getId())
				.orElseThrow(() -> new RuntimeException("Admin not found"));
		if (!existingAdmin.getPassword().equals(admin.getPassword())) {
			throw new RuntimeException("Invalid Password");
		}
		logger.info("Admin login successful for admin ID: {}", admin.getId());
		Map<String, String> response = new HashMap<>();
		response.put("user", "admin");
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
