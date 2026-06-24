package com.minimarketplus.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    @PutMapping("/stock/{productoId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CAJERO')")
    public ResponseEntity<String> actualizarStock(@PathVariable Long productoId, @RequestParam Integer cantidad) {
        // Simulación de actualización exitosa
        return ResponseEntity.ok("Stock actualizado correctamente para el producto ID: " + productoId);
    }
}