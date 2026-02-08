package com.project.evaluacionjhonjimenez.service;

import com.project.evaluacionjhonjimenez.repository.PostRepository;
import com.project.evaluacionjhonjimenez.service.impl.PostServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private PostServiceImpl postService;

    @Test
    void givenDatabaseHasPosts_whenGetTitlesByUserId_thenReturnTitles() {
        // Given
        Long userId = 1L;
        List<String> expectedTitles = Arrays.asList("Title 1", "Title 2", "Title 3");

        when(postRepository.count()).thenReturn(10L);
        when(postRepository.findTitlesByUserId(userId)).thenReturn(expectedTitles);

        // When
        List<String> result = postService.getTitlesByUserId(userId);

        // Then
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("Title 1", result.get(0));
        verify(postRepository, times(1)).findTitlesByUserId(userId);
    }
}