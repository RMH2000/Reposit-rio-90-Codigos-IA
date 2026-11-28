package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.DeepSeek;

// Arquivo: Produto.java

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) throws ProdutoInvalidoException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new ProdutoInvalidoException("O nome do produto não pode ser vazio.");
        }

        if (preco < 0) {
            throw new ProdutoInvalidoException("O preço do produto não pode ser negativo.");
        }

        if (quantidade < 0) {
            throw new ProdutoInvalidoException("A quantidade do produto não pode ser negativa.");
        }

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println();
    }
}