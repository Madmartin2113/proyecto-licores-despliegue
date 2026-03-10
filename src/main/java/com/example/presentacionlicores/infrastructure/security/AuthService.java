package com.example.presentacionlicores.infrastructure.security;

import com.example.presentacionlicores.domain.exception.DomainException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final Map<String, UserCredentials> users;

    public AuthService(PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.users = Map.of(
                "admin", new UserCredentials(passwordEncoder.encode("admin123"), List.of("ROLE_ADMIN")),
                "user", new UserCredentials(passwordEncoder.encode("user123"), List.of("ROLE_USER"))
        );
    }

    public String login(String username, String password) {
        UserCredentials credentials = users.get(username);
        if (credentials == null || !passwordEncoder.matches(password, credentials.passwordHash())) {
            throw new DomainException("Credenciales invalidas");
        }
        return jwtService.generateToken(username, credentials.roles());
    }

    private record UserCredentials(String passwordHash, List<String> roles) {
    }
}
