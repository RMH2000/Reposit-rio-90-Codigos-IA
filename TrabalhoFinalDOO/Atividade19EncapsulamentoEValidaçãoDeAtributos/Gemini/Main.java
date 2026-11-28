package TrabalhoFinalDOO.Atividade19EncapsulamentoEValidaçãoDeAtributos.Gemini;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Camiseta Básica", 59.90, "PROD-001");
        Produto produto2 = new Produto("Calça Jeans", 149.90, "PROD-002");

        System.out.println("=== Produtos Cadastrados ===");
        produto1.exibirInformacoes();
        produto2.exibirInformacoes();

        System.out.println("Consultando produto 1:");
        System.out.println("Nome: " + produto1.getNome() + " | Código: " + produto1.getCodigoIdentificacao());
        System.out.println("--------------------------------");

        System.out.println("Alterando nome e preço do produto 1 (valores válidos):");
        produto1.setNome("Camiseta Premium");
        produto1.setPreco(79.90);
        produto1.exibirInformacoes();

        System.out.println("Tentando alterar produto 1 com valores inválidos:");
        produto1.setNome("");
        produto1.setPreco(-25.00);
        produto1.setPreco(0.0);
        produto1.exibirInformacoes();

        System.out.println("Aplicando desconto de 10% no produto 2: " + (produto2.aplicarDesconto(10.0) ? "Aplicado" : "Inválido"));
        System.out.println("Tentando aplicar desconto de -5% no produto 2: " + (produto2.aplicarDesconto(-5.0) ? "Aplicado" : "Inválido"));
        System.out.println("Tentando aplicar desconto de 100% no produto 2: " + (produto2.aplicarDesconto(100.0) ? "Aplicado" : "Inválido"));
        produto2.exibirInformacoes();
    }
}