package com.minimarketplus.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "inventarios")
public class Inventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "producto_id", unique = true)
    private Producto producto;

    private Integer cantidadStock;

    public Inventario() {}
    public Inventario(Long id, Producto producto, Integer cantidadStock) {
        this.id = id;
        this.producto = producto;
        this.cantidadStock = cantidadStock;
    }

    public Long getId() { return id; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Integer getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(Integer cantidadStock) { this.cantidadStock = cantidadStock; }
}