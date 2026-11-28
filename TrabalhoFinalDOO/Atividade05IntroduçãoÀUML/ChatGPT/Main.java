package TrabalhoFinalDOO.Atividade05IntroduçãoÀUML.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        Livro livro1 = new Livro(
                "Dom Casmurro", "Machado de Assis", "9788535910663", 1899);

        Livro livro2 = new Livro(
                "O Hobbit", "J.R.R. Tolkien", "9788595084742", 1937);

        Livro livro3 = new Livro(
                "1984", "George Orwell", "9788535914849", 1949);

        // Cadastrar livros
        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);
        biblioteca.cadastrarLivro(livro3);

        // Listar todos os livros
        System.out.println();
        biblioteca.listarLivros();

        // Consultar livro pelo ISBN
        System.out.println("\n=== CONSULTA DE LIVRO ===");

        Livro encontrado = biblioteca.consultarLivro("9788595084742");

        if (encontrado != null) {
            encontrado.exibirInformacoes();
        } else {
            System.out.println("Livro não encontrado.");
        }

        // Consultar ISBN inexistente
        System.out.println("\n=== CONSULTA INEXISTENTE ===");

        Livro inexistente = biblioteca.consultarLivro("0000000000000");

        if (inexistente == null) {
            System.out.println("Livro não encontrado.");
        }
    }
}