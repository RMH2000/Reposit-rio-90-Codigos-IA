package TrabalhoFinalDOO.Atividade18ListasDeObjetos.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Filme filme1 = new Filme("Cidade de Deus", "Fernando Meirelles", 2002, 130);
        Filme filme2 = new Filme("Central do Brasil", "Walter Salles", 1998, 113);
        Filme filme3 = new Filme("Bacurau", "Kleber Mendonça Filho", 2019, 131);
        Filme filme4 = new Filme("O Auto da Compadecida", "Guel Arraes", 2000, 104);

        Catalogo catalogo = new Catalogo();

        System.out.println("=== Adicionando filmes ao catálogo ===");
        catalogo.adicionarFilme(filme1);
        catalogo.adicionarFilme(filme2);
        catalogo.adicionarFilme(filme3);
        catalogo.adicionarFilme(filme4);
        System.out.println();

        System.out.println("=== Quantidade de filmes cadastrados ===");
        System.out.println("Total: " + catalogo.quantidadeDeFilmes());
        System.out.println();

        System.out.println("=== Buscando filme pelo título \"Bacurau\" ===");
        Filme encontrado = catalogo.buscarFilme("Bacurau");

        if (encontrado != null) {
            System.out.println("Filme encontrado:");
            encontrado.exibirInformacoes();
        } else {
            System.out.println("Filme não encontrado.");
            System.out.println();
        }

        System.out.println("=== Buscando filme inexistente ===");
        Filme naoEncontrado = catalogo.buscarFilme("Filme Inexistente");

        if (naoEncontrado != null) {
            System.out.println("Filme encontrado:");
            naoEncontrado.exibirInformacoes();
        } else {
            System.out.println("Filme não encontrado.");
            System.out.println();
        }

        System.out.println("=== Listando todos os filmes cadastrados ===");
        catalogo.listarFilmes();

        System.out.println("=== Filmes lançados após 2000 ===");
        catalogo.listarFilmesLancadosApos(2000);

        System.out.println("=== Removendo o filme \"Central do Brasil\" ===");
        catalogo.removerFilme("Central do Brasil");
        System.out.println();

        System.out.println("=== Tentando remover filme inexistente ===");
        catalogo.removerFilme("Filme Inexistente");
        System.out.println();

        System.out.println("=== Quantidade após remoção ===");
        System.out.println("Total: " + catalogo.quantidadeDeFilmes());
        System.out.println();

        System.out.println("=== Estado final do catálogo ===");
        catalogo.listarFilmes();
    }
}