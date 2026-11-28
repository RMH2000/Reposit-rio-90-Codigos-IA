package TrabalhoFinalDOO.Atividade05IntroduçãoÀUML.Gemini;

import java.util.ArrayList;

public class Biblioteca {
    private String nome;
    private ArrayList<Livro> livros;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.livros = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        if (livro != null) {
            this.livros.add(livro);
        }
    }

    public Livro consultarLivroPorTitulo(String titulo) {
        for (Livro livro : this.livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public Livro consultarLivroPorIsbn(String isbn) {
        for (Livro livro : this.livros) {
            if (livro.getIsbn().equals(isbn)) {
                return livro;
            }
        }
        return null;
    }

    public void listarLivros() {
        System.out.println("=== Acervo da " + this.nome + " ===");
        if (this.livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        for (Livro livro : this.livros) {
            livro.exibirInformacoes();
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }
}