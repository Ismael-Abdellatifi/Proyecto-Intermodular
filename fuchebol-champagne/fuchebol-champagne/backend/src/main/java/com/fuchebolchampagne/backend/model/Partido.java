package com.fuchebolchampagne.backend.model;

import com.fuchebolchampagne.backend.model.enums.EstadoPartido;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "partido")
@Getter
@Setter
public class Partido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_partido")
    private Long idPartido;

    // Equipo que juega en casa
    @ManyToOne
    @JoinColumn(name = "id_local", nullable = false)
    private Equipo local;

    // Equipo que juega fuera
    @ManyToOne
    @JoinColumn(name = "id_visitante", nullable = false)
    private Equipo visitante;

    @Column(nullable = false)
    private Integer jornada;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    // NULL mientras el partido no se ha jugado
    private Integer golesLocal;

    private Integer golesVisitante;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPartido estado;
}
