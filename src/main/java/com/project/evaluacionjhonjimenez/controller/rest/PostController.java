package com.project.evaluacionjhonjimenez.controller.rest;

import com.project.evaluacionjhonjimenez.controller.api.PostApi;
import com.project.evaluacionjhonjimenez.service.PostService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PostController implements PostApi {

    private static final Logger log = LoggerFactory.getLogger(PostController.class);
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @Override
    public ResponseEntity<List<String>> getTitlesByUserId(Long userId) {
        log.info("Solicitando títulos para userId: {}", userId);
        List<String> titles = postService.getTitlesByUserId(userId);

        if (titles.isEmpty()) {
            log.warn("No se encontraron títulos para el userId: {}", userId);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(titles);
    }

    @Override
    public ResponseEntity<String> reloadPosts() {
        log.info("Recargando posts desde la API externa...");
        postService.fetchAndSavePosts();
        return new ResponseEntity<>("Posts recargados exitosamente", HttpStatus.OK);
    }
}