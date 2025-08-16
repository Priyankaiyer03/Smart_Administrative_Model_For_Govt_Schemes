package com.govtschemes.junit.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.govtschemes.controller.UserTypeController;
import com.govtschemes.entity.UserType;
import com.govtschemes.service.UserTypeService;

@ExtendWith(MockitoExtension.class)
public class UserTypeControllerTest {

    @Mock
    private UserTypeService userTypeService;

    @InjectMocks
    private UserTypeController userTypeController;

    private UserType userType;
    private List<UserType> userTypes;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);

        userType = new UserType();
        userType.setId(1);
        userType.setUserType("Admin");

        userTypes = new ArrayList<>();
        userTypes.add(userType);
    }

    @Test
    public void testRetrieveAllUserTypes() {
        when(userTypeService.getAllUserType()).thenReturn(userTypes);

        ResponseEntity<?> responseEntity = userTypeController.retrieveAllUserTypes();

        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(responseEntity.getBody()).isEqualTo(userTypes);
    }

    @Test
    public void testRetrieveSingleUserType() {
        when(userTypeService.getUserType(userType.getId())).thenReturn(userType);

        ResponseEntity<?> responseEntity = userTypeController.retrieveSingleUserType(userType.getId());

        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(responseEntity.getBody()).isEqualTo(userType);
    }

    @Test
    public void testCreateUserType() {
        when(userTypeService.createUserType(userType)).thenReturn(userType);

        ResponseEntity<?> responseEntity = userTypeController.createUserType(userType);

        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(responseEntity.getBody()).isEqualTo(userType);
    }

    @Test
    public void testRemoveUserType() {
        ResponseEntity<?> responseEntity = userTypeController.removeUserType(userType.getId());

        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(responseEntity.getBody()).isEqualTo("UserType removed successfully!!");
    }
}
