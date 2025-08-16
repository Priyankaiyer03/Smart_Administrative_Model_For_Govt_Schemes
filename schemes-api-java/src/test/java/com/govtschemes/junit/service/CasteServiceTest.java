package com.govtschemes.junit.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import com.govtschemes.entity.Caste;
import com.govtschemes.repository.CasteRepository;
import com.govtschemes.service.CasteService;

public class CasteServiceTest {

    @Mock
    private CasteRepository casteRepository;

    private CasteService casteService;

    private Caste caste;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        casteService = new CasteService(casteRepository);
        caste = new Caste(1, "General");
    }

    @Test
    public void testGetCaste() {
        Mockito.when(casteRepository.findById(caste.getId())).thenReturn(Optional.of(caste));
        assertEquals(caste, casteService.getCaste(caste.getId()));
    }

    @Test
    public void testGetCasteNotFoundException() {
        Mockito.when(casteRepository.findById(caste.getId())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> casteService.getCaste(caste.getId()));
    }

    @Test
    public void testGetAllCaste() {
        List<Caste> casteList = new ArrayList<Caste>();
        casteList.add(caste);
        Mockito.when(casteRepository.findAll()).thenReturn(casteList);
        assertEquals(casteList, casteService.getAllCaste());
    }

    @Test
    public void testCreateCaste() {
        Mockito.when(casteRepository.save(caste)).thenReturn(caste);
        assertEquals(caste, casteService.createCaste(caste));
    }

    @Test
    public void testDeleteCaste() {
        Mockito.when(casteRepository.findById(caste.getId())).thenReturn(Optional.of(caste));
        casteService.deleteCaste(caste.getId());
        Mockito.verify(casteRepository, Mockito.times(1)).delete(caste);
    }

    @Test
    public void testDeleteCasteNotFoundException() {
        Mockito.when(casteRepository.findById(caste.getId())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> casteService.deleteCaste(caste.getId()));
    }

}
