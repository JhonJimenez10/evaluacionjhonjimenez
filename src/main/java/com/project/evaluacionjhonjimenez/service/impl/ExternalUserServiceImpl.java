package com.project.evaluacionjhonjimenez.service.impl;

import com.project.evaluacionjhonjimenez.dto.ExternalUserDTO;
import com.project.evaluacionjhonjimenez.service.ExternalUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ExternalUserServiceImpl implements ExternalUserService {

    private static final Logger log = LoggerFactory.getLogger(ExternalUserServiceImpl.class);
    private final RestTemplate restTemplate;
    private static final String API_URL = "https://jsonplaceholder.typicode.com/users";

    public ExternalUserServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<ExternalUserDTO> getAllExternalUsers() {
        try {
            log.info("Consumiendo API externa de usuarios: {}", API_URL);

            ResponseEntity<List<ExternalUserDTO>> response = restTemplate.exchange(
                    API_URL,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<ExternalUserDTO>>() {}
            );

            List<ExternalUserDTO> users = response.getBody();

            if (users != null) {
                log.info("Se obtuvieron {} usuarios de la API externa", users.size());
                return users;
            }

            log.warn("No se obtuvieron usuarios de la API externa");
            return List.of();

        } catch (Exception e) {
            log.error("Error al consumir la API externa de usuarios: {}", e.getMessage(), e);
            throw new RuntimeException("Error al obtener usuarios de la API externa", e);
        }
    }
}