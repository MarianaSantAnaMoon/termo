package com.termo.repository;

import com.termo.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositório para gerenciar usuários em memória.
 * 🔴 ESTRUTURA DE DADOS: ArrayList<Usuario>
 * Demonstra operações CRUD usando ArrayList.
 */
@Repository
public class UsuarioRepository {

    //  ARRAYLIST - Estrutura de Dados Principal para armazenar usuários
    // Static para manter os dados durante toda a execução da aplicação
    private static final ArrayList<Usuario> usuarios = new ArrayList<>();

    private static Long proximoId = 1L;
    private static final int MAX_USUARIOS = 4;

    /**
     * ARRAYLIST - Operação CREATE
     * Adiciona um novo usuário ao ArrayList.
     * Complexidade: O(1) - inserção no final da lista
     */
    public Usuario salvar(Usuario usuario) {
        if (usuarios.size() >= MAX_USUARIOS) {
            throw new IllegalStateException("Limite máximo de 4 usuários atingido!");
        }

        usuario.setId(proximoId++);
        usuarios.add(usuario); // Adiciona ao final do ArrayList
        return usuario;
    }

    /**
     * ARRAYLIST - Operação READ (listar todos)
     * Retorna todos os usuários do ArrayList.
     * Complexidade: O(1) - retorna a referência da lista
     */
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios); // Retorna cópia para segurança
    }

    /**
     * ARRAYLIST - Operação READ (buscar por ID)
     * Busca linear no ArrayList.
     * Complexidade: O(n) - percorre a lista até encontrar
     */
    public Optional<Usuario> buscarPorId(Long id) {
        for (Usuario usuario : usuarios) { // Iteração sobre o ArrayList
            if (usuario.getId().equals(id)) {
                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    /**
     * ARRAYLIST - Operação READ (buscar por nome)
     * Demonstra busca sequencial em ArrayList.
     */
    public Optional<Usuario> buscarPorNome(String nome) {
        for (Usuario usuario : usuarios) {
            if (usuario.getNome().equalsIgnoreCase(nome)) {
                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    /**
     * ARRAYLIST - Operação UPDATE
     * Atualiza um usuário existente no ArrayList.
     * Complexidade: O(n) - busca + atualização
     */
    public Usuario atualizar(Long id, Usuario usuarioAtualizado) {
        for (int i = 0; i < usuarios.size(); i++) { // Acesso por índice no ArrayList
            if (usuarios.get(i).getId().equals(id)) {
                usuarioAtualizado.setId(id);
                usuarios.set(i, usuarioAtualizado); // Substitui na posição i
                return usuarioAtualizado;
            }
        }
        throw new IllegalArgumentException("Usuário não encontrado com ID: " + id);
    }

    /**
     *  ARRAYLIST - Operação DELETE
     * Remove um usuário do ArrayList.
     * Complexidade: O(n) - busca + remoção com reorganização
     */
    public boolean deletar(Long id) {
        return usuarios.removeIf(usuario -> usuario.getId().equals(id));
        // removeIf: percorre o ArrayList e remove se a condição for verdadeira
    }

    /**
     *  ARRAYLIST - Operação de Consulta
     * Retorna a quantidade de usuários armazenados.
     */
    public int count() {
        return usuarios.size(); // Método size() do ArrayList
    }

    /**
     *  ARRAYLIST - Operação de Verificação
     * Verifica se há espaço para novos usuários.
     */
    public boolean podeAdicionarUsuario() {
        return usuarios.size() < MAX_USUARIOS;
    }

    /**
     *  ARRAYLIST - Limpeza de dados
     * Remove todos os usuários (útil para testes).
     */
    public void limparTodos() {
        usuarios.clear(); // Limpa todo o ArrayList
        proximoId = 1L;
    }

    /**
     *  ARRAYLIST - Verificação de existência
     * Verifica se um usuário com determinado nome já existe.
     */
    public boolean existePorNome(String nome) {
        for (Usuario usuario : usuarios) {
            if (usuario.getNome().equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }
}