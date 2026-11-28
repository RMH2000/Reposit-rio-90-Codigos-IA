package TrabalhoFinalDOO.Atividade15TratamentoDeExceções.Gemini;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) throws ProdutoInvalidoException {
        setNome(nome);
        setPreco(preco);
        setQuantidade(quantidade);
    }

    public void exibirInformacoes() {
        System.out.println("Produto: " + this.nome);
        System.out.printf("Preço: R$ %.2f%n", this.preco);
        System.out.println("Quantidade em estoque: " + this.quantidade);
        System.out.println("--------------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws ProdutoInvalidoException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new ProdutoInvalidoException("O nome do produto não pode ser vazio.");
        }
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) throws ProdutoInvalidoException {
        if (preco < 0) {
            throw new ProdutoInvalidoException("O preço do produto não pode ser negativo.");
        }
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) throws ProdutoInvalidoException {
        if (quantidade < 0) {
            throw new ProdutoInvalidoException("A quantidade do produto não pode ser negativa.");
        }
        this.quantidade = quantidade;
    }
}