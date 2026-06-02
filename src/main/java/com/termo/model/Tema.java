package com.termo.model;

import java.util.List;

/**
 * Classe abstrata que representa um tema do jogo.
 * Demonstra HERANÇA e POLIMORFISMO.
 * Cada tema pode ter sua própria forma de calcular pontos.
 */
public abstract class Tema {
    protected String nome;
    protected List<String> palavras;
    protected String dificuldade;

    public Tema(String nome, List<String> palavras, String dificuldade) {
        this.nome = nome;
        this.palavras = palavras;
        this.dificuldade = dificuldade;
    }

    /**
     * Método abstrato que será implementado pelas classes filhas.
     * Demonstra POLIMORFISMO - cada tema calcula pontos de forma diferente.
     * @param tentativas Número de tentativas utilizadas
     * @return Pontuação calculada
     */
    public abstract int calcularPontos(int tentativas);

    // Getters
    public String getNome() {
        return nome;
    }

    public List<String> getPalavras() {
        return palavras;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    @Override
    public String toString() {
        return "Tema{" +
                "nome='" + nome + '\'' +
                ", dificuldade='" + dificuldade + '\'' +
                ", palavras=" + palavras.size() +
                '}';
    }
}