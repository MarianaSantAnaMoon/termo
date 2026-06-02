package com.termo.model;

/**
 * Classe que representa um usuário do sistema.
 * Demonstra ENCAPSULAMENTO com atributos privados e métodos públicos.
 */
public class Usuario {
    private Long id;
    private String nome;
    private int pontuacaoTotal;
    private int partidasJogadas;
    private int vitorias;

    // Construtor padrão
    public Usuario() {
        this.pontuacaoTotal = 0;
        this.partidasJogadas = 0;
        this.vitorias = 0;
    }

    // Construtor com parâmetros
    public Usuario(Long id, String nome) {
        this.id = id;
        this.nome = nome;
        this.pontuacaoTotal = 0;
        this.partidasJogadas = 0;
        this.vitorias = 0;
    }

    // Getters e Setters (ENCAPSULAMENTO)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontuacaoTotal() {
        return pontuacaoTotal;
    }

    public void setPontuacaoTotal(int pontuacaoTotal) {
        this.pontuacaoTotal = pontuacaoTotal;
    }

    public int getPartidasJogadas() {
        return partidasJogadas;
    }

    public void setPartidasJogadas(int partidasJogadas) {
        this.partidasJogadas = partidasJogadas;
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    /**
     * Adiciona pontos ao usuário após uma partida.
     * @param pontos Pontos conquistados na partida
     */
    public void adicionarPontos(int pontos) {
        this.pontuacaoTotal += pontos;
        this.partidasJogadas++;
    }

    /**
     * Registra uma vitória do usuário.
     */
    public void registrarVitoria() {
        this.vitorias++;
    }

    /**
     * Calcula a taxa de vitórias do usuário.
     * @return Percentual de vitórias
     */
    public double getTaxaVitorias() {
        if (partidasJogadas == 0) {
            return 0.0;
        }
        return (double) vitorias / partidasJogadas * 100;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", pontuacaoTotal=" + pontuacaoTotal +
                ", partidasJogadas=" + partidasJogadas +
                ", vitorias=" + vitorias +
                '}';
    }
}