package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.Gemini;

public class Main {
    public static void main(String[] args) {
        try {
            Produto produto1 = new Produto("Notebook Dell", 3500.00, 10);
            System.out.println("Produto cadastrado com sucesso:");
            produto1.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        }

        try {
            Produto produto2 = new Produto("", 150.00, 5);
            produto2.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto 2: " + e.getMessage());
        }

        try {
            Produto produto3 = new Produto("Mouse Gamer", -89.90, 15);
            produto3.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto 3: " + e.getMessage());
        }

        try {
            Produto produto4 = new Produto("Teclado USB", 60.00, -3);
            produto4.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto 4: " + e.getMessage());
        }
    }
}