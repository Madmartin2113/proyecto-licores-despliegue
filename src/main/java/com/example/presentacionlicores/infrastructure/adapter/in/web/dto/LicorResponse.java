package com.example.presentacionlicores.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;

public record LicorResponse(
        Long id,
        String nombre,
        String categoria,
        BigDecimal gradoAlcohol,
        BigDecimal precio,
        Long presentacionId,
        Integer stock
) {
}
