package com.fuchebolchampagne.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Planes de la suscripción Premium: lo que paga el usuario y lo que recibe.
 * Además de las monedas mensuales, un usuario Premium tiene el descuento
 * de cada producto (Producto.descuentoPremium) al comprar en euros.
 */
@Entity
@Table(name = "plan_suscripcion")
@Getter
@Setter
public class PlanSuscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plan")
    private Long idPlan;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    // Precio total del plan
    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal precioEuros;

    // Meses que dura la suscripción
    @Column(nullable = false)
    private Integer duracionMeses;

    // Monedas que recibe el usuario cada mes mientras la suscripción está activa.
    // Se suman a saldoMonedasCompradas porque se han pagado con dinero real
    @Column(nullable = false)
    private Integer monedasMensuales;

    @Column(nullable = false)
    private boolean activo = true;
}
