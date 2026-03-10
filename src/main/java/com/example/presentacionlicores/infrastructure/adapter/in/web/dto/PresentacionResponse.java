package com.example.presentacionlicores.infrastructure.adapter.in.web.dto;

import java.math.BigDecimal;

public record PresentacionResponse(
        Long id,
        String nombre,
        Integer volumenMl,
        String tipoEnvase,
        BigDecimal precioBase
) {
}
