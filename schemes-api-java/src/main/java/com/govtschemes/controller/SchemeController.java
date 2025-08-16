package com.govtschemes.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.govtschemes.entity.Member;
import com.govtschemes.entity.Scheme;
import com.govtschemes.service.SchemeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1")
public class SchemeController {
	private static final Logger logger = LoggerFactory.getLogger(SchemeController.class);

	@Autowired
	private SchemeService schemeService;

	@GetMapping("/GetAllSchemes")
	public ResponseEntity<?> retrieveAllSchemes() {
		logger.info("Received request to retrieve all schemes");
		return new ResponseEntity<>(schemeService.getAllSchemes(), HttpStatus.OK);
	}

	@GetMapping("/schemes/{schemeId}")
	public ResponseEntity<?> retrieveSingleSchemes(@PathVariable Integer schemeId) {
		logger.info("Received request to retrieve scheme with ID {}", schemeId);
		return new ResponseEntity<>(schemeService.getScheme(schemeId), HttpStatus.OK);
	}

	@PostMapping("/AddScheme")
	public ResponseEntity<?> createScheme(@RequestBody Scheme scheme) {
		logger.info("Received request to create scheme {}", scheme);
		return new ResponseEntity<>(schemeService.createScheme(scheme), HttpStatus.CREATED);
	}

	@PutMapping("/EditScheme/{schemeId}")
	public ResponseEntity<?> editScheme(@PathVariable Integer schemeId, @RequestBody Scheme scheme) {
		logger.info("Received request to update scheme with ID {} and data {}", schemeId, scheme);
		return new ResponseEntity<>(schemeService.updateScheme(schemeId, scheme), HttpStatus.CREATED);
	}

	@DeleteMapping("/DeleteScheme/{schemeId}")
	public ResponseEntity<?> removeScheme(@PathVariable Integer schemeId) {
		logger.info("Received request to delete scheme with ID {}", schemeId);
		schemeService.deleteScheme(schemeId);
		return new ResponseEntity<>("Scheme removed successfully!!", HttpStatus.OK);
	}

	@GetMapping("/schemes/matching/{memberid}")
	public ResponseEntity<?> retrieveAllSchemesMatchingMemberDetails(@PathVariable Long memberid) {
		logger.info("Received request to retrieve all matching schemes for memberid {}", memberid);
		return new ResponseEntity<>(schemeService.getAllMatchingSchemes(memberid), HttpStatus.OK);
	}
}
