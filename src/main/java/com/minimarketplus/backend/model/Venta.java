package com.minimarketplus.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double total;
    private LocalDateTime fecha;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuarioDecoder; // Cajero o administrador que realiza la venta

    public Venta() {}
    public Venta(Long id, Double total, LocalDateTime fecha, Usuario usuarioDecoder) {
        this.id = id;
        this.total = total;
        this.fecha = fecha;
        this.usuarioDecoder = usuarioDecoder;
    }

    public Long getId() { return id; }
    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public Usuario getUsuarioDecoder() { return usuarioDecoder; }
    public void setUsuarioDecoder(Usuario usuarioDecoder) { this.usuarioDecoder = usuarioDecoder; }
}