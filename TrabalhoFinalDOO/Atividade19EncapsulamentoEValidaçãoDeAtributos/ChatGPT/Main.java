package TrabalhoFinalDOO.Atividade19EncapsulamentoEValidaçãoDeAtributos.ChatGPT;

public class Main {
    public static void main(String[] args) {

        // Criando produtos
        Produto produto1 = new Produto("Teclado", 150.00, 101);
        Produto produto2 = new Produto("Mouse", 80.00, 102);
        Produto produto3 = new Produto("Monitor", 900.00, 103);

        // Consultando produtos
        System.out.println("=== PRODUTOS CADASTRADOS ===");

        produto1.exibirInformacoes();
        produto2.exibirInformacoes();
        produto3.exibirInformacoes();

        // Alterando informações
        System.out.println("=== ALTERANDO PRODUTOS ===");

        produto1.setNome("Teclado Mecânico");
        produto1.setPreco(200.00);

        produto2.setPreco(-50.00);
        produto3.setNome("");

        // Aplicando descontos
        System.out.println("\n=== APLICANDO DESCONTOS ===");

        produto1.aplicarDesconto(10);
        produto2.aplicarDesconto(15);
        produto3.aplicarDesconto(150);

        // Consultando produtos atualizados
        System.out.println("\n=== PRODUTOS ATUALIZADOS ===");

        produto1.exibirInformacoes();
        produto2.exibirInformacoes();
        produto3.exibirInformacoes();
    }
}