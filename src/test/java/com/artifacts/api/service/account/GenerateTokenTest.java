package com.artifacts.api.service.account;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openapitools.client.model.TokenResponseSchema;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

public class GenerateTokenTest {
    private TokenResponseSchema token;

    @BeforeEach
    void setUp() {
        token = new TokenResponseSchema();
    }

    @Test
    void whenTokenIsSet_tokenResponseSchema_shouldReturnToken() {
        token.setToken("test-token");

        ResponseEntity<TokenResponseSchema> response = new ResponseEntity<>(token, HttpStatus.OK);

        assertEquals("test-token", response.getBody().getToken());
    }
}