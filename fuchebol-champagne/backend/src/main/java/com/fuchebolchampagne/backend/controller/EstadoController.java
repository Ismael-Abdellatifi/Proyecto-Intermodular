package com.fuchebolchampagne.backend.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint de comprobación: permite verificar que el back-end está en marcha.
 * GET http://localhost:8080/api/estado
 */
@RestController
@RequestMapping("/api")
public class EstadoController {

    @GetMapping("/estado")
    public Map<String, Object> estado() {
        return Map.of(
                "aplicacion", "Fuchebol Champagne",
                "componente", "backend",
                "estado", "OK",
                "fecha", LocalDateTime.now().toString());
    }
}
