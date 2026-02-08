package com.project.evaluacionjhonjimenez.controller;

import com.project.evaluacionjhonjimenez.controller.rest.ExternalUserController;
import com.project.evaluacionjhonjimenez.dto.ExternalUserDTO;
import com.project.evaluacionjhonjimenez.service.ExternalUserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExternalUserControllerTest {

    @Mock
    private ExternalUserService externalUserService;

    @InjectMocks
    private ExternalUserController externalUserController;

    @Test
    void givenValidRequest_whenGetAllExternalUsers_thenReturnOkWithUsers() {
        // Given
        ExternalUserDTO user1 = new ExternalUserDTO();
        user1.setId(1L);
        user1.setName("Leanne Graham");

        ExternalUserDTO user2 = new ExternalUserDTO();
        user2.setId(2L);
        user2.setName("Ervin Howell");

        List<ExternalUserDTO> expectedUsers = Arrays.asList(user1, user2);
        when(externalUserService.getAllExternalUsers()).thenReturn(expectedUsers);

        // When
        ResponseEntity<List<ExternalUserDTO>> response = externalUserController.getAllExternalUsers();

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        assertEquals("Leanne Graham", response.getBody().get(0).getName());
        verify(externalUserService, times(1)).getAllExternalUsers();
    }
}