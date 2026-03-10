package com.example.presentacionlicores.infrastructure.adapter.in.web;

import com.example.presentacionlicores.domain.port.in.LicorUseCase;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.LicorRequest;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.LicorResponse;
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
@RequestMapping("/api/licores")
public class LicorController {

    private final LicorUseCase licorUseCase;

    public LicorController(LicorUseCase licorUseCase) {
        this.licorUseCase = licorUseCase;
    }

    @GetMapping
    public Flux<LicorResponse> listar() {
        return licorUseCase.listar().map(RestMapper::toResponse);
    }

    @GetMapping("/{id}")
    public Mono<LicorResponse> obtenerPorId(@PathVariable Long id) {
        return licorUseCase.obtenerPorId(id).map(RestMapper::toResponse);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<LicorResponse> crear(@Valid @RequestBody LicorRequest request) {
        return licorUseCase.crear(RestMapper.toDomain(request)).map(RestMapper::toResponse);
    }

    @PutMapping("/{id}")
    public Mono<LicorResponse> actualizar(@PathVariable Long id, @Valid @RequestBody LicorRequest request) {
        return licorUseCase.actualizar(id, RestMapper.toDomain(request)).map(RestMapper::toResponse);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return licorUseCase.eliminar(id);
    }
}
