package com.example.presentacionlicores.infrastructure.adapter.in.web;

import com.example.presentacionlicores.domain.exception.DomainException;
import com.example.presentacionlicores.domain.exception.NotFoundException;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.ApiError;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;

import java.time.Instant;
import java.util.List;

@Order(-2)
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiError handleNotFound(NotFoundException ex, ServerWebExchange exchange) {
        return build(HttpStatus.NOT_FOUND, "Recurso no encontrado", List.of(ex.getMessage()), exchange);
    }

    @ExceptionHandler({DomainException.class, IllegalArgumentException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleBadRequest(RuntimeException ex, ServerWebExchange exchange) {
        return build(HttpStatus.BAD_REQUEST, "Solicitud invalida", List.of(ex.getMessage()), exchange);
    }

    @ExceptionHandler(WebExchangeBindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleValidation(WebExchangeBindException ex, ServerWebExchange exchange) {
        List<String> details = ex.getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .toList();
        return build(HttpStatus.BAD_REQUEST, "Error de validacion", details, exchange);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiError handleUnexpected(Exception ex, ServerWebExchange exchange) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno", List.of(ex.getMessage()), exchange);
    }

    private ApiError build(HttpStatus status, String error, List<String> details, ServerWebExchange exchange) {
        return new ApiError(
                Instant.now(),
                status.value(),
                error,
                exchange.getRequest().getPath().value(),
                details
        );
    }
}
