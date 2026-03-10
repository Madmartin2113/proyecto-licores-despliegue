package com.example.presentacionlicores.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PresentacionRequest(
        @NotBlank(message = "nombre es obligatorio")
        String nombre,
        @NotNull(message = "volumenMl es obligatorio")
        @Positive(message = "volumenMl debe ser mayor a cero")
        Integer volumenMl,
        @NotBlank(message = "tipoEnvase es obligatorio")
        String tipoEnvase,
        @NotNull(message = "precioBase es obligatorio")
        @DecimalMin(value = "0.00", inclusive = true, message = "precioBase no puede ser negativo")
        BigDecimal precioBase
) {
}
