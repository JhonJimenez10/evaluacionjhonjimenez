package com.project.evaluacionjhonjimenez.controller.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/v1/posts")
public interface PostApi {

    @GetMapping("/titles/{userId}")
    ResponseEntity<List<String>> getTitlesByUserId(@PathVariable Long userId);

    @GetMapping("/reload")
    ResponseEntity<String> reloadPosts();
}