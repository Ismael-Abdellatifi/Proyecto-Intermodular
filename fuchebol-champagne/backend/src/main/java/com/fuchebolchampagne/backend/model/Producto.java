package com.fuchebolchampagne.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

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

    // Precio en dinero real. El usuario Base paga este precio completo
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal precioEuros;

    // Porcentaje de descuento (0-100) sobre precioEuros para usuarios Premium
    @Column(nullable = false)
    private Integer descuentoPremium = 0;

    // Precio si se canjea con monedas (cualquier usuario)
    @Column(nullable = false)
    private Integer precioMonedas;

    @Column(nullable = false)
    private Integer stock = 0;

    @Column(length = 255)
    private String imagenUrl;

    @Column(nullable = false)
    private boolean activo = true;
}
