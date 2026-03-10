package com.example.presentacionlicores.infrastructure.adapter.in.web;

import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.LoginRequest;
import com.example.presentacionlicores.infrastructure.adapter.in.web.dto.LoginResponse;
import com.example.presentacionlicores.infrastructure.security.AuthService;
import com.example.presentacionlicores.infrastructure.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public Mono<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return Mono.fromSupplier(() -> authService.login(request.username(), request.password()))
                .map(token -> new LoginResponse("Bearer", token, jwtService.expirationSeconds()));
    }
}
