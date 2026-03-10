package com.example.presentacionlicores.domain.port.in;

import com.example.presentacionlicores.domain.model.Licor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface LicorUseCase {
    Flux<Licor> listar();

    Mono<Licor> obtenerPorId(Long id);

    Mono<Licor> crear(Licor licor);

    Mono<Licor> actualizar(Long id, Licor licor);

    Mono<Void> eliminar(Long id);
}
