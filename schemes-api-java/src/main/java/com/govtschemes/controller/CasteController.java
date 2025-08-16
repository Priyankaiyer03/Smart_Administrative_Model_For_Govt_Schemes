package com.govtschemes.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.govtschemes.entity.Caste;
import com.govtschemes.service.CasteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1")
public class CasteController {
	private static final Logger LOGGER = LoggerFactory.getLogger(CasteController.class);

    @Autowired
    private CasteService casteService;

    @GetMapping("/GetCaste")
    public ResponseEntity<?> retrieveAllCastes() {
    	LOGGER.info("Retrieving all castes");
        return new ResponseEntity<>(casteService.getAllCaste(), HttpStatus.OK);
    }
    @PostMapping("/AddCastes")
    public ResponseEntity<?> createCaste(@RequestBody Caste caste) {
    	LOGGER.info("Creating caste {}", caste);
        return new ResponseEntity<>(casteService.createCaste(caste), HttpStatus.CREATED);
    }

    @DeleteMapping("/DeleteCaste/{casteId}")
    public ResponseEntity<?> removeCaste(@PathVariable Integer casteId) {
    	LOGGER.info("Deleting caste with ID {}", casteId);
        casteService.deleteCaste(casteId);
        return new ResponseEntity<>("Caste removed successfully!!", HttpStatus.OK);
    }

    @GetMapping("/caste/{casteId}")
    public ResponseEntity<?> retrieveSingleCaste(@PathVariable Integer casteId) {
    	LOGGER.info("Retrieving caste with ID {}", casteId);
        return new ResponseEntity<>(casteService.getCaste(casteId), HttpStatus.OK);
    }
}
