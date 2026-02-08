package com.project.evaluacionjhonjimenez.controller;

import com.project.evaluacionjhonjimenez.controller.rest.PostController;
import com.project.evaluacionjhonjimenez.service.PostService;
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
class PostControllerTest {

    @Mock
    private PostService postService;

    @InjectMocks
    private PostController postController;

    @Test
    void givenValidUserId_whenGetTitlesByUserId_thenReturnOkWithTitles() {
        // Given
        Long userId = 1L;
        List<String> expectedTitles = Arrays.asList("Title 1", "Title 2");
        when(postService.getTitlesByUserId(userId)).thenReturn(expectedTitles);

        // When
        ResponseEntity<List<String>> response = postController.getTitlesByUserId(userId);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        verify(postService, times(1)).getTitlesByUserId(userId);
    }
}