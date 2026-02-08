package com.project.evaluacionjhonjimenez.service.impl;

import com.project.evaluacionjhonjimenez.domain.Post;
import com.project.evaluacionjhonjimenez.dto.PostDTO;
import com.project.evaluacionjhonjimenez.repository.PostRepository;
import com.project.evaluacionjhonjimenez.service.PostService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private static final Logger log = LoggerFactory.getLogger(PostServiceImpl.class);
    private final PostRepository postRepository;
    private final RestTemplate restTemplate;
    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    public PostServiceImpl(PostRepository postRepository, RestTemplate restTemplate) {
        this.postRepository = postRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    @Transactional
    public void fetchAndSavePosts() {
        try {
            log.info("Consumiendo API: {}", API_URL);

            postRepository.deleteAll();

            List<PostDTO> postsDTO = restTemplate.exchange(
                    API_URL,
                    org.springframework.http.HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<PostDTO>>() {}
            ).getBody();

            if (postsDTO != null && !postsDTO.isEmpty()) {
                List<Post> posts = postsDTO.stream()
                        .map(dto -> {
                            Post post = new Post();
                            post.setUserId(dto.getUserId());
                            post.setTitle(dto.getTitle());
                            post.setBody(dto.getBody());
                            return post;
                        })
                        .toList();

                postRepository.saveAll(posts);
                log.info("Se guardaron {} posts en la base de datos", posts.size());
            }
        } catch (Exception e) {
            log.error("Error al consumir la API externa: {}", e.getMessage(), e);
            throw new RuntimeException("Error al obtener posts de la API externa", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getTitlesByUserId(Long userId) {
        log.info("Buscando títulos para el userId: {}", userId);

        if (postRepository.count() == 0) {
            log.info("No hay posts en la BD, cargando desde API...");
            fetchAndSavePosts();
        }

        return postRepository.findTitlesByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Post> getAllPosts() {
        if (postRepository.count() == 0) {
            log.info("No hay posts en la BD, cargando desde API...");
            fetchAndSavePosts();
        }

        return postRepository.findAll();
    }
}