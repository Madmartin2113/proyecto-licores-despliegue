package com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.repository;

import com.example.presentacionlicores.infrastructure.adapter.out.r2dbc.entity.PresentacionEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface SpringDataPresentacionRepository extends ReactiveCrudRepository<PresentacionEntity, Long> {
}
