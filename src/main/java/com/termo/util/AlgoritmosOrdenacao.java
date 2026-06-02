package com.termo.util;

import com.termo.model.Usuario;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Classe utilitária com algoritmos de ordenação.
 * 🔴 Demonstra ALGORITMOS DE ORDENAÇÃO (requisito obrigatório).
 */
@Component
public class AlgoritmosOrdenacao {

    /**
     * 🔴 BUBBLE SORT - Algoritmo de Ordenação
     * Ordena usuários por pontuação (decrescente - maior primeiro).
     * Complexidade: O(n²) no pior caso, O(n) no melhor caso.
     *
     * @param usuarios Lista de usuários a ser ordenada
     */
    public void bubbleSortPorPontuacao(List<Usuario> usuarios) {
        int n = usuarios.size();
        boolean trocou;

        // Loop externo: percorre toda a lista
        for (int i = 0; i < n - 1; i++) {
            trocou = false;

            // Loop interno: compara elementos adjacentes
            for (int j = 0; j < n - i - 1; j++) {
                // Ordena do MAIOR para o MENOR (decrescente)
                if (usuarios.get(j).getPontuacaoTotal() < usuarios.get(j + 1).getPontuacaoTotal()) {
                    // Troca os elementos
                    Usuario temp = usuarios.get(j);
                    usuarios.set(j, usuarios.get(j + 1));
                    usuarios.set(j + 1, temp);
                    trocou = true;
                }
            }

            // Se não houve troca, a lista já está ordenada (otimização)
            if (!trocou) {
                break;
            }
        }
    }

    /**
     * 🔴 QUICK SORT - Algoritmo de Ordenação Recursivo
     * Ordena usuários por taxa de vitórias (decrescente).
     * Complexidade: O(n log n) em média, O(n²) no pior caso.
     * Demonstra também RECURSIVIDADE.
     *
     * @param usuarios Lista de usuários
     * @param inicio Índice inicial
     * @param fim Índice final
     */
    public void quickSortPorTaxaVitorias(List<Usuario> usuarios, int inicio, int fim) {
        if (inicio < fim) {
            // Encontra o índice de partição
            int indicePivo = particionar(usuarios, inicio, fim);

            // 🔴 RECURSÃO - Ordena as duas metades
            quickSortPorTaxaVitorias(usuarios, inicio, indicePivo - 1);  // Metade esquerda
            quickSortPorTaxaVitorias(usuarios, indicePivo + 1, fim);     // Metade direita
        }
    }

    /**
     * Método auxiliar do Quick Sort - particiona a lista.
     * Coloca o pivô na posição correta.
     */
    private int particionar(List<Usuario> usuarios, int inicio, int fim) {
        // Escolhe o último elemento como pivô
        double pivo = usuarios.get(fim).getTaxaVitorias();
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            // Ordena do MAIOR para o MENOR (decrescente)
            if (usuarios.get(j).getTaxaVitorias() >= pivo) {
                i++;
                // Troca elementos
                Usuario temp = usuarios.get(i);
                usuarios.set(i, usuarios.get(j));
                usuarios.set(j, temp);
            }
        }

        // Coloca o pivô na posição correta
        Usuario temp = usuarios.get(i + 1);
        usuarios.set(i + 1, usuarios.get(fim));
        usuarios.set(fim, temp);

        return i + 1;
    }

    /**
     * 🔴 INSERTION SORT - Algoritmo adicional de ordenação
     * Ordena usuários por nome (alfabeticamente).
     * Complexidade: O(n²) no pior caso, O(n) para listas quase ordenadas.
     *
     * @param usuarios Lista de usuários
     */
    public void insertionSortPorNome(List<Usuario> usuarios) {
        int n = usuarios.size();

        for (int i = 1; i < n; i++) {
            Usuario chave = usuarios.get(i);
            int j = i - 1;

            // Move elementos maiores que a chave uma posição à frente
            while (j >= 0 && usuarios.get(j).getNome().compareToIgnoreCase(chave.getNome()) > 0) {
                usuarios.set(j + 1, usuarios.get(j));
                j--;
            }

            usuarios.set(j + 1, chave);
        }
    }

    /**
     * 🔴 SELECTION SORT - Algoritmo de ordenação simples
     * Ordena usuários por número de partidas jogadas (decrescente).
     * Complexidade: O(n²)
     *
     * @param usuarios Lista de usuários
     */
    public void selectionSortPorPartidas(List<Usuario> usuarios) {
        int n = usuarios.size();

        for (int i = 0; i < n - 1; i++) {
            // Encontra o índice do elemento com mais partidas
            int indiceMax = i;

            for (int j = i + 1; j < n; j++) {
                if (usuarios.get(j).getPartidasJogadas() > usuarios.get(indiceMax).getPartidasJogadas()) {
                    indiceMax = j;
                }
            }

            // Troca o elemento atual com o máximo encontrado
            if (indiceMax != i) {
                Usuario temp = usuarios.get(i);
                usuarios.set(i, usuarios.get(indiceMax));
                usuarios.set(indiceMax, temp);
            }
        }
    }
}