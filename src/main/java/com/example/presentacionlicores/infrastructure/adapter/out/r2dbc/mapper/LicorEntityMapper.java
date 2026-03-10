package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.mapper;

import com.example.presentacionlicores.domain.model.Licor;
import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.entity.LicorEntity;

public final class LicorEntityMapper {

    private LicorEntityMapper() {
    }

    public static LicorEntity toEntity(Licor model) {
        LicorEntity entity = new LicorEntity();
        entity.setId(model.id());
        entity.setNombre(model.nombre());
        entity.setCategoria(model.categoria());
        entity.setGradoAlcohol(model.gradoAlcohol());
        entity.setPrecio(model.precio());
        entity.setPresentacionId(model.presentacionId());
        entity.setStock(model.stock());
        return entity;
    }

    public static Licor toDomain(LicorEntity entity) {
        return new Licor(
                entity.getId(),
                entity.getNombre(),
                entity.getCategoria(),
                entity.getGradoAlcohol(),
                entity.getPrecio(),
                entity.getPresentacionId(),
                entity.getStock()
        );
    }
}
