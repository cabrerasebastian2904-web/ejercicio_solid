package com.solid.ejemplo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        return ResponseEntity.ok(Map.of(
                "status", "ok",
                "message", "API SOLID activa",
                "endpoints", Map.of(
                        "clientes", "/api/clientes",
                        "pedidos", "/api/pedidos"
                )
        ));
    }
}
