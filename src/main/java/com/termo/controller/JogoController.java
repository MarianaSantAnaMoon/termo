package com.termo.controller;

import com.termo.model.Partida;
import com.termo.model.Tema;
import com.termo.model.Usuario;
import com.termo.repository.TemaRepository;
import com.termo.service.JogoService;
import com.termo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pela lógica do jogo.
 * Gerencia partidas e jogadas.
 */
@Controller
@RequestMapping("/jogo")
public class JogoController {

    @Autowired
    private JogoService jogoService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private TemaRepository temaRepository;

    /**
     * Página de seleção de tema para iniciar jogo.
     * Rota: GET /jogo/novo
     */
    @GetMapping("/novo")
    public String selecionarTema(@RequestParam(required = false) Long usuarioId,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {

        if (usuarioId == null) {
            redirectAttributes.addFlashAttribute("mensagemErro",
                    "Selecione um usuário para jogar!");
            return "redirect:/";
        }

        // Valida usuário
        Optional<Usuario> usuarioOpt = usuarioService.buscarPorId(usuarioId);
        if (usuarioOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro",
                    "Usuário não encontrado!");
            return "redirect:/";
        }

        // 🔴 HASHMAP - Busca todos os temas disponíveis
        List<Tema> temas = temaRepository.getTodosOsTemas();

        model.addAttribute("usuario", usuarioOpt.get());
        model.addAttribute("temas", temas);

        return "jogo-selecionar-tema";
    }

    /**
     * Inicia uma nova partida.
     * 🔴 Cria MATRIZ 6x5 para o tabuleiro.
     * 🔴 Usa HASHMAP para sortear palavra do tema.
     * Rota: POST /jogo/iniciar
     */
    @PostMapping("/iniciar")
    public String iniciarPartida(@RequestParam Long usuarioId,
                                 @RequestParam String tema,
                                 RedirectAttributes redirectAttributes) {
        try {
            // 🔴 Inicia partida (cria MATRIZ internamente)
            Partida partida = jogoService.iniciarNovaPartida(usuarioId, tema);

            return "redirect:/jogo/jogar/" + partida.getId();

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
            return "redirect:/jogo/novo?usuarioId=" + usuarioId;
        }
    }

    /**
     * Tela principal do jogo (tabuleiro).
     * 🔴 Exibe MATRIZ 6x5 com as tentativas.
     * Rota: GET /jogo/jogar/{partidaId}
     */
    @GetMapping("/jogar/{partidaId}")
    public String jogar(@PathVariable Long partidaId, Model model,
                        RedirectAttributes redirectAttributes) {

        Optional<Partida> partidaOpt = jogoService.buscarPartida(partidaId);

        if (partidaOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro",
                    "Partida não encontrada!");
            return "redirect:/";
        }

        Partida partida = partidaOpt.get();

        // 🔴 MATRIZ - Envia tabuleiro para o template
        model.addAttribute("partida", partida);
        model.addAttribute("usuario", partida.getUsuario());
        model.addAttribute("tema", partida.getTema());
        model.addAttribute("tabuleiro", partida.getTabuleiro());
        model.addAttribute("feedback", partida.getFeedback());
        model.addAttribute("tentativasRestantes", 6 - partida.getTentativasUsadas());

        return "jogo"; // Retorna templates/jogo.html
    }

    /**
     * Processa uma tentativa do jogador.
     * 🔴 MATRIZ - Adiciona palavra na matriz do tabuleiro.
     * 🔴 MATRIZ - Gera e armazena feedback (V/A/C).
     * Rota: POST /jogo/tentar/{partidaId}
     */
    @PostMapping("/tentar/{partidaId}")
    public String tentarPalavra(@PathVariable Long partidaId,
                                @RequestParam String palavra,
                                RedirectAttributes redirectAttributes) {
        try {
            // 🔴 Processa jogada (manipula MATRIZ)
            JogoService.ResultadoJogada resultado = jogoService.processarTentativa(partidaId, palavra);

            if (resultado.isVenceu()) {
                redirectAttributes.addFlashAttribute("mensagemSucesso",
                        "🎉 Parabéns! Você acertou a palavra!");
            } else if (resultado.isPartidaTerminada()) {
                Optional<Partida> partidaOpt = jogoService.buscarPartida(partidaId);
                if (partidaOpt.isPresent()) {
                    redirectAttributes.addFlashAttribute("mensagemInfo",
                            "Fim de jogo! A palavra era: " + partidaOpt.get().getPalavraSecreta());
                }
            }

            // Adiciona feedback visual
            redirectAttributes.addFlashAttribute("ultimoFeedback",
                    resultado.getFeedbackFormatado());

        } catch (IllegalArgumentException | IllegalStateException e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }

        return "redirect:/jogo/jogar/" + partidaId;
    }

    /**
     * Desistir da partida atual.
     * Rota: POST /jogo/desistir/{partidaId}
     */
    @PostMapping("/desistir/{partidaId}")
    public String desistir(@PathVariable Long partidaId,
                           RedirectAttributes redirectAttributes) {

        Optional<Partida> partidaOpt = jogoService.buscarPartida(partidaId);

        if (partidaOpt.isPresent()) {
            Partida partida = partidaOpt.get();
            redirectAttributes.addFlashAttribute("mensagemInfo",
                    "Você desistiu! A palavra era: " + partida.getPalavraSecreta());
        }

        return "redirect:/";
    }
}