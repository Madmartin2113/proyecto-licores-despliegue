package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("presentaciones")
public class PresentacionEntity {
    @Id
    private Long id;
    @Column("nombre")
    private String nombre;
    @Column("volumen_ml")
    private Integer volumenMl;
    @Column("tipo_envase")
    private String tipoEnvase;
    @Column("precio_base")
    private BigDecimal precioBase;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(Integer volumenMl) {
        this.volumenMl = volumenMl;
    }

    public String getTipoEnvase() {
        return tipoEnvase;
    }

    public void setTipoEnvase(String tipoEnvase) {
        this.tipoEnvase = tipoEnvase;
    }

    public BigDecimal getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(BigDecimal precioBase) {
        this.precioBase = precioBase;
    }
}
