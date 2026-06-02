package com.termo.model;

import java.util.List;

/**
 * Tema com dificuldade FÁCIL.
 * Demonstra HERANÇA (extends Tema) e POLIMORFISMO (sobrescreve calcularPontos).
 */
public class TemaFacil extends Tema {

    public TemaFacil(String nome, List<String> palavras) {
        super(nome, palavras, "FÁCIL");
    }

    /**
     * Calcula pontos para tema fácil.
     * POLIMORFISMO: implementação específica para temas fáceis.
     * Pontuação mais baixa pois a dificuldade é menor.
     */
    @Override
    public int calcularPontos(int tentativas) {
        // Pontuação base: 10 pontos
        // Desconta 1 ponto por tentativa
        int pontos = 10 - tentativas;
        return Math.max(pontos, 1); // Mínimo de 1 ponto
    }
}