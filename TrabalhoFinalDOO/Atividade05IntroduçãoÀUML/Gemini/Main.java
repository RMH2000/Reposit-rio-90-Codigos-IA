package TrabalhoFinalDOO.Atividade05IntroduçãoÀUML.Gemini;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central Universitária");

        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", "978-8535914849", 1899);
        Livro livro2 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "978-8595084759", 1954);
        Livro livro3 = new Livro("Código Limpo", "Robert C. Martin", "978-8576082675", 2008);

        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);
        biblioteca.cadastrarLivro(livro3);

        biblioteca.listarLivros();

        System.out.println("Consulta por título ('Código Limpo'):");
        Livro encontradoPorTitulo = biblioteca.consultarLivroPorTitulo("Código Limpo");
        if (encontradoPorTitulo != null) {
            encontradoPorTitulo.exibirInformacoes();
        } else {
            System.out.println("Livro não encontrado.");
        }

        System.out.println("Consulta por ISBN ('978-8535914849'):");
        Livro encontradoPorIsbn = biblioteca.consultarLivroPorIsbn("978-8535914849");
        if (encontradoPorIsbn != null) {
            encontradoPorIsbn.exibirInformacoes();
        } else {
            System.out.println("Livro não encontrado.");
        }

        System.out.println("Consulta por título inexistente ('1984'):");
        Livro naoEncontrado = biblioteca.consultarLivroPorTitulo("1984");
        if (naoEncontrado != null) {
            naoEncontrado.exibirInformacoes();
        } else {
            System.out.println("Livro não encontrado.");
        }
    }
}