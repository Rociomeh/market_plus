package com.minimarketplus.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    // CRÍTICO: Solo el Cajero o Administrador puede generar transacciones comerciales
    @PostMapping
    @PreAuthorize("hasAnyRole('CAJERO', 'ADMIN')")
    public ResponseEntity<String> registrarVenta() {
        return ResponseEntity.ok("Venta procesada exitosamente");
    }
}