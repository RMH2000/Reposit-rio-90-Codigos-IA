package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Cadastro válido ===");
        try {
            Produto produto1 = new Produto("Teclado mecânico", 250.00, 10);
            produto1.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de cadastro finalizada.");
            System.out.println();
        }

        System.out.println("=== Nome vazio ===");
        try {
            Produto produto2 = new Produto("   ", 120.00, 5);
            produto2.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de cadastro finalizada.");
            System.out.println();
        }

        System.out.println("=== Preço negativo ===");
        try {
            Produto produto3 = new Produto("Mouse sem fio", -50.00, 8);
            produto3.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de cadastro finalizada.");
            System.out.println();
        }

        System.out.println("=== Quantidade negativa ===");
        try {
            Produto produto4 = new Produto("Monitor 24 polegadas", 850.00, -1);
            produto4.exibirInformacoes();
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de cadastro finalizada.");
            System.out.println();
        }
    }
}