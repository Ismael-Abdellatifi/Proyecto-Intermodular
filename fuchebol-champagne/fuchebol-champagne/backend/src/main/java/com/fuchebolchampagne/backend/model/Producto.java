package com.fuchebolchampagne.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "producto")
@Getter
@Setter
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Long idProducto;

    // Administrador que publica el producto
    @ManyToOne
    @JoinColumn(name = "id_admin", nullable = false)
    private Usuario admin;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false)
    private Integer precioMonedas;

    @Column(nullable = false)
    private Integer stock = 0;

    @Column(length = 255)
    private String imagenUrl;

    @Column(nullable = false)
    private boolean activo = true;
}
