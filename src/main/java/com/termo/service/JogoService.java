package com.termo.service;

import com.termo.model.Partida;
import com.termo.model.Tema;
import com.termo.model.Usuario;
import com.termo.repository.PartidaRepository;
import com.termo.repository.TemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Service responsável pela lógica principal do jogo.
 * Gerencia partidas e validação de palavras.
 */
@Service
public class JogoService {

    @Autowired
    private PartidaRepository partidaRepository;

    @Autowired
    private TemaRepository temaRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ValidadorService validadorService;

    /**
     * Inicia uma nova partida para um usuário.
     * 🔴 Cria MATRIZ 6x5 internamente no objeto Partida.
     * 🔴 Usa HASHMAP para sortear palavra do tema escolhido.
     *
     * @param usuarioId ID do usuário
     * @param nomeTema Nome do tema escolhido
     * @return Partida criada
     */
    public Partida iniciarNovaPartida(Long usuarioId, String nomeTema) {
        // Valida usuário
        Usuario usuario = usuarioService.validarUsuarioParaJogar(usuarioId);

        // 🔴 HASHMAP - Busca o tema e suas palavras
        Tema tema = temaRepository.buscarTemaPorNome(nomeTema)
                .orElseThrow(() -> new IllegalArgumentException("Tema não encontrado: " + nomeTema));

        // 🔴 HASHMAP - Sorteia palavra aleatória do tema
        String palavraSecreta = temaRepository.sortearPalavra(nomeTema);

        // Cria nova partida (inicializa MATRIZ 6x5 internamente)
        Partida partida = new Partida(usuario, tema, palavraSecreta);

        // Salva a partida
        return partidaRepository.salvar(partida);
    }

    /**
     * Processa uma tentativa do jogador.
     * 🔴 MATRIZ - Armazena a palavra tentada no tabuleiro.
     * 🔴 MATRIZ - Armazena o feedback (V/A/C) correspondente.
     *
     * @param partidaId ID da partida
     * @param palavraTentada Palavra digitada pelo jogador
     * @return Resultado da jogada (feedback de cada letra)
     */
    public ResultadoJogada processarTentativa(Long partidaId, String palavraTentada) {
        // Busca a partida atual
        Partida partida = partidaRepository.buscarPorId(partidaId)
                .orElseThrow(() -> new IllegalArgumentException("Partida não encontrada!"));

        // Validações
        if (partida.isTerminada()) {
            throw new IllegalStateException("Partida já foi finalizada!");
        }

        if (!partida.temTentativasDisponiveis()) {
            throw new IllegalStateException("Não há mais tentativas disponíveis!");
        }

        // Valida formato da palavra (5 letras)
        validadorService.validarFormatoPalavra(palavraTentada);

        // Normaliza palavra (uppercase e trim)
        palavraTentada = palavraTentada.toUpperCase().trim();

        // 🔴 MATRIZ - Adiciona tentativa ao tabuleiro
        partida.adicionarTentativa(palavraTentada);

        // Compara com a palavra secreta e gera feedback
        char[] feedback = compararPalavras(palavraTentada, partida.getPalavraSecreta());

        // 🔴 MATRIZ - Armazena feedback
        partida.armazenarFeedback(feedback);

        // Verifica se acertou
        boolean venceu = verificarVitoria(feedback);
        partida.setVenceu(venceu);

        // Se venceu ou acabaram as tentativas, finaliza a partida
        if (venceu || !partida.temTentativasDisponiveis()) {
            finalizarPartida(partida);
        }

        // Atualiza partida no repository
        partidaRepository.atualizar(partidaId, partida);

        return new ResultadoJogada(feedback, venceu, partida.isTerminada());
    }

    /**
     * Compara a palavra tentada com a palavra secreta.
     * Algoritmo de validação letra por letra.
     *
     * @param tentativa Palavra tentada
     * @param secreta Palavra secreta
     * @return Array de chars com feedback:
     *         'V' = Verde (posição correta)
     *         'A' = Amarelo (letra existe, posição errada)
     *         'C' = Cinza (letra não existe)
     */
    private char[] compararPalavras(String tentativa, String secreta) {
        char[] feedback = new char[5];
        boolean[] letraUsada = new boolean[5]; // Controla letras já marcadas

        // Primeira passada: marca letras corretas (VERDE)
        for (int i = 0; i < 5; i++) {
            if (tentativa.charAt(i) == secreta.charAt(i)) {
                feedback[i] = 'V'; // Verde
                letraUsada[i] = true;
            } else {
                feedback[i] = 'C'; // Cinza temporariamente
            }
        }

        // Segunda passada: marca letras existentes em posição errada (AMARELO)
        for (int i = 0; i < 5; i++) {
            if (feedback[i] == 'C') { // Só processa se ainda não foi marcado
                char letraTentativa = tentativa.charAt(i);

                // Procura a letra na palavra secreta
                for (int j = 0; j < 5; j++) {
                    if (!letraUsada[j] && secreta.charAt(j) == letraTentativa) {
                        feedback[i] = 'A'; // Amarelo
                        letraUsada[j] = true;
                        break;
                    }
                }
            }
        }

        return feedback;
    }

    /**
     * Verifica se o jogador venceu (todas as letras verdes).
     */
    private boolean verificarVitoria(char[] feedback) {
        for (char f : feedback) {
            if (f != 'V') {
                return false;
            }
        }
        return true;
    }

    /**
     * Finaliza uma partida e atualiza estatísticas do usuário.
     * 🔴 Usa POLIMORFISMO - Tema.calcularPontos() calcula pontos de forma diferente.
     */
    private void finalizarPartida(Partida partida) {
        // 🔴 POLIMORFISMO - cada tema calcula pontos de forma diferente
        int pontos = partida.getTema().calcularPontos(partida.getTentativasUsadas());

        // Se não venceu, zera pontos
        if (!partida.isVenceu()) {
            pontos = 0;
        }

        // Atualiza estatísticas do usuário
        usuarioService.atualizarEstatisticas(
                partida.getUsuario().getId(),
                pontos,
                partida.isVenceu()
        );
    }

    /**
     * Busca uma partida pelo ID.
     */
    public Optional<Partida> buscarPartida(Long id) {
        return partidaRepository.buscarPorId(id);
    }

    /**
     * Obtém a partida atual de um usuário (última partida não finalizada).
     */
    public Optional<Partida> getPartidaAtual(Long usuarioId) {
        return partidaRepository.buscarUltimaPartidaDoUsuario(usuarioId);
    }

    /**
     * Classe interna para retornar o resultado de uma jogada.
     */
    public static class ResultadoJogada {
        private char[] feedback;
        private boolean venceu;
        private boolean partidaTerminada;

        public ResultadoJogada(char[] feedback, boolean venceu, boolean partidaTerminada) {
            this.feedback = feedback;
            this.venceu = venceu;
            this.partidaTerminada = partidaTerminada;
        }

        public char[] getFeedback() {
            return feedback;
        }

        public boolean isVenceu() {
            return venceu;
        }

        public boolean isPartidaTerminada() {
            return partidaTerminada;
        }

        /**
         * Converte feedback para String formatada para exibição.
         */
        public String getFeedbackFormatado() {
            StringBuilder sb = new StringBuilder();
            for (char f : feedback) {
                switch (f) {
                    case 'V':
                        sb.append("🟩"); // Verde
                        break;
                    case 'A':
                        sb.append("🟨"); // Amarelo
                        break;
                    case 'C':
                        sb.append("⬜"); // Cinza
                        break;
                }
            }
            return sb.toString();
        }
    }
}