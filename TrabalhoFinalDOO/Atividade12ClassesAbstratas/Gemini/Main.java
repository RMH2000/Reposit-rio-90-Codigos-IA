package TrabalhoFinalDOO.Atividade12ClassesAbstratas.Gemini;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Teclado Mecânico", 250.00);
        Produto produto2 = new Produto("Mouse Sem Fio", 120.50);
        Produto produto3 = new Produto("Monitor 24 Polegadas", 899.90);

        Pedido pedido1 = new Pedido(1001);

        pedido1.adicionarItem(produto1, 1);
        pedido1.adicionarItem(produto2, 2);
        pedido1.adicionarItem(produto3, 1);

        pedido1.exibirResumoPedido();
    }
}