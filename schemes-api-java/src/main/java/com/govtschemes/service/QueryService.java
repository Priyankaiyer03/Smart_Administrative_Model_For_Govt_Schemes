package com.govtschemes.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.govtschemes.entity.Member;
import com.govtschemes.entity.Query;
import com.govtschemes.entity.Scheme;
import com.govtschemes.repository.MemberRepository;
import com.govtschemes.repository.QueryRepository;
import com.govtschemes.repository.SchemeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class QueryService {
	private final Logger logger = LoggerFactory.getLogger(QueryService.class);

	@Autowired
	private QueryRepository queryRepository;
	@Autowired
	private MemberRepository memberRepository;
	@Autowired
	private SchemeRepository schemeRepository;

	public List<Query> getAllQueries() {
		logger.info("Getting all queries");
		return queryRepository.findAll();
	}

	public Query getSingleQuery(Long queryId) {
		logger.info("Getting single query with id {}", queryId);
		return queryRepository.findById(queryId).orElseThrow(() -> new RuntimeException("Query not found"));
	}

	public List<Query> getAllQueriesByMember(Long memberId) {
		logger.info("Getting all queries for member with id {}", memberId);
		Member member = memberRepository.findById(memberId).orElseThrow(() -> new RuntimeException("User Not Found"));
		return queryRepository.findAllByMember(member);
	}

	public Query createQuery(Long memberId, Integer schemeId, Query query) {
		logger.info("Creating a new query for member with id {} and scheme with id {}", memberId, schemeId);
		Member member = memberRepository.findById(memberId).orElseThrow(() -> new RuntimeException("User Not Found"));
		Scheme scheme = schemeRepository.findById(schemeId).orElseThrow(() -> new RuntimeException("Scheme Not Found"));
		long randomNumber = new Random().nextLong(999, 9999);
		// check whether id already exists
		if (queryRepository.existsById(randomNumber)) {
			query.setId(new Random().nextLong(999, 9999));
		} else {
			query.setId(randomNumber);
		}

		// check whether member and scheme already exists
		if (queryRepository.existsByMember(member) && queryRepository.existsByScheme(scheme)) {
			if (queryRepository.findByMember(member).getReply()==null) {
				throw new RuntimeException("Existing query is still in pending");
			}
		}

		query.setScheme(scheme);
		query.setMember(member);
		logger.info("Query with id {} has been created", query.getId());
		return queryRepository.save(query);
	}

	public String updateQuery(Long queryId, Query query) {
		logger.info("Updating query with id {}", queryId);
		Query existingQuery = queryRepository.findById(queryId)
				.orElseThrow(() -> new RuntimeException("Query not found"));
		existingQuery.setReply(query.getReply());
		logger.info("Query with id {} has been updated", existingQuery.getId());
        queryRepository.save(existingQuery);
        return "Replied Successfully";
	}

	public void deleteQuery(Long queryId) {
		logger.info("Deleting query with id {}", queryId);
		Query query = queryRepository.findById(queryId).orElseThrow(() -> new RuntimeException("Query not found"));
		if (query.getReply() == null) {
			queryRepository.delete(query);
			logger.info("Query with id {} has been deleted", queryId);
		} else {
			throw new RuntimeException("Cannot perform action!! Query already got replied!");
		}
	}
}
