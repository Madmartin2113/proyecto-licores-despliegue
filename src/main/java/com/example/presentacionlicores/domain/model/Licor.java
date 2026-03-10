package com.example.presentacionlicores.domain.model;

import java.math.BigDecimal;

public record Licor(
        Long id,
        String nombre,
        String categoria,
        BigDecimal gradoAlcohol,
        BigDecimal precio,
        Long presentacionId,
        Integer stock
) {
}
