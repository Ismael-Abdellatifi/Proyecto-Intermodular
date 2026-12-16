package com.fuchebolchampagne.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "estadistica_jugador",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_jugador", "id_partido"}))

@Getter
@Setter
public class EstadisticaJugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estadistica")
    private Long idEstadistica;

    @ManyToOne
    @JoinColumn(name = "id_jugador", nullable = false)
    private Jugador jugador;

    @ManyToOne
    @JoinColumn(name = "id_partido", nullable = false)
    private Partido partido;

    @Column(nullable = false)
    private Integer goles = 0;

    @Column(nullable = false)
    private Integer asistencias = 0;

    @Column(nullable = false)
    private Integer tarjetasAmarillas = 0;

    @Column(nullable = false)
    private Integer tarjetasRojas = 0;

    @Column(nullable = false)
    private Integer minutosJugados = 0;
}
