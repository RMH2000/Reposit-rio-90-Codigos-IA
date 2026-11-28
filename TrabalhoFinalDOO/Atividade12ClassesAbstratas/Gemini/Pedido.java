package TrabalhoFinalDOO.Atividade12ClassesAbstratas.Gemini;

import java.util.ArrayList;

public class Pedido {
    private int numeroPedido;
    private ArrayList<ItemPedido> itens;

    public Pedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (produto != null && quantidade > 0) {
            ItemPedido novoItem = new ItemPedido(produto, quantidade);
            this.itens.add(novoItem);
        }
    }

    public double calcularValorTotal() {
        double total = 0.0;
        for (ItemPedido item : this.itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public void exibirResumoPedido() {
        System.out.println("=== Resumo do Pedido #" + this.numeroPedido + " ===");
        if (this.itens.isEmpty()) {
            System.out.println("Nenhum item adicionado ao pedido.");
        } else {
            for (ItemPedido item : this.itens) {
                Produto p = item.getProduto();
                System.out.printf("- %s | Qtd: %d | Unitário: R$ %.2f | Subtotal: R$ %.2f%n",
                        p.getNome(), item.getQuantidade(), p.getPreco(), item.calcularSubtotal());
            }
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("Valor Total do Pedido: R$ %.2f%n", calcularValorTotal());
        System.out.println("--------------------------------------------------");
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }
}