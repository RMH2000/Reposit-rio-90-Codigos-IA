package TrabalhoFinalDOO.Atividade05IntroduçãoÀUML.DeepSeek;

// Arquivo: modelo/Livro.java

package modelo;

public class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private int anoDePublicacao;

    public Livro(String titulo, String autor, String isbn, int anoDePublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoDePublicacao = anoDePublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnoDePublicacao() {
        return anoDePublicacao;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
        System.out.println("Ano de publicação: " + anoDePublicacao);
        System.out.println();
    }
}