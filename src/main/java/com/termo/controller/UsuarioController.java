package com.termo.controller;

import com.termo.model.Usuario;
import com.termo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * Controller responsável pelo CRUD de usuários.
 * Demonstra todas as operações com ARRAYLIST via Service.
 */
@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * 🔴 READ - Lista todos os usuários (ARRAYLIST).
     * Rota: GET /usuarios
     */
    @GetMapping
    public String listarUsuarios(Model model) {
        // 🔴 ARRAYLIST - Busca todos
        List<Usuario> usuarios = usuarioService.listarTodos();

        model.addAttribute("usuarios", usuarios);
        model.addAttribute("podeAdicionar", usuarioService.podeAdicionarUsuario());
        model.addAttribute("novoUsuario", new Usuario());

        return "usuarios"; // Retorna templates/usuarios.html
    }

    /**
     * 🔴 CREATE - Cria um novo usuário (ARRAYLIST.add).
     * Rota: POST /usuarios/criar
     */
    @PostMapping("/criar")
    public String criarUsuario(@RequestParam("nome") String nome,
                               RedirectAttributes redirectAttributes) {
        try {
            // Validação e criação via service
            Usuario usuario = usuarioService.criarUsuario(nome);

            redirectAttributes.addFlashAttribute("mensagemSucesso",
                    "Usuário '" + usuario.getNome() + "' criado com sucesso!");

        } catch (IllegalStateException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }

        return "redirect:/usuarios";
    }

    /**
     * Página de edição de usuário.
     * Rota: GET /usuarios/editar/{id}
     */
    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable Long id, Model model,
                                RedirectAttributes redirectAttributes) {
        // 🔴 ARRAYLIST - Busca por ID
        Optional<Usuario> usuarioOpt = usuarioService.buscarPorId(id);

        if (usuarioOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro",
                    "Usuário não encontrado!");
            return "redirect:/usuarios";
        }

        model.addAttribute("usuario", usuarioOpt.get());
        return "usuario-editar"; // Podemos criar este template depois
    }

    /**
     * 🔴 UPDATE - Atualiza nome do usuário (ARRAYLIST.set).
     * Rota: POST /usuarios/atualizar/{id}
     */
    @PostMapping("/atualizar/{id}")
    public String atualizarUsuario(@PathVariable Long id,
                                   @RequestParam("nome") String nome,
                                   RedirectAttributes redirectAttributes) {
        try {
            Usuario usuarioAtualizado = usuarioService.atualizarNome(id, nome);

            redirectAttributes.addFlashAttribute("mensagemSucesso",
                    "Usuário atualizado para '" + usuarioAtualizado.getNome() + "'!");

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }

        return "redirect:/usuarios";
    }

    /**
     * 🔴 DELETE - Remove usuário (ARRAYLIST.remove).
     * Rota: POST /usuarios/deletar/{id}
     */
    @PostMapping("/deletar/{id}")
    public String deletarUsuario(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        try {
            Optional<Usuario> usuario = usuarioService.buscarPorId(id);

            if (usuario.isPresent()) {
                usuarioService.removerUsuario(id);
                redirectAttributes.addFlashAttribute("mensagemSucesso",
                        "Usuário '" + usuario.get().getNome() + "' removido com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("mensagemErro",
                        "Usuário não encontrado!");
            }

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
        }

        return "redirect:/usuarios";
    }

    /**
     * Visualizar detalhes de um usuário.
     * Rota: GET /usuarios/detalhes/{id}
     */
    @GetMapping("/detalhes/{id}")
    public String detalhesUsuario(@PathVariable Long id, Model model,
                                  RedirectAttributes redirectAttributes) {
        Optional<Usuario> usuarioOpt = usuarioService.buscarPorId(id);

        if (usuarioOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro",
                    "Usuário não encontrado!");
            return "redirect:/usuarios";
        }

        Usuario usuario = usuarioOpt.get();
        model.addAttribute("usuario", usuario);

        return "usuario-detalhes";
    }
}