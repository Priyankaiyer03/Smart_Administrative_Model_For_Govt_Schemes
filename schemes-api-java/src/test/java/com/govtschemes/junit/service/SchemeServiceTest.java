package com.govtschemes.junit.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.govtschemes.entity.Member;
import com.govtschemes.entity.Scheme;
import com.govtschemes.repository.SchemeRepository;
import com.govtschemes.service.SchemeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class SchemeServiceTest {

    @Mock
    private SchemeRepository schemeRepository;

    @InjectMocks
    private SchemeService schemeService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testCreateScheme() {
        Scheme scheme = new Scheme();
        scheme.setTitle("New Scheme");

        when(schemeRepository.save(scheme)).thenReturn(scheme);

        Scheme createdScheme = schemeService.createScheme(scheme);

        assertEquals("New Scheme", createdScheme.getTitle());
        assertEquals("running", createdScheme.getStatus());
    }

    @Test
    public void testGetScheme() {
        Scheme scheme = new Scheme();
        scheme.setId(1);
        scheme.setTitle("Test Scheme");

        when(schemeRepository.findById(1)).thenReturn(Optional.of(scheme));

        Scheme retrievedScheme = schemeService.getScheme(1);

        assertEquals(1, retrievedScheme.getId());
        assertEquals("Test Scheme", retrievedScheme.getTitle());
    }

    @Test
    public void testGetSchemeNotFound() {
        when(schemeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            schemeService.getScheme(1);
        });
    }

    @Test
    public void testGetAllSchemes() {
        List<Scheme> schemes = new ArrayList<>();
        schemes.add(new Scheme());
        schemes.add(new Scheme());

        when(schemeRepository.findAll()).thenReturn(schemes);

        List<Scheme> retrievedSchemes = schemeService.getAllSchemes();

        assertEquals(2, retrievedSchemes.size());
    }

    @Test
    public void testUpdateScheme() {
        Scheme scheme = new Scheme();
        scheme.setId(1);
        scheme.setTitle("Old Scheme");

        Scheme updatedScheme = new Scheme();
        updatedScheme.setId(1);
        updatedScheme.setTitle("New Scheme");

        when(schemeRepository.findById(1)).thenReturn(Optional.of(scheme));
        when(schemeRepository.save(scheme)).thenReturn(updatedScheme);

        Scheme savedScheme = schemeService.updateScheme(1, updatedScheme);

        assertEquals(1, savedScheme.getId());
        assertEquals("New Scheme", savedScheme.getTitle());
    }

    @Test
    public void testUpdateSchemeNotFound() {
        Scheme scheme = new Scheme();
        scheme.setId(1);
        scheme.setTitle("Old Scheme");

        when(schemeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            schemeService.updateScheme(1, scheme);
        });
    }

    @Test
    public void testDeleteScheme() {
        Scheme scheme = new Scheme();
        scheme.setId(1);
        scheme.setTitle("Test Scheme");

        when(schemeRepository.findById(1)).thenReturn(Optional.of(scheme));

        schemeService.deleteScheme(1);
    }

    @Test
    public void testDeleteSchemeNotFound() {
        when(schemeRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            schemeService.deleteScheme(1);
        });
    }

}