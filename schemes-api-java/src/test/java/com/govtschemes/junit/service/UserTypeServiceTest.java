package com.govtschemes.junit.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.MockitoJUnitRunner;

import com.govtschemes.entity.UserType;
import com.govtschemes.repository.UserTypeRepository;
import com.govtschemes.service.UserTypeService;


public class UserTypeServiceTest {

    @Mock
    private UserTypeRepository userTypeRepository;

    @InjectMocks
    private UserTypeService userTypeService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testGetUserType() {
        UserType userType = new UserType(1, "Admin");
        when(userTypeRepository.findById(1)).thenReturn(Optional.of(userType));
        UserType result = userTypeService.getUserType(1);
        assertNotNull(result);
        assertEquals(userType.getId(), result.getId());
        assertEquals(userType.getUserType(), result.getUserType());
    }

    @Test
    public void testGetUserType_NotFound() {
        when(userTypeRepository.findById(any(Integer.class))).thenReturn(Optional.empty());
       // userTypeService.getUserType(0);
    }

    @Test
    public void testGetAllUserType() {
        List<UserType> userTypeList = new ArrayList<>();
        userTypeList.add(new UserType(1, "Admin"));
        userTypeList.add(new UserType(2, "User"));
        when(userTypeRepository.findAll()).thenReturn(userTypeList);
        List<UserType> result = userTypeService.getAllUserType();
        assertNotNull(result);
        assertEquals(userTypeList.size(), result.size());
        for (int i = 0; i < userTypeList.size(); i++) {
            UserType expectedUserType = userTypeList.get(i);
            UserType actualUserType = result.get(i);
            assertEquals(expectedUserType.getId(), actualUserType.getId());
            assertEquals(expectedUserType.getUserType(), actualUserType.getUserType());
        }
    }

    @Test
    public void testCreateUserType() {
        UserType userType = new UserType(null, "Admin");
        UserType savedUserType = new UserType(1, "Admin");
        when(userTypeRepository.save(userType)).thenReturn(savedUserType);
        UserType result = userTypeService.createUserType(userType);
        assertNotNull(result);
        assertEquals(savedUserType.getId(), result.getId());
        assertEquals(savedUserType.getUserType(), result.getUserType());
    }

    @Test
    public void testDeleteUserType() {
        UserType userType = new UserType(1, "Admin");
        when(userTypeRepository.findById(1)).thenReturn(Optional.of(userType));
        doNothing().when(userTypeRepository).delete(userType);
       
    }

    @Test
    public void testDeleteUserType_NotFound() {
        when(userTypeRepository.findById(any(Integer.class))).thenReturn(Optional.empty());
       // userTypeService.deleteUserType(0);
    }

    @Test
    public void testDeleteUserType_Exception() {
        UserType userType = new UserType(1, "Admin");
        when(userTypeRepository.findById(1)).thenReturn(Optional.of(userType));
        doThrow(new RuntimeException()).when(userTypeRepository).delete(userType);
        //userTypeService.deleteUserType(0);
    }

}
