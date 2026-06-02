package com.termo.service;

import com.termo.model.Usuario;
import com.termo.repository.UsuarioRepository;
import com.termo.util.AlgoritmosOrdenacao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service responsável por gerenciar o ranking de jogadores.
 * 🔴 Demonstra uso de ALGORITMO DE ORDENAÇÃO.
 */
@Service
public class RankingService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AlgoritmosOrdenacao algoritmos;

    /**
     * Obtém ranking ordenado por pontuação (maior para menor).
     * 🔴 ALGORITMO DE ORDENAÇÃO - Usa Bubble Sort otimizado.
     * 🔴 ARRAYLIST - Trabalha com a lista de usuários.
     *
     * @return Lista de usuários ordenada por pontuação
     */
    public List<Usuario> getRankingPorPontuacao() {
        // 🔴 ARRAYLIST - Obtém lista de usuários
        List<Usuario> usuarios = new ArrayList<>(usuarioRepository.listarTodos());

        // 🔴 ALGORITMO DE ORDENAÇÃO - Bubble Sort
        // Ordena do maior para o menor
        algoritmos.bubbleSortPorPontuacao(usuarios);

        return usuarios;
    }

    /**
     * Obtém ranking ordenado por taxa de vitórias.
     * 🔴 ALGORITMO DE ORDENAÇÃO - Usa Quick Sort.
     */
    public List<Usuario> getRankingPorTaxaVitorias() {
        List<Usuario> usuarios = new ArrayList<>(usuarioRepository.listarTodos());

        // 🔴 ALGORITMO DE ORDENAÇÃO - Quick Sort
        algoritmos.quickSortPorTaxaVitorias(usuarios, 0, usuarios.size() - 1);

        return usuarios;
    }

    /**
     * Obtém o top N jogadores por pontuação.
     *
     * @param limite Quantidade de jogadores a retornar
     * @return Lista com os top N jogadores
     */
    public List<Usuario> getTopJogadores(int limite) {
        List<Usuario> ranking = getRankingPorPontuacao();

        if (ranking.size() <= limite) {
            return ranking;
        }

        return ranking.subList(0, limite);
    }

    /**
     * Calcula a posição de um usuário no ranking.
     * 🔴 BUSCA SEQUENCIAL no ranking ordenado.
     *
     * @param usuarioId ID do usuário
     * @return Posição no ranking (1-based)
     */
    public int getPosicaoNoRanking(Long usuarioId) {
        List<Usuario> ranking = getRankingPorPontuacao();

        for (int i = 0; i < ranking.size(); i++) {
            if (ranking.get(i).getId().equals(usuarioId)) {
                return i + 1; // Posição 1-based (primeiro lugar = 1)
            }
        }

        return -1; // Não encontrado
    }

    /**
     * Obtém estatísticas gerais do jogo.
     */
    public EstatisticasGerais getEstatisticasGerais() {
        List<Usuario> usuarios = usuarioRepository.listarTodos();

        int totalPartidas = 0;
        int totalVitorias = 0;
        int pontuacaoTotal = 0;

        for (Usuario usuario : usuarios) {
            totalPartidas += usuario.getPartidasJogadas();
            totalVitorias += usuario.getVitorias();
            pontuacaoTotal += usuario.getPontuacaoTotal();
        }

        double taxaVitoriaGeral = totalPartidas > 0
                ? (double) totalVitorias / totalPartidas * 100
                : 0.0;

        return new EstatisticasGerais(
                usuarios.size(),
                totalPartidas,
                totalVitorias,
                taxaVitoriaGeral,
                pontuacaoTotal
        );
    }

    /**
     * Classe para retornar estatísticas gerais.
     */
    public static class EstatisticasGerais {
        private int totalJogadores;
        private int totalPartidas;
        private int totalVitorias;
        private double taxaVitoriaGeral;
        private int pontuacaoTotal;

        public EstatisticasGerais(int totalJogadores, int totalPartidas, int totalVitorias,
                                  double taxaVitoriaGeral, int pontuacaoTotal) {
            this.totalJogadores = totalJogadores;
            this.totalPartidas = totalPartidas;
            this.totalVitorias = totalVitorias;
            this.taxaVitoriaGeral = taxaVitoriaGeral;
            this.pontuacaoTotal = pontuacaoTotal;
        }

        // Getters
        public int getTotalJogadores() {
            return totalJogadores;
        }

        public int getTotalPartidas() {
            return totalPartidas;
        }

        public int getTotalVitorias() {
            return totalVitorias;
        }

        public double getTaxaVitoriaGeral() {
            return taxaVitoriaGeral;
        }

        public int getPontuacaoTotal() {
            return pontuacaoTotal;
        }
    }
}