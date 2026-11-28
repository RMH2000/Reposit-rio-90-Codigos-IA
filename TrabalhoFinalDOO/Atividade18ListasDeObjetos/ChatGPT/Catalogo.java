package TrabalhoFinalDOO.Atividade18ListasDeObjetos.ChatGPT;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Filme> filmes;

    public Catalogo() {
        this.filmes = new ArrayList<>();
    }

    public void adicionarFilme(Filme filme) {
        filmes.add(filme);
        System.out.println("Filme adicionado: " + filme.getTitulo());
    }

    public void removerFilme(String titulo) {
        Filme filme = buscarFilme(titulo);

        if (filme != null) {
            filmes.remove(filme);
            System.out.println("Filme removido: " + titulo);
        } else {
            System.out.println("Filme não encontrado.");
        }
    }

    public Filme buscarFilme(String titulo) {
        for (Filme filme : filmes) {
            if (filme.getTitulo().equalsIgnoreCase(titulo)) {
                return filme;
            }
        }

        return null;
    }

    public void listarFilmes() {
        System.out.println("=== FILMES CADASTRADOS ===");

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        for (Filme filme : filmes) {
            filme.exibirInformacoes();
        }
    }

    public int quantidadeFilmes() {
        return filmes.size();
    }

    public void listarFilmesAposAno(int ano) {
        System.out.println("=== FILMES LANÇADOS APÓS " + ano + " ===");

        boolean encontrado = false;

        for (Filme filme : filmes) {
            if (filme.getAnoLancamento() > ano) {
                filme.exibirInformacoes();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum filme encontrado.");
        }
    }
}