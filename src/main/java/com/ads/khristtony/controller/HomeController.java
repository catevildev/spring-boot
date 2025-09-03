package com.ads.khristtony.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    // GET - Home a pagina de inicio
    
    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Bem-vindo à API Spring Boot CRUD com SQLite!");
        response.put("version", "1.0.0");
        response.put("endpoints", Map.of(
            "usuarios", "/api/usuarios",
            "produtos", "/api/produtos", 
            "pedidos", "/api/pedidos"
        ));
        response.put("documentation", "Consulte o README.md para mais informações");
        return response;
    }
    
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("database", "SQLite");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return response;
    }
}

