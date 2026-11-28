package TrabalhoFinalDOO.Atividade19EncapsulamentoEValidaçãoDeAtributos.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Criação de produtos ===");

        Produto produto1 = new Produto("Notebook", 3500.00, "NB001");
        Produto produto2 = new Produto("Mouse", 80.00, "MS002");
        Produto produto3 = new Produto("Teclado", 150.00, "TC003");

        System.out.println("Produto 1:");
        produto1.exibirInformacoes();

        System.out.println("Produto 2:");
        produto2.exibirInformacoes();

        System.out.println("Produto 3:");
        produto3.exibirInformacoes();

        System.out.println("=== Consulta de atributos ===");
        System.out.println("Nome do produto 1: " + produto1.getNome());
        System.out.println("Preço do produto 2: R$ " + String.format("%.2f", produto2.getPreco()));
        System.out.println("Código do produto 3: " + produto3.getCodigoDeIdentificacao());
        System.out.println();

        System.out.println("=== Alterações válidas ===");
        produto1.setNome("Notebook Gamer");
        produto2.setPreco(95.50);

        System.out.println("Produto 1 após alteração:");
        produto1.exibirInformacoes();

        System.out.println("Produto 2 após alteração:");
        produto2.exibirInformacoes();

        System.out.println("=== Alterações inválidas ===");
        produto3.setNome("");
        produto3.setPreco(-10.00);
        produto3.setPreco(0);

        System.out.println("Produto 3 após tentativas inválidas:");
        produto3.exibirInformacoes();

        System.out.println("=== Aplicação de descontos ===");

        System.out.println("Aplicando 10% de desconto no produto 1...");
        produto1.aplicarDesconto(10);
        produto1.exibirInformacoes();

        System.out.println("Aplicando 25% de desconto no produto 2...");
        produto2.aplicarDesconto(25);
        produto2.exibirInformacoes();

        System.out.println("Tentando aplicar desconto inválido (-5%) no produto 3...");
        produto3.aplicarDesconto(-5);
        produto3.exibirInformacoes();

        System.out.println("Tentando aplicar desconto inválido (120%) no produto 3...");
        produto3.aplicarDesconto(120);
        produto3.exibirInformacoes();

        System.out.println("Tentando aplicar desconto de 100% no produto 3...");
        produto3.aplicarDesconto(100);
        produto3.exibirInformacoes();

        System.out.println("=== Estado final dos produtos ===");
        produto1.exibirInformacoes();
        produto2.exibirInformacoes();
        produto3.exibirInformacoes();
    }
}