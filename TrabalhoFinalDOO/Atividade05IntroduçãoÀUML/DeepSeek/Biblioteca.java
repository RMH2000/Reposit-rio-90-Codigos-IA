package TrabalhoFinalDOO.Atividade05IntroduçãoÀUML.DeepSeek;

// Arquivo: modelo/Biblioteca.java

package modelo;

import java.util.ArrayList;

public class Biblioteca {
    private String nome;
    private ArrayList<Livro> livros;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.livros = new ArrayList<Livro>();
    }

    public String getNome() {
        return nome;
    }

    public void cadastrarLivro(Livro livro) {
        if (livro == null) {
            System.out.println("Não foi possível cadastrar: livro inválido.");
            return;
        }

        livros.add(livro);
        System.out.println("Livro \"" + livro.getTitulo() + "\" cadastrado com sucesso.");
    }

    public Livro consultarLivro(String isbn) {
        for (int i = 0; i < livros.size(); i++) {
            Livro livroAtual = livros.get(i);

            if (livroAtual.getIsbn().equals(isbn)) {
                return livroAtual;
            }
        }

        return null;
    }

    public void listarLivrosDisponiveis() {
        System.out.println("Biblioteca: " + nome);
        System.out.println("Total de livros: " + livros.size());
        System.out.println();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (int i = 0; i < livros.size(); i++) {
            System.out.println("Livro " + (i + 1) + ":");
            livros.get(i).exibirInformacoes();
        }

        System.out.println("-----------------------------------");
    }
}