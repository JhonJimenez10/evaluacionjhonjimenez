package com.project.evaluacionjhonjimenez.controller.rest;

import com.project.evaluacionjhonjimenez.controller.api.ExternalUserApi;
import com.project.evaluacionjhonjimenez.dto.ExternalUserDTO;
import com.project.evaluacionjhonjimenez.service.ExternalUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExternalUserController implements ExternalUserApi {

    private static final Logger log = LoggerFactory.getLogger(ExternalUserController.class);
    private final ExternalUserService externalUserService;

    public ExternalUserController(ExternalUserService externalUserService) {
        this.externalUserService = externalUserService;
    }

    @Override
    public ResponseEntity<List<ExternalUserDTO>> getAllExternalUsers() {
        log.info("Solicitando usuarios externos");
        List<ExternalUserDTO> users = externalUserService.getAllExternalUsers();
        return ResponseEntity.ok(users);
    }
}