package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("licores")
public class LicorEntity {
    @Id
    private Long id;
    @Column("nombre")
    private String nombre;
    @Column("categoria")
    private String categoria;
    @Column("grado_alcohol")
    private BigDecimal gradoAlcohol;
    @Column("precio")
    private BigDecimal precio;
    @Column("presentacion_id")
    private Long presentacionId;
    @Column("stock")
    private Integer stock;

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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getGradoAlcohol() {
        return gradoAlcohol;
    }

    public void setGradoAlcohol(BigDecimal gradoAlcohol) {
        this.gradoAlcohol = gradoAlcohol;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Long getPresentacionId() {
        return presentacionId;
    }

    public void setPresentacionId(Long presentacionId) {
        this.presentacionId = presentacionId;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
