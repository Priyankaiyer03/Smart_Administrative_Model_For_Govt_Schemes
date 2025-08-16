package com.govtschemes.junit.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import com.govtschemes.controller.CasteController;
import com.govtschemes.entity.Caste;
import com.govtschemes.service.CasteService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class CasteControllerTest {

    @InjectMocks
    private CasteController casteController;

    @Mock
    private CasteService casteService;

    @BeforeEach
    public void init() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testRetrieveAllCastes() {
        List<Caste> castes = Arrays.asList(new Caste(1, "General"), new Caste(2, "OBC"));
        when(casteService.getAllCaste()).thenReturn(castes);
        ResponseEntity<?> responseEntity = casteController.retrieveAllCastes();
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(castes, responseEntity.getBody());
    }

    @Test
    public void testCreateCaste() {
        Caste caste = new Caste(3, "SC");
        when(casteService.createCaste(caste)).thenReturn(caste);
        ResponseEntity<?> responseEntity = casteController.createCaste(caste);
        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(caste, responseEntity.getBody());
    }

    @Test
    public void testRemoveCaste() {
        Integer casteId = 1;
        ResponseEntity<?> responseEntity = casteController.removeCaste(casteId);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    public void testRetrieveSingleCaste() {
        Integer casteId = 1;
        Caste caste = new Caste(1, "General");
        when(casteService.getCaste(casteId)).thenReturn(caste);
        ResponseEntity<?> responseEntity = casteController.retrieveSingleCaste(casteId);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(caste, responseEntity.getBody());
    }
}

