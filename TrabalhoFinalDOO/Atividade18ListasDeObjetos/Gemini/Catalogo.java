package TrabalhoFinalDOO.Atividade18ListasDeObjetos.Gemini;

import java.util.ArrayList;

public class Catalogo {
    private String nome;
    private ArrayList<Filme> filmes;

    public Catalogo(String nome) {
        this.nome = nome;
        this.filmes = new ArrayList<>();
    }

    public void adicionarFilme(Filme filme) {
        if (filme != null) {
            this.filmes.add(filme);
        }
    }

    public boolean removerFilmePorTitulo(String titulo) {
        Filme filmeEncontrado = buscarFilmePorTitulo(titulo);
        if (filmeEncontrado != null) {
            return this.filmes.remove(filmeEncontrado);
        }
        return false;
    }

    public Filme buscarFilmePorTitulo(String titulo) {
        for (Filme filme : this.filmes) {
            if (filme.getTitulo().equalsIgnoreCase(titulo)) {
                return filme;
            }
        }
        return null;
    }

    public void listarTodosOsFilmes() {
        System.out.println("=== Catálogo: " + this.nome + " ===");
        if (this.filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado no catálogo.");
            return;
        }
        for (Filme filme : this.filmes) {
            filme.exibirInformacoes();
        }
    }

    public int quantidadeDeFilmes() {
        return this.filmes.size();
    }

    public ArrayList<Filme> identificarFilmesAposAno(int ano) {
        ArrayList<Filme> filmesFiltrados = new ArrayList<>();
        for (Filme filme : this.filmes) {
            if (filme.getAnoLancamento() > ano) {
                filmesFiltrados.add(filme);
            }
        }
        return filmesFiltrados;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Filme> getFilmes() {
        return filmes;
    }
}