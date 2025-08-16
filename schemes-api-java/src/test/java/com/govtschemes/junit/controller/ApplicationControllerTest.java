package com.govtschemes.junit.controller;

import com.govtschemes.controller.ApplicationController;
import com.govtschemes.entity.Application;
import com.govtschemes.service.ApplicationService;

import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ApplicationControllerTest {

    @Mock
    private ApplicationService applicationService;

    @InjectMocks
    private ApplicationController applicationController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testRetrieveAllApplications() {
        List<Application> applications = new ArrayList<>();
        when(applicationService.getAllApplications()).thenReturn(applications);

        ResponseEntity<?> responseEntity = applicationController.retrieveAllApplications();

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(applications, responseEntity.getBody());
    }

    @Test
    void testRetrieveAllApplicationsByMember() {
        Long memberId = 1L;
        List<Application> applications = new ArrayList<>();
        when(applicationService.getAllApplicationsByMember(memberId)).thenReturn(applications);

        ResponseEntity<?> responseEntity = applicationController.retrieveAllApplicationsByMember(memberId);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(applications, responseEntity.getBody());
    }

    @Test
    void testRetrieveSingleApplication() {
        Long applicationId = 1L;
        Application application = new Application();
        when(applicationService.getSingleApplication(applicationId)).thenReturn(application);

        ResponseEntity<?> responseEntity = applicationController.retrieveSingleApplication(applicationId);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(application, responseEntity.getBody());
    }

    @Test
    void testCreateNewApplication() throws IOException {
        Long memberId = 1L;
        Integer schemeId = 1;
        Application application = new Application();
        when(applicationService.createApplication(memberId, schemeId)).thenReturn(application);

        ResponseEntity<?> responseEntity = applicationController.createNewApplication(memberId, schemeId);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(application, responseEntity.getBody());
    }

    @Test
    void testUpdateTheApplication() {
        Long applicationId = 1L;
        Application application = new Application();
        when(applicationService.updateApplication(applicationId, application)).thenReturn(application);

        ResponseEntity<?> responseEntity = applicationController.updateTheApplication(applicationId, application);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals(application, responseEntity.getBody());
    }

    @Test
    void testRemoveTheApplication() {
        Long applicationId = 1L;

        ResponseEntity<?> responseEntity = applicationController.removeTheApplication(applicationId);

        verify(applicationService, times(1)).deleteApplication(applicationId);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals("Application removed successfully!!", responseEntity.getBody());
    }

    
}
