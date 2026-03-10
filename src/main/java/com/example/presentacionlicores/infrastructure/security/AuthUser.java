package com.example.presentacionlicores.infrastructure.security;

import java.util.List;

public record AuthUser(String username, List<String> roles) {
}
