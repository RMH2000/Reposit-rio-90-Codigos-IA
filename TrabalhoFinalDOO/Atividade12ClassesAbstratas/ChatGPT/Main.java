package TrabalhoFinalDOO.Atividade12ClassesAbstratas.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Produto produto1 = new Produto("Teclado", 150.00);
        Produto produto2 = new Produto("Mouse", 80.00);
        Produto produto3 = new Produto("Monitor", 900.00);

        Pedido pedido = new Pedido();

        pedido.adicionarItem(produto1, 2);
        pedido.adicionarItem(produto2, 1);
        pedido.adicionarItem(produto3, 1);

        pedido.listarItens();

        System.out.printf("%nTotal do pedido: R$ %.2f%n",
                pedido.calcularValorTotal());
    }
}