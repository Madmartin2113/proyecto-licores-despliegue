package com.example.presentacionlicores.infrastructure.adapter.in.web;

import com.example.presentacionlicores.domain.model.Licor;
import com.example.presentacionlicores.domain.model.Presentacion;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.LicorRequest;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.LicorResponse;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.PresentacionRequest;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.PresentacionResponse;

public final class RestMapper {

    private RestMapper() {
    }

    public static Presentacion toDomain(PresentacionRequest request) {
        return new Presentacion(
                null,
                request.nombre(),
                request.volumenMl(),
                request.tipoEnvase(),
                request.precioBase()
        );
    }

    public static PresentacionResponse toResponse(Presentacion presentacion) {
        return new PresentacionResponse(
                presentacion.id(),
                presentacion.nombre(),
                presentacion.volumenMl(),
                presentacion.tipoEnvase(),
                presentacion.precioBase()
        );
    }

    public static Licor toDomain(LicorRequest request) {
        return new Licor(
                null,
                request.nombre(),
                request.categoria(),
                request.gradoAlcohol(),
                request.precio(),
                request.presentacionId(),
                request.stock()
        );
    }

    public static LicorResponse toResponse(Licor licor) {
        return new LicorResponse(
                licor.id(),
                licor.nombre(),
                licor.categoria(),
                licor.gradoAlcohol(),
                licor.precio(),
                licor.presentacionId(),
                licor.stock()
        );
    }
}
