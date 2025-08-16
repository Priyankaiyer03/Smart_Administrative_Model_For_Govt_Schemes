package com.govtschemes.junit.service;

import com.govtschemes.entity.Application;
import com.govtschemes.entity.Member;
import com.govtschemes.entity.Scheme;
import com.govtschemes.repository.ApplicationRepository;
import com.govtschemes.repository.MemberRepository;
import com.govtschemes.repository.SchemeRepository;
import com.govtschemes.service.ApplicationService;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@SpringBootTest
public class ApplicationServiceTest {

    @Mock
    private ApplicationRepository applicationRepository;
    @Mock
    private MemberRepository memberRepository;
    @Mock
    private SchemeRepository schemeRepository;
    @InjectMocks
    private ApplicationService applicationService;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    public void testGetAllApplications() {
        Application application1 = new Application();
        Application application2 = new Application();
        List<Application> applications = Arrays.asList(application1, application2);

        Mockito.when(applicationRepository.findAll()).thenReturn(applications);

        List<Application> result = applicationService.getAllApplications();

        assertEquals(applications, result);
    }

    @Test
    public void testGetSingleApplication() {
        Long applicationId = 1L;
        Application application = new Application();

        Mockito.when(applicationRepository.findById(applicationId)).thenReturn(Optional.of(application));

        Application result = applicationService.getSingleApplication(applicationId);

        assertEquals(application, result);
    }

    @Test
    public void testGetAllApplicationsByMember() {
        Long memberId = 1L;
        Member member = new Member();
        member.setId(memberId);
        Application application1 = new Application();
        application1.setMember(member);
        Application application2 = new Application();
        application2.setMember(member);
        List<Application> applications = Arrays.asList(application1, application2);

        Mockito.when(memberRepository.findById(memberId)).thenReturn(Optional.of(member));
        Mockito.when(applicationRepository.findAllByMember(member)).thenReturn(applications);

        List<Application> result = applicationService.getAllApplicationsByMember(memberId);

        assertEquals(applications, result);
    }

    @Test
    public void createApplication_shouldThrowExceptionWhenUserNotFound() {
        when(memberRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            applicationService.createApplication(1L, 1);
        });
    }

    @Test
    public void createApplication_shouldThrowExceptionWhenSchemeNotFound() {
        Member member = new Member();
        member.setId(1L);

        when(memberRepository.findById(member.getId())).thenReturn(Optional.of(member));
        when(schemeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            applicationService.createApplication(member.getId(), 1);
        });
    }

    @Test
    public void createApplication_shouldThrowExceptionWhenAlreadyApplied() {
        Member member = new Member();
        member.setId(1L);
        Scheme scheme = new Scheme();
        scheme.setId(1);

        when(memberRepository.findById(member.getId())).thenReturn(Optional.of(member));
        when(schemeRepository.findById(scheme.getId())).thenReturn(Optional.of(scheme));
        when(applicationRepository.existsByScheme(scheme)).thenReturn(true);
        when(applicationRepository.existsByMember(member)).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            applicationService.createApplication(member.getId(), scheme.getId());
        });
    }


    @Test
    public void testUpdateApplication() {
        Long applicationId = 1L;
        Application existingApplication = new Application();
        existingApplication.setId(applicationId);
        existingApplication.setStatus("pending");
        Application updatedApplication = new Application();
        updatedApplication.setStatus("approved");

        Mockito.when(applicationRepository.findById(applicationId)).thenReturn(Optional.of(existingApplication));
        Mockito.when(applicationRepository.save(existingApplication)).thenReturn(existingApplication);

        Application result = applicationService.updateApplication(applicationId, updatedApplication);

        assertEquals(existingApplication, result);
    }

    @Test
    public void deleteApplication_shouldThrowException_whenApplicationNotFound() {
        // Arrange
        when(applicationRepository.findById(anyLong())).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> applicationService.deleteApplication(1L));

        // Verify
        verify(applicationRepository, times(1)).findById(1L);
        verifyNoMoreInteractions(applicationRepository, memberRepository, schemeRepository);
    }

    @Test
    public void deleteApplication_shouldThrowException_whenApplicationStatusNotPending() {
        // Arrange
        Application application = new Application();
        application.setStatus("approved");
        when(applicationRepository.findById(anyLong())).thenReturn(Optional.of(application));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> applicationService.deleteApplication(1L));

        // Verify
        verify(applicationRepository, times(1)).findById(1L);
        verifyNoMoreInteractions(applicationRepository, memberRepository, schemeRepository);
    }

    @Test
    public void deleteApplication_shouldDeleteApplication_whenApplicationStatusIsPending() {
        // Arrange
        Application application = new Application();
        application.setStatus("pending");
        when(applicationRepository.findById(anyLong())).thenReturn(Optional.of(application));

        // Act
        applicationService.deleteApplication(1L);

        // Verify
        verify(applicationRepository, times(1)).findById(1L);
        verify(applicationRepository, times(1)).delete(application);
        verifyNoMoreInteractions(applicationRepository, memberRepository, schemeRepository);
    }
}
       
