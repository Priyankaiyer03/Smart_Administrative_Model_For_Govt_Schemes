package com.govtschemes.junit.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.govtschemes.controller.MemberController;
import com.govtschemes.dto.LoginDto;
import com.govtschemes.entity.Member;
import com.govtschemes.service.MemberService;

public class MemberControllerTest {

	@Mock
	private MemberService memberService;

	@InjectMocks
	private MemberController memberController;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void testRetrieveAllMembers() {
		List<Member> memberList = new ArrayList<>();
		memberList.add(new Member(1L, "John Doe", 25, "1234567890", "123 Main St", "Male", "password", "123456789",
				"Single", "General", "Regular"));
		memberList.add(new Member(2L, "Jane Doe", 30, "0987654321", "456 Second St", "Female", "password", "987654321",
				"Married", "OBC", "Regular"));
		when(memberService.getAllMembers()).thenReturn(memberList);
		ResponseEntity<?> responseEntity = memberController.retrieveAllMembers();
		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
		assertEquals(2, ((List<Member>) responseEntity.getBody()).size());
	}

	@Test
	public void testRetrieveSingleMember() {
		Member member = new Member(1L, "John Doe", 25, "1234567890", "123 Main St", "Male", "password", "123456789",
				"Single", "General", "Regular");
		when(memberService.getSingleMember(1L)).thenReturn(member);
		ResponseEntity<?> responseEntity = memberController.retrieveSingleMember(1L);
		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
		assertEquals("John Doe", ((Member) responseEntity.getBody()).getName());
	}

	@Test
	public void testCreateNewMember() {
		Member member = new Member(1L, "John Doe", 25, "1234567890", "123 Main St", "Male", "password", "123456789",
				"Single", "General", "Regular");
		when(memberService.createMember(member)).thenReturn(member);
		ResponseEntity<?> responseEntity = memberController.createNewMember(member);
		assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
		assertEquals("John Doe", ((Member) responseEntity.getBody()).getName());
	}

	@Test
	public void testUpdateMember() {
		Member member = new Member(1L, "John Doe", 25, "1234567890", "123 Main St", "Male", "password", "123456789",
				"Single", "General", "Regular");
		when(memberService.updateMember(member, 1L)).thenReturn(member);
		ResponseEntity<?> responseEntity = memberController.updateMember(member, 1L);
		assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
		assertEquals("John Doe", ((Member) responseEntity.getBody()).getName());
	}

	@Test
	public void testRemoveMember() {
		ResponseEntity<?> responseEntity = memberController.removeMember(1L);
		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
		assertEquals("Member deleted successfully", responseEntity.getBody());
	}

}
