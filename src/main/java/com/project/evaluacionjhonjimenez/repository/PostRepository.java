package com.project.evaluacionjhonjimenez.repository;

import com.project.evaluacionjhonjimenez.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query("SELECT p.title FROM Post p WHERE p.userId = :userId")
    List<String> findTitlesByUserId(@Param("userId") Long userId);

    List<Post> findByUserId(Long userId);
}