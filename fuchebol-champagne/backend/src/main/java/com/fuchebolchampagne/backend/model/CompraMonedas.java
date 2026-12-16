package com.fuchebolchampagne.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "compra_monedas")
@Getter
@Setter
public class CompraMonedas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compra")
    private Long idCompra;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    // Paquete de la tabla de equivalencias que se ha comprado
    @ManyToOne
    @JoinColumn(name = "id_paquete", nullable = false)
    private PaqueteMonedas paquete;

    // Monedas recibidas (monedas + monedasExtra del paquete) y precio pagado,
    // copiados en el momento de la compra por si el paquete cambia después
    @Column(nullable = false)
    private Integer cantidadMonedas;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal importeEuros;

    @Column(nullable = false)
    private LocalDateTime fecha;

}
