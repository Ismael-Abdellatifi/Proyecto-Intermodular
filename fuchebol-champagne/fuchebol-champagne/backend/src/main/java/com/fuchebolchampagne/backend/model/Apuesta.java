package com.fuchebolchampagne.backend.model;

import com.fuchebolchampagne.backend.model.enums.EstadoApuesta;
import com.fuchebolchampagne.backend.model.enums.Pronostico;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "apuesta")
@Getter
@Setter
public class Apuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_apuesta")
    private Long idApuesta;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_partido", nullable = false)
    private Partido partido;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Pronostico pronostico;

    @Column(nullable = false)
    private Integer monedasApostadas;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal cuota;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoApuesta estado;

    // NULL hasta que se liquida la apuesta
    private Integer monedasGanadas;

    private LocalDateTime fechaLiquidacion;
}
