package com.project.evaluacionjhonjimenez.service;

import com.project.evaluacionjhonjimenez.domain.Post;

import java.util.List;

public interface PostService {

    void fetchAndSavePosts();

    List<String> getTitlesByUserId(Long userId);

    List<Post> getAllPosts();
}