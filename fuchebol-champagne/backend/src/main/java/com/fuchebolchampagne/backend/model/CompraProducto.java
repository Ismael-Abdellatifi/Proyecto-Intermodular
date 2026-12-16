package com.fuchebolchampagne.backend.model;

import com.fuchebolchampagne.backend.model.enums.EstadoPedido;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Compra de un producto pagando con dinero real.
 * (Los productos conseguidos con monedas se guardan en Canje.)
 * Los precios se copian en el momento de la compra para que el historial
 * no cambie si después se modifica el precio del producto.
 */
@Entity
@Table(name = "compra_producto")
@Getter
@Setter
public class CompraProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compra_producto")
    private Long idCompraProducto;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private Integer cantidad;

    // Precio del producto en euros en el momento de la compra
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal precioUnitario;

    // Descuento aplicado (0 para usuarios Base, descuentoPremium para Premium)
    @Column(nullable = false)
    private Integer descuentoAplicado = 0;

    // Total pagado: precioUnitario x cantidad, menos el descuento
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal importeTotal;

    @Column(nullable = false, length = 255)
    private String direccionEnvio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPedido estado;
}
