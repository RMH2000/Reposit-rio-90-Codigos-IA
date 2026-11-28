package TrabalhoFinalDOO.Atividade12ClassesAbstratas.DeepSeek;

// Arquivo: Pedido.java

import java.util.ArrayList;

public class Pedido {
    private int numero;
    private ArrayList<ItemPedido> itens;

    public Pedido(int numero) {
        this.numero = numero;
        this.itens = new ArrayList<ItemPedido>();
    }

    public int getNumero() {
        return numero;
    }

    public void adicionarItem(ItemPedido item) {
        if (item == null) {
            System.out.println("Não foi possível adicionar: item inválido.");
            return;
        }

        itens.add(item);
        System.out.println("Item \"" + item.getProduto().getNome() + "\" adicionado ao pedido " + numero + ".");
    }

    public double calcularValorTotal() {
        double total = 0;

        for (int i = 0; i < itens.size(); i++) {
            total = total + itens.get(i).calcularSubtotal();
        }

        return total;
    }

    public void exibirPedido() {
        System.out.println("Pedido número: " + numero);
        System.out.println("Quantidade de itens: " + itens.size());
        System.out.println();

        for (int i = 0; i < itens.size(); i++) {
            itens.get(i).exibirInformacoes();
        }

        System.out.println("Valor total do pedido: R$ " + calcularValorTotal());
        System.out.println("-----------------------------------");
    }
}