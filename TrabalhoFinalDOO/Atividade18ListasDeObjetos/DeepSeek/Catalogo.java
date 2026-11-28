package TrabalhoFinalDOO.Atividade18ListasDeObjetos.DeepSeek;

// Arquivo: Catalogo.java

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Filme> filmes;

    public Catalogo() {
        this.filmes = new ArrayList<Filme>();
    }

    public void adicionarFilme(Filme filme) {
        if (filme == null) {
            System.out.println("Não foi possível adicionar: filme inválido.");
            return;
        }

        filmes.add(filme);
        System.out.println("Filme \"" + filme.getTitulo() + "\" adicionado ao catálogo.");
    }

    public boolean removerFilme(String titulo) {
        for (int i = 0; i < filmes.size(); i++) {
            Filme filmeAtual = filmes.get(i);

            if (filmeAtual.getTitulo().equals(titulo)) {
                filmes.remove(i);
                System.out.println("Filme \"" + titulo + "\" removido do catálogo.");
                return true;
            }
        }

        System.out.println("Filme \"" + titulo + "\" não encontrado para remoção.");
        return false;
    }

    public Filme buscarFilme(String titulo) {
        for (int i = 0; i < filmes.size(); i++) {
            Filme filmeAtual = filmes.get(i);

            if (filmeAtual.getTitulo().equals(titulo)) {
                return filmeAtual;
            }
        }

        return null;
    }

    public void listarFilmes() {
        System.out.println("=== Catálogo de filmes ===");
        System.out.println("Total de filmes: " + quantidadeDeFilmes());
        System.out.println();

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            System.out.println();
            return;
        }

        for (int i = 0; i < filmes.size(); i++) {
            System.out.println("Filme " + (i + 1) + ":");
            filmes.get(i).exibirInformacoes();
        }

        System.out.println("-----------------------------------");
    }

    public int quantidadeDeFilmes() {
        return filmes.size();
    }

    public void listarFilmesLancadosApos(int ano) {
        System.out.println("=== Filmes lançados após " + ano + " ===");

        boolean encontrou = false;

        for (int i = 0; i < filmes.size(); i++) {
            Filme filmeAtual = filmes.get(i);

            if (filmeAtual.getAnoDeLancamento() > ano) {
                filmeAtual.exibirInformacoes();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum filme lançado após " + ano + ".");
            System.out.println();
        }

        System.out.println("-----------------------------------");
    }
}