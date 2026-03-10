package com.example.presentacionlicores.application.service;

import com.example.presentacionlicores.domain.exception.DomainException;
import com.example.presentacionlicores.domain.exception.NotFoundException;
import com.example.presentacionlicores.domain.model.Presentacion;
import com.example.presentacionlicores.domain.port.in.PresentacionUseCase;
import com.example.presentacionlicores.domain.port.out.PresentacionRepositoryPort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
public class PresentacionService implements PresentacionUseCase {

    private final PresentacionRepositoryPort repository;

    public PresentacionService(PresentacionRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Flux<Presentacion> listar() {
        return repository.findAll();
    }

    @Override
    public Mono<Presentacion> obtenerPorId(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Presentacion no encontrada: " + id)));
    }

    @Override
    public Mono<Presentacion> crear(Presentacion presentacion) {
        validar(presentacion);
        return repository.save(new Presentacion(
                null,
                presentacion.nombre(),
                presentacion.volumenMl(),
                presentacion.tipoEnvase(),
                presentacion.precioBase()
        ));
    }

    @Override
    public Mono<Presentacion> actualizar(Long id, Presentacion presentacion) {
        validar(presentacion);
        return obtenerPorId(id)
                .flatMap(existing -> repository.save(new Presentacion(
                        id,
                        presentacion.nombre(),
                        presentacion.volumenMl(),
                        presentacion.tipoEnvase(),
                        presentacion.precioBase()
                )));
    }

    @Override
    public Mono<Void> eliminar(Long id) {
        return obtenerPorId(id).flatMap(found -> repository.deleteById(id));
    }

    private void validar(Presentacion presentacion) {
        if (presentacion.volumenMl() == null || presentacion.volumenMl() <= 0) {
            throw new DomainException("El volumen debe ser mayor que cero");
        }
        if (presentacion.precioBase() == null || presentacion.precioBase().compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("El precio base no puede ser negativo");
        }
    }
}
