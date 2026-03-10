package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc;

import com.example.presentacionlicores.domain.model.Presentacion;
import com.example.presentacionlicores.domain.port.out.PresentacionRepositoryPort;
import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.mapper.PresentacionEntityMapper;
import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.repository.SpringDataPresentacionRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class PresentacionRepositoryAdapter implements PresentacionRepositoryPort {

    private final SpringDataPresentacionRepository repository;

    public PresentacionRepositoryAdapter(SpringDataPresentacionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Flux<Presentacion> findAll() {
        return repository.findAll().map(PresentacionEntityMapper::toDomain);
    }

    @Override
    public Mono<Presentacion> findById(Long id) {
        return repository.findById(id).map(PresentacionEntityMapper::toDomain);
    }

    @Override
    public Mono<Presentacion> save(Presentacion presentacion) {
        return repository.save(PresentacionEntityMapper.toEntity(presentacion))
                .map(PresentacionEntityMapper::toDomain);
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
