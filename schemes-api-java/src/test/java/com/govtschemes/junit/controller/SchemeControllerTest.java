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

import com.govtschemes.controller.SchemeController;
import com.govtschemes.entity.Member;
import com.govtschemes.entity.Scheme;
import com.govtschemes.service.SchemeService;

public class SchemeControllerTest {

    @InjectMocks
    private SchemeController schemeController;

    @Mock
    private SchemeService schemeService;

    private List<Scheme> schemeList;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
        schemeList = new ArrayList<>();
        Scheme scheme1 = new Scheme();
        scheme1.setId(1);
        scheme1.setTitle("Scheme 1");
        schemeList.add(scheme1);
        Scheme scheme2 = new Scheme();
        scheme2.setId(2);
        scheme2.setTitle("Scheme 2");
        schemeList.add(scheme2);
    }

    @Test
    public void testRetrieveAllSchemes() {
        when(schemeService.getAllSchemes()).thenReturn(schemeList);
        ResponseEntity<?> responseEntity = schemeController.retrieveAllSchemes();
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(schemeList, responseEntity.getBody());
    }

    @Test
    public void testRetrieveSingleSchemes() {
        Integer schemeId = 1;
        Scheme scheme = new Scheme();
        scheme.setId(schemeId);
        scheme.setTitle("Scheme 1");
        when(schemeService.getScheme(schemeId)).thenReturn(scheme);
        ResponseEntity<?> responseEntity = schemeController.retrieveSingleSchemes(schemeId);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(scheme, responseEntity.getBody());
    }

    @Test
    public void testCreateScheme() {
        Scheme scheme = new Scheme();
        scheme.setId(3);
        scheme.setTitle("Scheme 3");
        when(schemeService.createScheme(scheme)).thenReturn(scheme);
        ResponseEntity<?> responseEntity = schemeController.createScheme(scheme);
        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(scheme, responseEntity.getBody());
    }

    @Test
    public void testEditScheme() {
        Integer schemeId = 1;
        Scheme scheme = new Scheme();
        scheme.setId(schemeId);
        scheme.setTitle("Scheme 1 updated");
        when(schemeService.updateScheme(schemeId, scheme)).thenReturn(scheme);
        ResponseEntity<?> responseEntity = schemeController.editScheme(schemeId, scheme);
        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(scheme, responseEntity.getBody());
    }

    @Test
    public void testRemoveScheme() {
        Integer schemeId = 1;
        ResponseEntity<?> responseEntity = schemeController.removeScheme(schemeId);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals("Scheme removed successfully!!", responseEntity.getBody());
    }

    @Test
    public void testRetrieveAllSchemesMatchingMemberDetails() {
        Member member = new Member();
        member.setAge(25);
        member.setCaste("General");
        member.setGender("Male");
        member.setMaritalStatus("Unmarried");
        member.setUserType("Citizen");
        when(schemeService.getAllMatchingSchemes(member)).thenReturn(schemeList);
        ResponseEntity<?> responseEntity = schemeController.retrieveAllSchemesMatchingMemberDetails(member);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(schemeList, responseEntity.getBody());
    }

}
