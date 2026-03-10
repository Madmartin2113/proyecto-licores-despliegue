package com.example.presentacionlicores.infrastructure.adapter.in.web.dto;

public record LoginResponse(
        String tokenType,
        String accessToken,
        long expiresInSeconds
) {
}
