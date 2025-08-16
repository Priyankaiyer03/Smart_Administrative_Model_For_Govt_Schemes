package com.govtschemes.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.govtschemes.entity.Application;
import com.govtschemes.entity.Member;
import com.govtschemes.entity.Scheme;
import com.govtschemes.repository.ApplicationRepository;
import com.govtschemes.repository.MemberRepository;
import com.govtschemes.repository.SchemeRepository;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Slf4j
@Service
public class ApplicationService {
	private static final Logger logger = LoggerFactory.getLogger(ApplicationService.class);

	@Autowired
	private ApplicationRepository applicationRepository;
	@Autowired
	private MemberRepository memberRepository;
	@Autowired
	private SchemeRepository schemeRepository;

	public List<Application> getAllApplications() {
		logger.info("Fetching all applications");
		return applicationRepository.findAll();
	}

	public Application getSingleApplication(Long applicationId) {
		logger.info("Fetching application with id: {}", applicationId);
		return applicationRepository.findById(applicationId)
				.orElseThrow(() -> new RuntimeException("Application not found"));
	}

	public List<Application> getAllApplicationsByMember(Long memberId) {
		logger.info("Fetching all applications by member with id: {}", memberId);
		Member member = memberRepository.findById(memberId).orElseThrow(() -> new RuntimeException("User Not Found"));
		return applicationRepository.findAllByMember(member);
	}

	public Application createApplication(Long memberId, Integer schemeId){
		logger.info("Creating application for member with id: {} and scheme with id: {}", memberId, schemeId);
		Member member = memberRepository.findById(memberId).orElseThrow(() -> new RuntimeException("User Not Found"));
		Scheme scheme = schemeRepository.findById(schemeId).orElseThrow(() -> new RuntimeException("Scheme Not Found"));
		if (applicationRepository.existsByScheme(scheme) && applicationRepository.existsByMember(member)) {
			logger.error("Already applied by member with id: {} for scheme with id: {}", memberId, schemeId);
			throw new RuntimeException("Already applied!!");
		}
		Application application = new Application();
		Random random = new Random();
		String appId = LocalDate.now().getYear() + "" + random.nextLong(9999, 99999);
		application.setId(Long.valueOf(appId));
		application.setStatus("pending");
		// application.setDocuments(file.getBytes());
		application.setMember(member);
		application.setScheme(scheme);
		logger.info("Application created successfully with id: {}", application.getId());
		return applicationRepository.save(application);
	}

	public Application UploadFile(Long applicationId,MultipartFile file) throws IOException
	{
		Application existingApplication = applicationRepository.findById(applicationId).orElseThrow(()->new RuntimeException("Application not found"));
		existingApplication.setDocuments(file.getBytes());
		return applicationRepository.save(existingApplication);
	}

	public String updateApplication(Long applicationId, Application application) {
		logger.info("Updating application with id: {}", applicationId);
		Application existingApplication = applicationRepository.findById(applicationId)
				.orElseThrow(() -> new RuntimeException("Application not found"));
		if (existingApplication.getStatus().equals("pending")) {
			existingApplication.setStatus(application.getStatus());
			logger.info("Application updated successfully with id: {}", existingApplication.getId());
			 applicationRepository.save(existingApplication);
			return "Status Updated Successfully";
		} else {
			logger.error("Cannot update application with id: {} because its status is already: {}", applicationId,
					existingApplication.getStatus());
			throw new RuntimeException("Application already " + existingApplication.getStatus());
		}
	}

	public void deleteApplication(Long applicationId) {
		logger.info("Deleting application with id: {}", applicationId);
		Application application = applicationRepository.findById(applicationId)
				.orElseThrow(() -> new RuntimeException("Application not found"));
		if (application.getStatus().equals("pending")) {
			applicationRepository.delete(application);
			logger.info("Application deleted successfully with id: {}", applicationId);
		} else {
			logger.error("Cannot delete application with id: {} because its status is already: {}", applicationId,
					application.getStatus());
			throw new RuntimeException("Application already " + application.getStatus());
		}
	}
}
