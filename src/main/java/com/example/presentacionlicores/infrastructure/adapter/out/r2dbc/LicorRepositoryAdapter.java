package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc;

import com.example.presentacionlicores.domain.model.Licor;
import com.example.presentacionlicores.domain.port.out.LicorRepositoryPort;
import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.mapper.LicorEntityMapper;
import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.repository.SpringDataLicorRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class LicorRepositoryAdapter implements LicorRepositoryPort {

    private final SpringDataLicorRepository repository;

    public LicorRepositoryAdapter(SpringDataLicorRepository repository) {
        this.repository = repository;
    }

    @Override
    public Flux<Licor> findAll() {
        return repository.findAll().map(LicorEntityMapper::toDomain);
    }

    @Override
    public Mono<Licor> findById(Long id) {
        return repository.findById(id).map(LicorEntityMapper::toDomain);
    }

    @Override
    public Mono<Licor> save(Licor licor) {
        return repository.save(LicorEntityMapper.toEntity(licor))
                .map(LicorEntityMapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return repository.existsById(id);
    }
}
