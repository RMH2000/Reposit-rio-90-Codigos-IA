package TrabalhoFinalDOO.Atividade12ClassesAbstratas.DeepSeek;

// Arquivo: ItemPedido.java

public class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double calcularSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public void exibirInformacoes() {
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço unitário: R$ " + produto.getPreco());
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Subtotal: R$ " + calcularSubtotal());
        System.out.println();
    }
}