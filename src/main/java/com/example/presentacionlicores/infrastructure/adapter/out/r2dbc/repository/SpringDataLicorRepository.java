package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.repository;

import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.entity.LicorEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface SpringDataLicorRepository extends ReactiveCrudRepository<LicorEntity, Long> {
}
