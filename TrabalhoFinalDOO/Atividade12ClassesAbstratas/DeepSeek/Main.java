package TrabalhoFinalDOO.Atividade12ClassesAbstratas.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Teclado mecânico", 250.00);
        Produto produto2 = new Produto("Mouse sem fio", 120.00);
        Produto produto3 = new Produto("Monitor 24 polegadas", 850.00);

        Pedido pedido = new Pedido(1001);

        System.out.println("=== Adicionando itens ao pedido ===");
        pedido.adicionarItem(new ItemPedido(produto1, 1));
        pedido.adicionarItem(new ItemPedido(produto2, 2));
        pedido.adicionarItem(new ItemPedido(produto3, 1));
        System.out.println();

        System.out.println("=== Resumo do pedido ===");
        pedido.exibirPedido();
    }
}