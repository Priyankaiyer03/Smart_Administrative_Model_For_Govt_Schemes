package com.govtschemes.controller;

import com.govtschemes.entity.Application;
import com.govtschemes.service.ApplicationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;

@Slf4j
@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1")
public class ApplicationController {
	private final Logger logger = LoggerFactory.getLogger(ApplicationController.class);

	@Autowired
	private ApplicationService applicationService;

	@GetMapping("/applications")
	public ResponseEntity<?> retrieveAllApplications() {
		logger.info("Retrieving all applications");
		return new ResponseEntity<>(applicationService.getAllApplications(), HttpStatus.OK);

	}

	@GetMapping("/members/{memberId}/applications")
	public ResponseEntity<?> retrieveAllApplicationsByMember(@PathVariable Long memberId) {
		logger.info("Retrieving all applications for member with ID {}", memberId);

		return new ResponseEntity<>(applicationService.getAllApplicationsByMember(memberId), HttpStatus.OK);
	}

	@GetMapping("/applications/{applicationId}")
	public ResponseEntity<?> retrieveSingleApplication(@PathVariable Long applicationId) {
		logger.info("Retrieving application with ID {}", applicationId);
		return new ResponseEntity<>(applicationService.getSingleApplication(applicationId), HttpStatus.OK);
	}

	@PostMapping("/members/{memberId}/schemes/{schemeId}/applications")
	public ResponseEntity<?> createNewApplication(@PathVariable Long memberId, @PathVariable Integer schemeId
	// @RequestParam("file") MultipartFile file
	){
		logger.info("Creating new application for member with ID {} and scheme ID {}", memberId, schemeId);
		return new ResponseEntity<>(applicationService.createApplication(memberId, schemeId), HttpStatus.CREATED);

	}

	@PutMapping("/UploadFile/{applicationId}")
	public ResponseEntity<?> UploadFile(@PathVariable Long applicationId, @RequestParam("file") MultipartFile file) throws IOException
	{
		applicationService.UploadFile(applicationId,file);
		return new ResponseEntity<>("Document uploaded successfully",HttpStatus.OK);
	}

	@PutMapping("/applications/{applicationId}")
	public ResponseEntity<?> updateTheApplication(@PathVariable Long applicationId,
			@RequestBody Application application) {
		logger.info("Updating application with ID {}", applicationId);
		return new ResponseEntity<>(applicationService.updateApplication(applicationId, application),
				HttpStatus.CREATED);
	}

	@DeleteMapping("/applications/{applicationId}")
	public ResponseEntity<?> removeTheApplication(@PathVariable Long applicationId) {
		logger.info("Deleting application with ID {}", applicationId);
		applicationService.deleteApplication(applicationId);
		return new ResponseEntity<>("Application removed successfully!!", HttpStatus.OK);
	}

	@GetMapping("/applications/{applicationId}/documents/download")
	public ResponseEntity<?> downloadFile(@PathVariable Long applicationId, HttpServletResponse response)
			throws IOException {
		logger.info("Downloading document for application with ID {}", applicationId);
		byte[] file = applicationService.getSingleApplication(applicationId).getDocuments();
		ByteArrayInputStream inputStream = new ByteArrayInputStream(file);
		response.setContentType(String.valueOf(MediaType.ALL));
		StreamUtils.copy(inputStream, response.getOutputStream());
		return new ResponseEntity<>("Success", HttpStatus.OK);
	}

}
