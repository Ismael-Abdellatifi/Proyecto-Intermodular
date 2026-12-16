package com.fuchebolchampagne.backend.model.enums;

public enum Pronostico {
    LOCAL("1"),
    EMPATE("X"),
    VISITANTE("2");

    private final String simbolo;

    Pronostico(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }
}
