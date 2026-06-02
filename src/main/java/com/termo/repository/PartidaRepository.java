package com.termo.repository;

import com.termo.model.Partida;
import com.termo.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.*;

/**
 * Repositório para gerenciar partidas.
 * Usa ArrayList e Stack para demonstrar diferentes estruturas.
 */
@Repository
public class PartidaRepository {

    // Lista de todas as partidas
    private static final List<Partida> partidas = new ArrayList<>();

    // 🔴 STACK (Pilha) - Histórico das últimas partidas (LIFO)
    private static final Stack<Partida> historicoRecente = new Stack<>();

    private static final int MAX_HISTORICO = 10;
    private static Long proximoId = 1L;

    /**
     * Salva uma nova partida.
     */
    public Partida salvar(Partida partida) {
        partida.setId(proximoId++);
        partidas.add(partida);

        // 🔴 STACK - Operação PUSH
        historicoRecente.push(partida);

        if (historicoRecente.size() > MAX_HISTORICO) {
            historicoRecente.remove(0);
        }

        return partida;
    }

    /**
     * 🔴 MÉTODO ESSENCIAL - Busca partida por ID
     * Este método é usado por JogoService linha 70
     */
    public Optional<Partida> buscarPorId(Long id) {
        for (Partida partida : partidas) {
            if (partida.getId().equals(id)) {
                return Optional.of(partida);
            }
        }
        return Optional.empty();
    }

    /**
     * 🔴 MÉTODO ESSENCIAL - Atualiza partida
     * Este método é usado por JogoService linha 110
     */
    public Partida atualizar(Long id, Partida partidaAtualizada) {
        for (int i = 0; i < partidas.size(); i++) {
            if (partidas.get(i).getId().equals(id)) {
                partidaAtualizada.setId(id);
                partidas.set(i, partidaAtualizada);
                return partidaAtualizada;
            }
        }
        throw new IllegalArgumentException("Partida não encontrada com ID: " + id);
    }

    /**
     * 🔴 MÉTODO ESSENCIAL - Busca última partida do usuário
     * Este método é usado por JogoService linha 200
     */
    public Optional<Partida> buscarUltimaPartidaDoUsuario(Long usuarioId) {
        Partida ultimaPartida = null;

        for (Partida partida : partidas) {
            if (partida.getUsuario().getId().equals(usuarioId)) {
                if (ultimaPartida == null || partida.getId() > ultimaPartida.getId()) {
                    ultimaPartida = partida;
                }
            }
        }

        return Optional.ofNullable(ultimaPartida);
    }

    /**
     * Lista todas as partidas.
     */
    public List<Partida> listarTodas() {
        return new ArrayList<>(partidas);
    }

    /**
     * Busca partidas de um usuário específico.
     */
    public List<Partida> buscarPorUsuario(Usuario usuario) {
        List<Partida> partidasUsuario = new ArrayList<>();

        for (Partida partida : partidas) {
            if (partida.getUsuario().getId().equals(usuario.getId())) {
                partidasUsuario.add(partida);
            }
        }

        return partidasUsuario;
    }

    /**
     * 🔴 STACK - Retorna última partida do histórico.
     */
    public Optional<Partida> getUltimaPartida() {
        if (historicoRecente.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(historicoRecente.peek());
    }

    /**
     * 🔴 STACK - Retorna histórico completo.
     */
    public List<Partida> getHistoricoRecente() {
        return new ArrayList<>(historicoRecente);
    }

    /**
     * Remove uma partida.
     */
    public boolean deletar(Long id) {
        return partidas.removeIf(partida -> partida.getId().equals(id));
    }

    /**
     * Retorna número total de partidas.
     */
    public int count() {
        return partidas.size();
    }

    /**
     * Busca partidas por tema.
     */
    public List<Partida> buscarPorTema(String nomeTema) {
        List<Partida> partidasTema = new ArrayList<>();

        for (Partida partida : partidas) {
            if (partida.getTema().getNome().equalsIgnoreCase(nomeTema)) {
                partidasTema.add(partida);
            }
        }

        return partidasTema;
    }

    /**
     * Busca partidas vencidas.
     */
    public List<Partida> buscarPartidasVencidas() {
        List<Partida> vencidas = new ArrayList<>();

        for (Partida partida : partidas) {
            if (partida.isVenceu()) {
                vencidas.add(partida);
            }
        }

        return vencidas;
    }

    /**
     * Busca partidas perdidas.
     */
    public List<Partida> buscarPartidasPerdidas() {
        List<Partida> perdidas = new ArrayList<>();

        for (Partida partida : partidas) {
            if (partida.isTerminada() && !partida.isVenceu()) {
                perdidas.add(partida);
            }
        }

        return perdidas;
    }

    /**
     * Limpa todas as partidas.
     */
    public void limparTodas() {
        partidas.clear();
        historicoRecente.clear();
        proximoId = 1L;
    }

    /**
     * Retorna estatísticas.
     */
    public Map<String, Integer> getEstatisticas() {
        Map<String, Integer> stats = new HashMap<>();

        int vitorias = 0;
        int derrotas = 0;
        int emAndamento = 0;

        for (Partida partida : partidas) {
            if (partida.isVenceu()) {
                vitorias++;
            } else if (partida.isTerminada()) {
                derrotas++;
            } else {
                emAndamento++;
            }
        }

        stats.put("total", partidas.size());
        stats.put("vitorias", vitorias);
        stats.put("derrotas", derrotas);
        stats.put("emAndamento", emAndamento);

        return stats;
    }
}