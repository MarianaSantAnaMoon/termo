package com.termo.service;

import com.termo.model.Usuario;
import com.termo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service responsável pela lógica de negócio relacionada a usuários.
 * Intermediário entre Controller e Repository.
 */
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Cria um novo usuário com validações de regra de negócio.
     * 🔴 Usa ARRAYLIST internamente via repository.
     * @param nome Nome do usuário
     * @return Usuario criado
     * @throws IllegalStateException se já existir 4 usuários ou nome duplicado
     */
    public Usuario criarUsuario(String nome) {
        // Validação: nome não pode ser vazio
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }

        // Validação: não pode ter mais de 4 usuários (limite do ARRAYLIST)
        if (!usuarioRepository.podeAdicionarUsuario()) {
            throw new IllegalStateException("Limite máximo de 4 usuários atingido!");
        }

        // Validação: nome não pode ser duplicado
        if (usuarioRepository.existePorNome(nome)) {
            throw new IllegalArgumentException("Já existe um usuário com este nome!");
        }

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(nome.trim());

        // 🔴 ARRAYLIST - Operação de inserção via repository
        return usuarioRepository.salvar(novoUsuario);
    }

    /**
     * Lista todos os usuários cadastrados.
     * 🔴 Retorna dados do ARRAYLIST.
     */
    public List<Usuario> listarTodos() {
        return usuarioRepository.listarTodos();
    }

    /**
     * Busca usuário por ID.
     * 🔴 Busca linear no ARRAYLIST.
     */
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.buscarPorId(id);
    }

    /**
     * Busca usuário por nome.
     * 🔴 Busca sequencial no ARRAYLIST.
     */
    public Optional<Usuario> buscarPorNome(String nome) {
        return usuarioRepository.buscarPorNome(nome);
    }

    /**
     * Atualiza o nome de um usuário existente.
     * 🔴 ARRAYLIST - Operação de atualização.
     */
    public Usuario atualizarNome(Long id, String novoNome) {
        if (novoNome == null || novoNome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }

        // Verifica se já existe outro usuário com este nome
        Optional<Usuario> usuarioExistente = usuarioRepository.buscarPorNome(novoNome);
        if (usuarioExistente.isPresent() && !usuarioExistente.get().getId().equals(id)) {
            throw new IllegalArgumentException("Já existe um usuário com este nome!");
        }

        Usuario usuario = buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado!"));

        usuario.setNome(novoNome.trim());
        return usuarioRepository.atualizar(id, usuario);
    }

    /**
     * Remove um usuário do sistema.
     * 🔴 ARRAYLIST - Operação de remoção.
     */
    public boolean removerUsuario(Long id) {
        if (!usuarioRepository.buscarPorId(id).isPresent()) {
            throw new IllegalArgumentException("Usuário não encontrado!");
        }

        return usuarioRepository.deletar(id);
    }

    /**
     * Atualiza a pontuação de um usuário após uma partida.
     * Regra de negócio: adiciona pontos e incrementa contador de partidas.
     */
    public void atualizarEstatisticas(Long usuarioId, int pontos, boolean venceu) {
        Usuario usuario = buscarPorId(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado!"));

        usuario.adicionarPontos(pontos);

        if (venceu) {
            usuario.registrarVitoria();
        }

        // 🔴 ARRAYLIST - Atualização de dados
        usuarioRepository.atualizar(usuarioId, usuario);
    }

    /**
     * Verifica se ainda é possível adicionar novos usuários.
     */
    public boolean podeAdicionarUsuario() {
        return usuarioRepository.podeAdicionarUsuario();
    }

    /**
     * Retorna a quantidade de usuários cadastrados.
     */
    public int getQuantidadeUsuarios() {
        return usuarioRepository.count();
    }

    /**
     * Valida se um usuário existe antes de iniciar uma partida.
     */
    public Usuario validarUsuarioParaJogar(Long usuarioId) {
        return buscarPorId(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não encontrado! Selecione um usuário válido."));
    }
}