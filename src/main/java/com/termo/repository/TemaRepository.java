package com.termo.repository;

import com.termo.model.Tema;
import com.termo.model.TemaFacil;
import com.termo.model.TemaDificil;
import org.springframework.stereotype.Repository;

import java.util.*;

/**
 * Repositório para gerenciar temas e palavras.
 * 🔴 ESTRUTURA DE DADOS: HashMap<String, List<String>>
 * Demonstra uso de HashMap para busca eficiente de palavras por tema.
 */
@Repository
public class TemaRepository {

    // 🔴 HASHMAP - Estrutura de Dados para Dicionário de Palavras
    // Chave: Nome do tema | Valor: Lista de palavras do tema
    // Vantagem: Busca O(1) para obter palavras de um tema específico
    private static final HashMap<String, List<String>> dicionario = new HashMap<>();

    // Lista de objetos Tema (usando POLIMORFISMO)
    private static final List<Tema> temas = new ArrayList<>();

    /**
     * 🔴 HASHMAP - Inicialização com dados
     * Método estático executado uma vez ao carregar a classe.
     */
    static {
        inicializarDicionario();
        inicializarTemas();
    }

    /**
     * 🔴 HASHMAP - Operação PUT (Inserção)
     * Popula o HashMap com as categorias e suas palavras.
     */
    private static void inicializarDicionario() {
        // Tema: Comidas (FÁCIL)
        List<String> comidas = Arrays.asList("ARROZ", "PUDIM", "PASTA", "TACOS", "SUSHI");
        dicionario.put("Comidas", comidas); // Insere no HashMap

        // Tema: Países (DIFÍCIL)
        List<String> paises = Arrays.asList("CHILE", "JAPAO", "SUICA", "INDIA", "EGITO");
        dicionario.put("Países", paises);

        // Tema: Objetos (FÁCIL)
        List<String> objetos = Arrays.asList("CHAVE", "LIVRO", "MESA", "PORTA", "PRATO");
        dicionario.put("Objetos", objetos);

        // Tema: Verbos (DIFÍCIL)
        List<String> verbos = Arrays.asList("ANDAR", "COMER", "FALAR", "PODER", "SABER");
        dicionario.put("Verbos", verbos);
    }

    /**
     * Inicializa os objetos Tema com POLIMORFISMO.
     * TemaFacil e TemaDificil são tratados como Tema.
     */
    private static void inicializarTemas() {
        // Usando POLIMORFISMO - referência do tipo Tema para objetos de subclasses
        temas.add(new TemaFacil("Comidas", dicionario.get("Comidas")));
        temas.add(new TemaDificil("Países", dicionario.get("Países")));
        temas.add(new TemaFacil("Objetos", dicionario.get("Objetos")));
        temas.add(new TemaDificil("Verbos", dicionario.get("Verbos")));
    }

    /**
     * 🔴 HASHMAP - Operação GET (Busca)
     * Recupera a lista de palavras de um tema específico.
     * Complexidade: O(1) - acesso direto pela chave
     */
    public List<String> getPalavrasPorTema(String nomeTema) {
        List<String> palavras = dicionario.get(nomeTema); // Busca O(1) no HashMap

        if (palavras == null) {
            return new ArrayList<>(); // Retorna lista vazia se não encontrar
        }

        return new ArrayList<>(palavras); // Retorna cópia para segurança
    }

    /**
     * 🔴 HASHMAP - Operação KEYSET (Listar chaves)
     * Retorna todos os nomes de temas disponíveis.
     */
    public Set<String> getTodosNomesTemas() {
        return dicionario.keySet(); // Retorna Set com todas as chaves do HashMap
    }

    /**
     * 🔴 HASHMAP - Operação VALUES (Listar valores)
     * Retorna todas as listas de palavras.
     */
    public Collection<List<String>> getTodasPalavras() {
        return dicionario.values(); // Retorna Collection com todos os valores
    }

    /**
     * 🔴 HASHMAP - Operação CONTAINSKEY (Verificar existência)
     * Verifica se um tema existe no dicionário.
     */
    public boolean temaExiste(String nomeTema) {
        return dicionario.containsKey(nomeTema); // Verificação O(1)
    }

    /**
     * Retorna todos os objetos Tema.
     * Demonstra POLIMORFISMO - lista contém TemaFacil e TemaDificil.
     */
    public List<Tema> getTodosOsTemas() {
        return new ArrayList<>(temas);
    }

    /**
     * Busca um objeto Tema pelo nome.
     * Retorna um Optional para tratamento seguro de ausência.
     */
    public Optional<Tema> buscarTemaPorNome(String nome) {
        for (Tema tema : temas) {
            if (tema.getNome().equalsIgnoreCase(nome)) {
                return Optional.of(tema);
            }
        }
        return Optional.empty();
    }

    /**
     * 🔴 HASHMAP - Sorteia uma palavra aleatória de um tema
     * Combina busca no HashMap com seleção aleatória.
     */
    public String sortearPalavra(String nomeTema) {
        List<String> palavras = dicionario.get(nomeTema);

        if (palavras == null || palavras.isEmpty()) {
            throw new IllegalArgumentException("Tema não encontrado ou vazio: " + nomeTema);
        }

        Random random = new Random();
        int indice = random.nextInt(palavras.size());
        return palavras.get(indice);
    }

    /**
     * 🔴 HASHMAP - Retorna o número total de temas
     */
    public int getQuantidadeTemas() {
        return dicionario.size(); // Método size() do HashMap
    }

    /**
     * 🔴 HASHMAP - Retorna total de palavras em um tema
     */
    public int getQuantidadePalavras(String nomeTema) {
        List<String> palavras = dicionario.get(nomeTema);
        return palavras != null ? palavras.size() : 0;
    }
}