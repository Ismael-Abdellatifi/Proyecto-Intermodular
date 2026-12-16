package com.fuchebolchampagne.backend.model;

import com.fuchebolchampagne.backend.model.enums.Rol;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
@Getter
@Setter
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(nullable = false, unique = true, length = 50)
    private String nombreUsuario;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private boolean emailVerificado = false;

    // Se guarda la contraseña cifrada (hash), nunca en texto plano
    @Column(nullable = false, length = 255)
    private String contrasena;

    @Column(nullable = false)
    private LocalDateTime fechaRegistro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Rol rol;

    @Column(nullable = false)
    private Integer saldoMonedas = 0;

    // Equipo favorito (opcional)
    @ManyToOne
    @JoinColumn(name = "id_equipo_fav")
    private Equipo equipoFavorito;

}
