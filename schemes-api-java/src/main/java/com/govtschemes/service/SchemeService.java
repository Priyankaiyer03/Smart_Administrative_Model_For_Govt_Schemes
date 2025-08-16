package com.govtschemes.service;

import com.govtschemes.repository.MemberRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.govtschemes.entity.Member;
import com.govtschemes.entity.Scheme;
import com.govtschemes.repository.SchemeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchemeService {
	private static final Logger logger = LoggerFactory.getLogger(SchemeService.class);

	@Autowired
	private SchemeRepository schemeRepository;
	@Autowired
	private MemberRepository memberRepository;

	public Scheme createScheme(Scheme scheme) {
		logger.info("Creating new scheme with title: {}", scheme.getTitle());
		scheme.setStatus("running");
		return schemeRepository.save(scheme);
	}

	public Scheme getScheme(Integer schemeId) {
		logger.info("Getting scheme with ID: {}", schemeId);
		return schemeRepository.findById(schemeId)
				.orElseThrow(() -> new RuntimeException("Scheme not found with the provided scheme id"));
	}

	public List<Scheme> getAllSchemes() {
		logger.info("Getting all schemes");
		return schemeRepository.findAll();
	}

	public Scheme updateScheme(Integer schemeId, Scheme scheme) {
		logger.info("Updating scheme with ID: {}", schemeId);
		Scheme existingScheme = schemeRepository.findById(schemeId)
				.orElseThrow(() -> new RuntimeException("Scheme not found with the provided scheme id"));
		existingScheme.setCaste(scheme.getCaste());
		existingScheme.setDocuments(scheme.getDocuments());
		existingScheme.setDescription(scheme.getDescription());
		existingScheme.setEndAge(scheme.getEndAge());
		existingScheme.setTitle(scheme.getTitle());
		existingScheme.setMaritalStatus(scheme.getMaritalStatus());
		existingScheme.setStartAge(scheme.getStartAge());
		existingScheme.setStatus(scheme.getStatus());
		existingScheme.setUserType(scheme.getUserType());
		existingScheme.setGender(scheme.getGender());
		return schemeRepository.save(existingScheme);
	}

	public void deleteScheme(Integer schemeId) {
		logger.info("Deleting scheme with ID: {}", schemeId);
		System.out.println(schemeId);
		Scheme scheme = schemeRepository.findById(schemeId)
				.orElseThrow(() -> new RuntimeException("Scheme not found with the provided scheme id"));
		schemeRepository.delete(scheme);
	}

	public List<Scheme> getAllMatchingSchemes(Long memberid) {
		logger.info("Getting all matching schemes for member with ID: {}", memberid);
		var member = memberRepository.findById(memberid).orElseThrow(()->new RuntimeException("Member not found"));
		logger.debug("Member details: {}", member.toString());
		return schemeRepository.getMatchingScheme(member.getAge(), member.getCaste(), member.getGender(),
				member.getUserType(), member.getMaritalStatus());
	}
}
