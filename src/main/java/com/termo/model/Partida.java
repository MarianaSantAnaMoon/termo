package com.termo.model;

import java.time.LocalDateTime;

/**
 * Classe que representa uma partida do jogo.
 * Demonstra uso da MATRIZ char[6][5] para armazenar as tentativas.
 */
public class Partida {
    private Long id;
    private Usuario usuario;
    private Tema tema;
    private String palavraSecreta;
    private int tentativasUsadas;
    private boolean venceu;
    private LocalDateTime dataHora;

    // 🔴 ESTRUTURA DE DADOS: MATRIZ 6x5
    // Armazena as 6 tentativas de 5 letras cada
    private char[][] tabuleiro;

    // Matriz para armazenar os feedbacks (V=verde, A=amarelo, C=cinza)
    private char[][] feedback;

    private static final int MAX_TENTATIVAS = 6;
    private static final int TAMANHO_PALAVRA = 5;

    public Partida(Usuario usuario, Tema tema, String palavraSecreta) {
        this.usuario = usuario;
        this.tema = tema;
        this.palavraSecreta = palavraSecreta.toUpperCase();
        this.tentativasUsadas = 0;
        this.venceu = false;
        this.dataHora = LocalDateTime.now();

        // 🔴 INICIALIZAÇÃO DA MATRIZ - Estrutura de Dados Principal do Jogo
        this.tabuleiro = new char[MAX_TENTATIVAS][TAMANHO_PALAVRA];
        this.feedback = new char[MAX_TENTATIVAS][TAMANHO_PALAVRA];

        // Preenche matriz com espaços vazios
        inicializarMatrizes();
    }

    /**
     * 🔴 MANIPULAÇÃO DA MATRIZ - Inicialização
     * Preenche a matriz com caracteres vazios.
     */
    private void inicializarMatrizes() {
        for (int i = 0; i < MAX_TENTATIVAS; i++) {
            for (int j = 0; j < TAMANHO_PALAVRA; j++) {
                tabuleiro[i][j] = ' ';
                feedback[i][j] = ' ';
            }
        }
    }

    /**
     * 🔴 MANIPULAÇÃO DA MATRIZ - Adicionar tentativa
     * Insere uma nova palavra tentada na matriz de tabuleiro.
     * @param palavra Palavra tentada pelo usuário
     */
    public void adicionarTentativa(String palavra) {
        if (tentativasUsadas < MAX_TENTATIVAS) {
            palavra = palavra.toUpperCase();

            // Armazena a palavra na linha correspondente da matriz
            for (int j = 0; j < TAMANHO_PALAVRA; j++) {
                tabuleiro[tentativasUsadas][j] = palavra.charAt(j);
            }

            tentativasUsadas++;
        }
    }

    /**
     * 🔴 MANIPULAÇÃO DA MATRIZ - Armazenar feedback
     * Guarda o resultado da validação na matriz de feedback.
     * @param resultadoFeedback Array com os feedbacks de cada letra
     */
    public void armazenarFeedback(char[] resultadoFeedback) {
        int linha = tentativasUsadas - 1;
        for (int j = 0; j < TAMANHO_PALAVRA; j++) {
            feedback[linha][j] = resultadoFeedback[j];
        }
    }

    // Getters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Tema getTema() {
        return tema;
    }

    public String getPalavraSecreta() {
        return palavraSecreta;
    }

    public int getTentativasUsadas() {
        return tentativasUsadas;
    }

    public boolean isVenceu() {
        return venceu;
    }

    public void setVenceu(boolean venceu) {
        this.venceu = venceu;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    /**
     * 🔴 ACESSO À MATRIZ - Retorna o tabuleiro completo
     */
    public char[][] getTabuleiro() {
        return tabuleiro;
    }

    /**
     * 🔴 ACESSO À MATRIZ - Retorna os feedbacks
     */
    public char[][] getFeedback() {
        return feedback;
    }

    /**
     * 🔴 LEITURA DA MATRIZ - Obtém uma tentativa específica
     * @param indice Índice da tentativa (0 a 5)
     * @return String com a palavra tentada
     */
    public String getTentativa(int indice) {
        if (indice >= 0 && indice < tentativasUsadas) {
            return new String(tabuleiro[indice]);
        }
        return "";
    }

    /**
     * Verifica se ainda há tentativas disponíveis.
     */
    public boolean temTentativasDisponiveis() {
        return tentativasUsadas < MAX_TENTATIVAS;
    }

    /**
     * Verifica se o jogo terminou.
     */
    public boolean isTerminada() {
        return venceu || tentativasUsadas >= MAX_TENTATIVAS;
    }

    @Override
    public String toString() {
        return "Partida{" +
                "usuario=" + usuario.getNome() +
                ", tema=" + tema.getNome() +
                ", tentativasUsadas=" + tentativasUsadas +
                ", venceu=" + venceu +
                '}';
    }
}