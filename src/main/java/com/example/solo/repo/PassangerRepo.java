package com.example.solo.repo;

import org.springframework.jdbc.core.JdbcTemplate;

import tools.jackson.databind.ObjectMapper;

public class PassangerRepo {
    private final ObjectMapper objectMapper;
    private final JdbcTemplate jdbcTemplate;

    public PassangerRepo(ObjectMapper objectMapper, JdbcTemplate jdbcTemplate) {
        this.objectMapper = objectMapper;
        this.jdbcTemplate = jdbcTemplate;
    }

}
