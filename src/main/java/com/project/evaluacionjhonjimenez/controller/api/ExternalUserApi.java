package com.project.evaluacionjhonjimenez.controller.api;

import com.project.evaluacionjhonjimenez.dto.ExternalUserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/external")
public interface ExternalUserApi {

    @GetMapping("/users")
    ResponseEntity<List<ExternalUserDTO>> getAllExternalUsers();
}