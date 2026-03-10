package com.example.presentacionlicores.domain.port.out;

import com.example.presentacionlicores.domain.model.Licor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface LicorRepositoryPort {
    Flux<Licor> findAll();

    Mono<Licor> findById(Long id);

    Mono<Licor> save(Licor licor);

    Mono<Void> deleteById(Long id);

    Mono<Boolean> existsById(Long id);
}
