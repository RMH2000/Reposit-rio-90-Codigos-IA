package TrabalhoFinalDOO.Atividade05IntroduçãoÀUML.DeepSeek;

// Arquivo: app/Main.java

package app;

import modelo.Biblioteca;
import modelo.Livro;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", "978-85-359-0277-1", 1899);
        Livro livro2 = new Livro("Grande Sertão: Veredas", "João Guimarães Rosa", "978-85-209-2222-3", 1956);
        Livro livro3 = new Livro("A Hora da Estrela", "Clarice Lispector", "978-85-325-2748-9", 1977);

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        System.out.println("=== Cadastrando livros ===");
        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);
        biblioteca.cadastrarLivro(livro3);
        System.out.println();

        System.out.println("=== Consultando livro por ISBN ===");
        Livro encontrado = biblioteca.consultarLivro("978-85-209-2222-3");

        if (encontrado != null) {
            System.out.println("Livro encontrado:");
            encontrado.exibirInformacoes();
        } else {
            System.out.println("Livro não encontrado.");
        }

        System.out.println("=== Consultando ISBN inexistente ===");
        Livro naoEncontrado = biblioteca.consultarLivro("000-00-000-0000-0");

        if (naoEncontrado != null) {
            System.out.println("Livro encontrado:");
            naoEncontrado.exibirInformacoes();
        } else {
            System.out.println("Livro não encontrado.");
        }

        System.out.println();

        System.out.println("=== Listando todos os livros ===");
        biblioteca.listarLivrosDisponiveis();
    }
}