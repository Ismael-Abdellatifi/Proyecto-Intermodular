package com.fuchebolchampagne.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Tabla de equivalencias entre dinero real y monedas.
 * Cada fila es un paquete que se puede comprar: cuanto mayor es el paquete,
 * más monedas extra regala, así que cada moneda sale más barata.
 */
@Entity
@Table(name = "paquete_monedas")
@Getter
@Setter
public class PaqueteMonedas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paquete")
    private Long idPaquete;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    // Lo que paga el usuario
    @Column(nullable = false, unique = true, precision = 8, scale = 2)
    private BigDecimal precioEuros;

    // Monedas base que corresponden al precio
    @Column(nullable = false)
    private Integer monedas;

    // Monedas de regalo por comprar un paquete grande
    @Column(nullable = false)
    private Integer monedasExtra = 0;

    // Permite retirar un paquete de la tienda sin borrar las compras antiguas
    @Column(nullable = false)
    private boolean activo = true;
}
