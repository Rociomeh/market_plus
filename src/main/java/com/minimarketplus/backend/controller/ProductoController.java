package com.minimarketplus.backend.controller;

import com.minimarketplus.backend.model.Producto;
import com.minimarketplus.backend.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // ÉXITO: ADMIN, CAJERO y CLIENTE pueden visualizar el catálogo
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CAJERO', 'CLIENTE')")
    public ResponseEntity<List<Producto>> listarProductos() {
        return ResponseEntity.ok(productoRepository.findAll());
    }

    // CRÍTICO: Operación de edición acotada exclusivamente al perfil ADMINISTRADOR
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Producto> guardarProducto(@RequestBody Producto producto) {
        Producto guardado = productoRepository.save(producto);
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }
}