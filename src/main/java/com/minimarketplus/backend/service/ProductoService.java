package com.minimarketplus.backend.service;

import com.minimarketplus.backend.model.Producto;
import com.minimarketplus.backend.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Producto guardar(Producto producto) {
        // Aquí se puede añadir sanitización de entradas si es requerido
        if(producto.getNombre() != null) {
            producto.setNombre(producto.getNombre().trim());
        }
        return productoRepository.save(producto);
    }
}