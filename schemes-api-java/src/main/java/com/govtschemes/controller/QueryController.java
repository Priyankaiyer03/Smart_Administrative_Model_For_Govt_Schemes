package com.govtschemes.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.govtschemes.entity.Query;
import com.govtschemes.service.QueryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1")
public class QueryController {
	private static final Logger logger = LoggerFactory.getLogger(QueryController.class);

	@Autowired
	private QueryService queryService;

	@GetMapping("/queries")
	public ResponseEntity<?> retrieveAllQueries() {
		logger.info("Retrieving all queries...");
		return new ResponseEntity<>(queryService.getAllQueries(), HttpStatus.OK);
	}

	@GetMapping("/members/{memberId}/queries")
	public ResponseEntity<?> retrieveAllQueriesByMember(@PathVariable Long memberId) {
		logger.info("Retrieving all queries by member with id: {}", memberId);
		return new ResponseEntity<>(queryService.getAllQueriesByMember(memberId), HttpStatus.OK);
	}

	@GetMapping("/queries/{queryId}")
	public ResponseEntity<?> retrieveSingleQuery(@PathVariable Long queryId) {
		logger.info("Retrieving single query with id: {}", queryId);
		return new ResponseEntity<>(queryService.getSingleQuery(queryId), HttpStatus.OK);
	}

	@PostMapping("/members/{memberId}/schemes/{schemeId}/queries")
	public ResponseEntity<?> createTheQuery(@RequestBody Query query, @PathVariable Long memberId,
			@PathVariable Integer schemeId) {
		logger.info("Creating query for member with id: {} and scheme with id: {}", memberId, schemeId);
		return new ResponseEntity<>(queryService.createQuery(memberId, schemeId, query), HttpStatus.CREATED);
	}

	@PutMapping("/queries/{queryId}")
	public ResponseEntity<?> updateTheQuery(@RequestBody Query query, @PathVariable Long queryId) {
		logger.info("Updating query with id: {}", queryId);
		return new ResponseEntity<>(queryService.updateQuery(queryId, query), HttpStatus.CREATED);
	}

	@DeleteMapping("/queries/{queryId}")
	public ResponseEntity<?> removeTheQuery(@PathVariable Long queryId) {
		logger.info("Deleting query with id: {}", queryId);
		queryService.deleteQuery(queryId);
		return new ResponseEntity<>("Query removed successfully!!", HttpStatus.OK);
	}

}
