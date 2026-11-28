package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.ChatGPT;

public class Main {
    public static void main(String[] args) {

        try {
            Produto produto1 = new Produto("Teclado", 150.00, 10);
            Produto produto2 = new Produto("Mouse", 80.00, 5);
            Produto produto3 = new Produto("", 50.00, 3);
            Produto produto4 = new Produto("Monitor", -900.00, 2);
            Produto produto5 = new Produto("Fone", 100.00, -1);

            produto1.exibirInformacoes();
            produto2.exibirInformacoes();
            produto3.exibirInformacoes();
            produto4.exibirInformacoes();
            produto5.exibirInformacoes();

        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        }
    }
}