package com.example.presentacionlicores.application.service;

import com.example.presentacionlicores.domain.exception.DomainException;
import com.example.presentacionlicores.domain.exception.NotFoundException;
import com.example.presentacionlicores.domain.model.Licor;
import com.example.presentacionlicores.domain.port.in.LicorUseCase;
import com.example.presentacionlicores.domain.port.out.LicorRepositoryPort;
import com.example.presentacionlicores.domain.port.out.PresentacionRepositoryPort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
public class LicorService implements LicorUseCase {

    private final LicorRepositoryPort repository;
    private final PresentacionRepositoryPort presentacionRepository;

    public LicorService(LicorRepositoryPort repository, PresentacionRepositoryPort presentacionRepository) {
        this.repository = repository;
        this.presentacionRepository = presentacionRepository;
    }

    @Override
    public Flux<Licor> listar() {
        return repository.findAll();
    }

    @Override
    public Mono<Licor> obtenerPorId(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Licor no encontrado: " + id)));
    }

    @Override
    public Mono<Licor> crear(Licor licor) {
        validar(licor);
        return validarPresentacion(licor.presentacionId())
                .then(repository.save(new Licor(
                        null,
                        licor.nombre(),
                        licor.categoria(),
                        licor.gradoAlcohol(),
                        licor.precio(),
                        licor.presentacionId(),
                        licor.stock()
                )));
    }

    @Override
    public Mono<Licor> actualizar(Long id, Licor licor) {
        validar(licor);
        return obtenerPorId(id)
                .then(validarPresentacion(licor.presentacionId()))
                .then(repository.save(new Licor(
                        id,
                        licor.nombre(),
                        licor.categoria(),
                        licor.gradoAlcohol(),
                        licor.precio(),
                        licor.presentacionId(),
                        licor.stock()
                )));
    }

    @Override
    public Mono<Void> eliminar(Long id) {
        return obtenerPorId(id).flatMap(found -> repository.deleteById(id));
    }

    private Mono<Void> validarPresentacion(Long presentacionId) {
        return presentacionRepository.existsById(presentacionId)
                .flatMap(exists -> exists
                        ? Mono.empty()
                        : Mono.error(new DomainException("La presentacion asociada no existe: " + presentacionId)));
    }

    private void validar(Licor licor) {
        if (licor.stock() == null || licor.stock() < 0) {
            throw new DomainException("El stock no puede ser negativo");
        }
        if (licor.gradoAlcohol() == null
                || licor.gradoAlcohol().compareTo(BigDecimal.ZERO) < 0
                || licor.gradoAlcohol().compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new DomainException("El grado alcoholico debe estar entre 0 y 100");
        }
        if (licor.precio() == null || licor.precio().compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("El precio no puede ser negativo");
        }
        if (licor.presentacionId() == null) {
            throw new DomainException("presentacionId es obligatorio");
        }
    }
}
