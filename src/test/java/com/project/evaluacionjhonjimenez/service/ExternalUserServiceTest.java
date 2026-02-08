package com.project.evaluacionjhonjimenez.service;

import com.project.evaluacionjhonjimenez.dto.ExternalUserDTO;
import com.project.evaluacionjhonjimenez.service.impl.ExternalUserServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExternalUserServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private ExternalUserServiceImpl externalUserService;

    @Test
    void givenValidApiResponse_whenGetAllExternalUsers_thenReturnUserList() {
        // Given
        ExternalUserDTO user1 = new ExternalUserDTO();
        user1.setId(1L);
        user1.setName("Leanne Graham");
        user1.setEmail("Sincere@april.biz");

        ExternalUserDTO user2 = new ExternalUserDTO();
        user2.setId(2L);
        user2.setName("Ervin Howell");
        user2.setEmail("Shanna@melissa.tv");

        List<ExternalUserDTO> mockUsers = Arrays.asList(user1, user2);
        ResponseEntity<List<ExternalUserDTO>> responseEntity =
                new ResponseEntity<>(mockUsers, HttpStatus.OK);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                isNull(),
                any(ParameterizedTypeReference.class)
        )).thenReturn(responseEntity);

        // When
        List<ExternalUserDTO> result = externalUserService.getAllExternalUsers();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Leanne Graham", result.get(0).getName());
        assertEquals("Ervin Howell", result.get(1).getName());
        verify(restTemplate, times(1)).exchange(
                anyString(),
                eq(HttpMethod.GET),
                isNull(),
                any(ParameterizedTypeReference.class)
        );
    }
}