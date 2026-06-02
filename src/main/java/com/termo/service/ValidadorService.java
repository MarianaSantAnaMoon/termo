package com.termo.service;

import com.termo.repository.TemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Service responsável por validações e buscas.
 * 🔴 Demonstra uso de ALGORITMO DE BUSCA BINÁRIA.
 */
@Service
public class ValidadorService {

    @Autowired
    private TemaRepository temaRepository;

    /**
     * Valida se a palavra tem o formato correto (5 letras).
     */
    public void validarFormatoPalavra(String palavra) {
        if (palavra == null || palavra.trim().isEmpty()) {
            throw new IllegalArgumentException("Palavra não pode ser vazia!");
        }

        if (palavra.trim().length() != 5) {
            throw new IllegalArgumentException("A palavra deve ter exatamente 5 letras!");
        }

        // Valida se contém apenas letras
        if (!palavra.matches("[a-zA-ZÀ-ÿ]+")) {
            throw new IllegalArgumentException("A palavra deve conter apenas letras!");
        }
    }

    /**
     * Verifica se uma palavra existe no dicionário de um tema específico.
     * 🔴 BUSCA LINEAR - Percorre a lista de palavras do tema.
     * 🔴 HASHMAP - Usa o HashMap para obter rapidamente as palavras do tema.
     *
     * @param palavra Palavra a verificar
     * @param nomeTema Nome do tema
     * @return true se a palavra existir no tema
     */
    public boolean palavraExisteNoTema(String palavra, String nomeTema) {
        // 🔴 HASHMAP - Busca O(1) para obter palavras do tema
        List<String> palavrasTema = temaRepository.getPalavrasPorTema(nomeTema);

        palavra = palavra.toUpperCase().trim();

        // 🔴 BUSCA LINEAR - O(n)
        for (String p : palavrasTema) {
            if (p.equals(palavra)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Verifica se palavra existe em QUALQUER tema do dicionário.
     * 🔴 BUSCA BINÁRIA - Demonstra algoritmo de busca eficiente.
     * Complexidade: O(log n) após ordenação.
     *
     * @param palavra Palavra a verificar
     * @return true se existir em algum tema
     */
    public boolean palavraExisteNoDicionario(String palavra) {
        // Coleta todas as palavras de todos os temas
        List<String> todasPalavras = new ArrayList<>();

        for (String nomeTema : temaRepository.getTodosNomesTemas()) {
            todasPalavras.addAll(temaRepository.getPalavrasPorTema(nomeTema));
        }

        // 🔴 ALGORITMO DE ORDENAÇÃO - Necessário para busca binária
        Collections.sort(todasPalavras);

        // 🔴 BUSCA BINÁRIA - O(log n)
        return buscaBinaria(todasPalavras, palavra.toUpperCase().trim());
    }

    /**
     * 🔴 ALGORITMO DE BUSCA BINÁRIA.
     * Busca eficiente em lista ordenada.
     * Complexidade: O(log n)
     *
     * @param lista Lista ordenada de palavras
     * @param palavra Palavra a buscar
     * @return true se encontrar a palavra
     */
    private boolean buscaBinaria(List<String> lista, String palavra) {
        int inicio = 0;
        int fim = lista.size() - 1;

        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;
            String palavraMeio = lista.get(meio);

            int comparacao = palavra.compareTo(palavraMeio);

            if (comparacao == 0) {
                // Encontrou!
                return true;
            } else if (comparacao < 0) {
                // Palavra está na metade esquerda
                fim = meio - 1;
            } else {
                // Palavra está na metade direita
                inicio = meio + 1;
            }
        }

        // Não encontrou
        return false;
    }

    /**
     * 🔴 BUSCA BINÁRIA RECURSIVA - Versão alternativa usando recursão.
     * Demonstra RECURSIVIDADE (requisito adicional).
     *
     * @param lista Lista ordenada
     * @param palavra Palavra a buscar
     * @param inicio Índice inicial
     * @param fim Índice final
     * @return true se encontrar
     */
    public boolean buscaBinariaRecursiva(List<String> lista, String palavra, int inicio, int fim) {
        // Caso base: não encontrou
        if (inicio > fim) {
            return false;
        }

        int meio = inicio + (fim - inicio) / 2;
        String palavraMeio = lista.get(meio);

        int comparacao = palavra.compareTo(palavraMeio);

        if (comparacao == 0) {
            // Caso base: encontrou!
            return true;
        } else if (comparacao < 0) {
            // Chamada recursiva: busca na metade esquerda
            return buscaBinariaRecursiva(lista, palavra, inicio, meio - 1);
        } else {
            // Chamada recursiva: busca na metade direita
            return buscaBinariaRecursiva(lista, palavra, meio + 1, fim);
        }
    }

    /**
     * Valida se um tema existe.
     */
    public void validarTema(String nomeTema) {
        if (!temaRepository.temaExiste(nomeTema)) {
            throw new IllegalArgumentException("Tema não encontrado: " + nomeTema);
        }
    }

    /**
     * Valida entrada do usuário (sanitização).
     */
    public String sanitizarEntrada(String entrada) {
        if (entrada == null) {
            return "";
        }

        // Remove espaços extras e converte para uppercase
        return entrada.trim().toUpperCase();
    }
}