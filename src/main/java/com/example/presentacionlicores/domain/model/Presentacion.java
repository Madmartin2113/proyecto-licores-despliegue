package com.example.presentacionlicores.domain.model;

import java.math.BigDecimal;

public record Presentacion(
        Long id,
        String nombre,
        Integer volumenMl,
        String tipoEnvase,
        BigDecimal precioBase
) {
}
