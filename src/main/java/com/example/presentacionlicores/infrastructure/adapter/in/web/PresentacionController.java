package com.example.presentacionlicores.infrastructure.adapter.in.web;

import com.example.presentacionlicores.domain.port.in.PresentacionUseCase;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.PresentacionRequest;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.PresentacionResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/presentaciones")
public class PresentacionController {

    private final PresentacionUseCase presentacionUseCase;

    public PresentacionController(PresentacionUseCase presentacionUseCase) {
        this.presentacionUseCase = presentacionUseCase;
    }

    @GetMapping
    public Flux<PresentacionResponse> listar() {
        return presentacionUseCase.listar().map(RestMapper::toResponse);
    }

    @GetMapping("/{id}")
    public Mono<PresentacionResponse> obtenerPorId(@PathVariable Long id) {
        return presentacionUseCase.obtenerPorId(id).map(RestMapper::toResponse);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<PresentacionResponse> crear(@Valid @RequestBody PresentacionRequest request) {
        return presentacionUseCase.crear(RestMapper.toDomain(request)).map(RestMapper::toResponse);
    }

    @PutMapping("/{id}")
    public Mono<PresentacionResponse> actualizar(@PathVariable Long id, @Valid @RequestBody PresentacionRequest request) {
        return presentacionUseCase.actualizar(id, RestMapper.toDomain(request)).map(RestMapper::toResponse);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return presentacionUseCase.eliminar(id);
    }
}
