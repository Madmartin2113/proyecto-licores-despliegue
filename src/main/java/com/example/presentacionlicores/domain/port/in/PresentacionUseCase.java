package com.example.presentacionlicores.domain.port.in;

import com.example.presentacionlicores.domain.model.Presentacion;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PresentacionUseCase {
    Flux<Presentacion> listar();

    Mono<Presentacion> obtenerPorId(Long id);

    Mono<Presentacion> crear(Presentacion presentacion);

    Mono<Presentacion> actualizar(Long id, Presentacion presentacion);

    Mono<Void> eliminar(Long id);
}
