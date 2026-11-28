package TrabalhoFinalDOO.Atividade12ClassesAbstratas.ChatGPT;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (produto != null && quantidade > 0) {
            ItemPedido item = new ItemPedido(produto, quantidade);
            itens.add(item);
            System.out.println("Item adicionado: " + produto.getNome());
        } else {
            System.out.println("Dados inválidos para adicionar o item.");
        }
    }

    public double calcularValorTotal() {
        double total = 0;

        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }

        return total;
    }

    public void listarItens() {
        System.out.println("=== ITENS DO PEDIDO ===");

        for (ItemPedido item : itens) {
            System.out.println("Produto: " + item.getProduto().getNome());
            System.out.println("Quantidade: " + item.getQuantidade());
            System.out.printf("Subtotal: R$ %.2f%n", item.calcularSubtotal());
            System.out.println("-------------------------");
        }

        System.out.printf("Valor total: R$ %.2f%n", calcularValorTotal());
    }
}