package com.termo.controller;

import com.termo.model.Tema;
import com.termo.model.Usuario;
import com.termo.repository.TemaRepository;
import com.termo.service.RankingService;
import com.termo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Controller responsável pela página inicial e navegação geral.
 */
@Controller
public class HomeController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private TemaRepository temaRepository;

    @Autowired
    private RankingService rankingService;

    /**
     * Página inicial do sistema.
     * Rota: GET /
     */
    @GetMapping("/")
    public String index(Model model) {
        // 🔴 ARRAYLIST - Busca todos os usuários
        List<Usuario> usuarios = usuarioService.listarTodos();

        // 🔴 HASHMAP - Busca todos os temas
        List<Tema> temas = temaRepository.getTodosOsTemas();

        model.addAttribute("usuarios", usuarios);
        model.addAttribute("temas", temas);
        model.addAttribute("quantidadeUsuarios", usuarios.size());
        model.addAttribute("podeAdicionarUsuario", usuarioService.podeAdicionarUsuario());

        return "index"; // Retorna templates/index.html
    }

    /**
     * Página de ranking.
     * Rota: GET /ranking
     */
    @GetMapping("/ranking")
    public String ranking(Model model) {
        // 🔴 ALGORITMO DE ORDENAÇÃO - Bubble Sort aplicado aqui
        List<Usuario> rankingPorPontuacao = rankingService.getRankingPorPontuacao();

        // 🔴 ALGORITMO DE ORDENAÇÃO - Quick Sort aplicado aqui
        List<Usuario> rankingPorVitorias = rankingService.getRankingPorTaxaVitorias();

        // Estatísticas gerais
        RankingService.EstatisticasGerais stats = rankingService.getEstatisticasGerais();

        model.addAttribute("rankingPontos", rankingPorPontuacao);
        model.addAttribute("rankingVitorias", rankingPorVitorias);
        model.addAttribute("estatisticas", stats);

        return "ranking"; // Retorna templates/ranking.html
    }

    /**
     * Página "Sobre" ou informações do jogo.
     * Rota: GET /sobre
     */
    @GetMapping("/sobre")
    public String sobre(Model model) {
        // 🔴 HASHMAP - Informações sobre os temas
        model.addAttribute("quantidadeTemas", temaRepository.getQuantidadeTemas());
        model.addAttribute("temas", temaRepository.getTodosOsTemas());

        return "sobre";
    }
}