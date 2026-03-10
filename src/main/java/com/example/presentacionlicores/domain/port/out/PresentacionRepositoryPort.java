package com.example.presentacionlicores.domain.port.out;

import com.example.presentacionlicores.domain.model.Presentacion;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PresentacionRepositoryPort {
    Flux<Presentacion> findAll();

    Mono<Presentacion> findById(Long id);

    Mono<Presentacion> save(Presentacion presentacion);

    Mono<Void> deleteById(Long id);

    Mono<Boolean> existsById(Long id);
}
