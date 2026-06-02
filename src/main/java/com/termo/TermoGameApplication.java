package com.termo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Spring Boot.
 * Ponto de entrada do sistema TERMO.
 */
@SpringBootApplication
public class TermoGameApplication {

    public static void main(String[] args) {
        System.out.println("🎮 Iniciando Sistema TERMO...");
        System.out.println("📚 Estruturas de Dados Utilizadas:");
        System.out.println("   🔴 ArrayList<Usuario> - CRUD de usuários");
        System.out.println("   🔴 HashMap<String, List<String>> - Dicionário de temas");
        System.out.println("   🔴 Matriz char[6][5] - Tabuleiro do jogo");
        System.out.println("   🔴 Algoritmos: Bubble Sort, Quick Sort, Busca Binária");
        System.out.println("   🔴 POO: Herança, Polimorfismo, Encapsulamento");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        SpringApplication.run(TermoGameApplication.class, args);

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✅ Servidor iniciado com sucesso!");
        System.out.println("🌐 Acesse: http://localhost:8080");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
}