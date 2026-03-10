package com.example.presentacionlicores.infrastructure.adapter.in.web.dto;

import java.time.Instant;
import java.util.List;

public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String path,
        List<String> details
) {
}
