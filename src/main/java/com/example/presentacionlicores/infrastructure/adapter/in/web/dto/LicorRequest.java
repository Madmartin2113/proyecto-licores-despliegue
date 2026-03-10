package com.example.presentacionlicores.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record LicorRequest(
        @NotBlank(message = "nombre es obligatorio")
        String nombre,
        @NotBlank(message = "categoria es obligatoria")
        String categoria,
        @NotNull(message = "gradoAlcohol es obligatorio")
        @DecimalMin(value = "0.00", inclusive = true, message = "gradoAlcohol no puede ser negativo")
        @DecimalMax(value = "100.00", inclusive = true, message = "gradoAlcohol no puede ser mayor a 100")
        BigDecimal gradoAlcohol,
        @NotNull(message = "precio es obligatorio")
        @DecimalMin(value = "0.00", inclusive = true, message = "precio no puede ser negativo")
        BigDecimal precio,
        @NotNull(message = "presentacionId es obligatorio")
        Long presentacionId,
        @NotNull(message = "stock es obligatorio")
        @PositiveOrZero(message = "stock no puede ser negativo")
        Integer stock
) {
}
