package com.govtschemes.service;

import com.govtschemes.entity.Caste;
import com.govtschemes.repository.CasteRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CasteService {
	private final CasteRepository casteRepository;
	private static final Logger LOGGER = LoggerFactory.getLogger(CasteService.class);

	public CasteService(CasteRepository casteRepository) {
		this.casteRepository = casteRepository;
	}

	public Caste getCaste(Integer casteId) {
		LOGGER.info("Fetching caste with id {}", casteId);
		return casteRepository.findById(casteId).orElseThrow(() -> new RuntimeException("Caste Not Found"));
	}

	public List<Caste> getAllCaste() {
		LOGGER.info("Fetching all castes");
		return casteRepository.findAll();
	}

	public Caste createCaste(Caste caste) {
		LOGGER.info("Creating caste: {}", caste);
		return casteRepository.save(caste);
	}

	public void deleteCaste(Integer casteId) {
		LOGGER.info("Deleting caste with id {}", casteId);
		Caste caste = casteRepository.findById(casteId).orElseThrow(() -> new RuntimeException("Caste Not Found"));
		casteRepository.delete(caste);
	}
}
