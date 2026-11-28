package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.ChatGPT;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade)
            throws ProdutoInvalidoException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new ProdutoInvalidoException("O nome do produto não pode ser vazio.");
        }

        if (preco < 0) {
            throw new ProdutoInvalidoException("O preço não pode ser negativo.");
        }

        if (quantidade < 0) {
            throw new ProdutoInvalidoException("A quantidade não pode ser negativa.");
        }

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("-------------------------");
    }
}