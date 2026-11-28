package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.ChatGPT;

public class Main {
    public static void main(String[] args) {
        Fabricante intel = new Fabricante("Intel", "Estados Unidos");
        Fabricante amd = new Fabricante("AMD", "Estados Unidos");
        Fabricante kingston = new Fabricante("Kingston", "Estados Unidos");
        Fabricante samsung = new Fabricante("Samsung", "Coreia do Sul");

        Computador computador1 = new Computador("Computador Gamer");
        Computador computador2 = new Computador("Computador de Trabalho");

        Componente processador1 = new Componente(
                "Processador", "Intel Core i7", 1800.00, intel);

        Componente memoria1 = new Componente(
                "Memória RAM", "Kingston Fury 16GB", 350.00, kingston);

        Componente armazenamento1 = new Componente(
                "Armazenamento", "Samsung SSD 1TB", 500.00, samsung);

        Componente processador2 = new Componente(
                "Processador", "AMD Ryzen 5", 1200.00, amd);

        Componente memoria2 = new Componente(
                "Memória RAM", "Kingston 8GB", 180.00, kingston);

        computador1.adicionarComponente(processador1);
        computador1.adicionarComponente(memoria1);
        computador1.adicionarComponente(armazenamento1);

        computador2.adicionarComponente(processador2);
        computador2.adicionarComponente(memoria2);

        computador1.listarComponentes();
        System.out.printf("Valor total: R$ %.2f%n", computador1.calcularValorTotal());

        computador2.listarComponentes();
        System.out.printf("Valor total: R$ %.2f%n", computador2.calcularValorTotal());

        System.out.println("\n=== REMOVENDO COMPONENTE ===");
        computador1.removerComponente("Memória RAM");

        computador1.listarComponentes();
        System.out.printf("Novo valor total: R$ %.2f%n", computador1.calcularValorTotal());
    }
}