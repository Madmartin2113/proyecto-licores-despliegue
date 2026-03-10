package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.mapper;

import com.example.presentacionlicores.domain.model.Presentacion;
import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.entity.PresentacionEntity;

public final class PresentacionEntityMapper {

    private PresentacionEntityMapper() {
    }

    public static PresentacionEntity toEntity(Presentacion model) {
        PresentacionEntity entity = new PresentacionEntity();
        entity.setId(model.id());
        entity.setNombre(model.nombre());
        entity.setVolumenMl(model.volumenMl());
        entity.setTipoEnvase(model.tipoEnvase());
        entity.setPrecioBase(model.precioBase());
        return entity;
    }

    public static Presentacion toDomain(PresentacionEntity entity) {
        return new Presentacion(
                entity.getId(),
                entity.getNombre(),
                entity.getVolumenMl(),
                entity.getTipoEnvase(),
                entity.getPrecioBase()
        );
    }
}
