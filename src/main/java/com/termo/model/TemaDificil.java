package com.termo.model;

import java.util.List;

/**
 * Tema com dificuldade DIFÍCIL.
 * Demonstra HERANÇA (extends Tema) e POLIMORFISMO (sobrescreve calcularPontos).
 */
public class TemaDificil extends Tema {

    public TemaDificil(String nome, List<String> palavras) {
        super(nome, palavras, "DIFÍCIL");
    }

    /**
     * Calcula pontos para tema difícil.
     * POLIMORFISMO: implementação específica para temas difíceis.
     * Pontuação mais alta pois a dificuldade é maior.
     */
    @Override
    public int calcularPontos(int tentativas) {
        // Pontuação base: 20 pontos
        // Desconta 2 pontos por tentativa
        int pontos = 20 - (tentativas * 2);
        return Math.max(pontos, 2); // Mínimo de 2 pontos
    }
}