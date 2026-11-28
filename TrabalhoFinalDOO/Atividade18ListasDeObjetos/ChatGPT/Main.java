package TrabalhoFinalDOO.Atividade18ListasDeObjetos.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Catalogo catalogo = new Catalogo();

        Filme filme1 = new Filme("Interestelar", "Christopher Nolan", 2014, 169);
        Filme filme2 = new Filme("Matrix", "Lana e Lilly Wachowski", 1999, 136);
        Filme filme3 = new Filme("Oppenheimer", "Christopher Nolan", 2023, 180);
        Filme filme4 = new Filme("Duna: Parte Dois", "Denis Villeneuve", 2024, 166);

        // Adicionar filmes
        catalogo.adicionarFilme(filme1);
        catalogo.adicionarFilme(filme2);
        catalogo.adicionarFilme(filme3);
        catalogo.adicionarFilme(filme4);

        // Listar todos os filmes
        System.out.println();
        catalogo.listarFilmes();

        // Buscar filme pelo título
        System.out.println("\n=== BUSCA DE FILME ===");

        Filme encontrado = catalogo.buscarFilme("Matrix");

        if (encontrado != null) {
            encontrado.exibirInformacoes();
        } else {
            System.out.println("Filme não encontrado.");
        }

        // Informar quantidade de filmes
        System.out.println("\nQuantidade de filmes: "
                + catalogo.quantidadeFilmes());

        // Identificar filmes lançados após determinado ano
        System.out.println();
        catalogo.listarFilmesAposAno(2010);

        // Remover filme pelo título
        System.out.println("\n=== REMOVENDO FILME ===");

        catalogo.removerFilme("Matrix");

        // Listar catálogo atualizado
        System.out.println();
        catalogo.listarFilmes();

        // Quantidade final
        System.out.println("Quantidade final de filmes: "
                + catalogo.quantidadeFilmes());
    }
}