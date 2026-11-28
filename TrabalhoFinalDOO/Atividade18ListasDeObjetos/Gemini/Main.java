package TrabalhoFinalDOO.Atividade18ListasDeObjetos.Gemini;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo("CineClube Universitário");

        Filme filme1 = new Filme("Cidade de Deus", "Fernando Meirelles", 2002, 130);
        Filme filme2 = new Filme("Interestelar", "Christopher Nolan", 2014, 169);
        Filme filme3 = new Filme("O Auto da Compadecida", "Guel Arraes", 2000, 104);
        Filme filme4 = new Filme("Duna", "Denis Villeneuve", 2021, 155);

        catalogo.adicionarFilme(filme1);
        catalogo.adicionarFilme(filme2);
        catalogo.adicionarFilme(filme3);
        catalogo.adicionarFilme(filme4);

        System.out.println("Quantidade total de filmes: " + catalogo.quantidadeDeFilmes());
        catalogo.listarTodosOsFilmes();

        System.out.println("Buscando filme 'Interestelar':");
        Filme buscado = catalogo.buscarFilmePorTitulo("Interestelar");
        if (buscado != null) {
            buscado.exibirInformacoes();
        } else {
            System.out.println("Filme não encontrado.");
        }

        int anoFiltro = 2010;
        System.out.println("Filmes lançados após " + anoFiltro + ":");
        ArrayList<Filme> filmesRecentes = catalogo.identificarFilmesAposAno(anoFiltro);
        for (Filme filme : filmesRecentes) {
            filme.exibirInformacoes();
        }

        boolean removido = catalogo.removerFilmePorTitulo("O Auto da Compadecida");
        System.out.println("Filme 'O Auto da Compadecida' removido? " + removido);
        System.out.println("Quantidade atualizada de filmes: " + catalogo.quantidadeDeFilmes());
        catalogo.listarTodosOsFilmes();
    }
}