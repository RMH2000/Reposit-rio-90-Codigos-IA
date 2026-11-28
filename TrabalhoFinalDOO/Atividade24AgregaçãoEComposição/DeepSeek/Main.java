package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Fabricante fabricante1 = new Fabricante("Intel", "Estados Unidos");
        Fabricante fabricante2 = new Fabricante("Kingston", "Estados Unidos");
        Fabricante fabricante3 = new Fabricante("Samsung", "Coreia do Sul");
        Fabricante fabricante4 = new Fabricante("AMD", "Estados Unidos");

        Componente processador1 = new Componente("Processador", "Core i7-12700", 2200.00, fabricante1);
        Componente memoria1 = new Componente("Memória RAM", "Fury 16GB", 350.00, fabricante2);
        Componente armazenamento1 = new Componente("SSD", "980 Pro 1TB", 600.00, fabricante3);

        Componente processador2 = new Componente("Processador", "Ryzen 5 5600", 1200.00, fabricante4);
        Componente memoria2 = new Componente("Memória RAM", "Fury 8GB", 200.00, fabricante2);
        Componente armazenamento2 = new Componente("HD", "Barracuda 2TB", 400.00, fabricante3);

        Computador computador1 = new Computador("PC Escritório");
        Computador computador2 = new Computador("PC Gamer");

        System.out.println("=== Adicionando componentes ao PC Escritório ===");
        computador1.adicionarComponente(processador2);
        computador1.adicionarComponente(memoria2);
        computador1.adicionarComponente(armazenamento2);
        System.out.println();

        System.out.println("=== Adicionando componentes ao PC Gamer ===");
        computador2.adicionarComponente(processador1);
        computador2.adicionarComponente(memoria1);
        computador2.adicionarComponente(armazenamento1);
        System.out.println();

        System.out.println("=== Listando componentes do PC Escritório ===");
        computador1.listarComponentes();

        System.out.println("=== Listando componentes do PC Gamer ===");
        computador2.listarComponentes();

        System.out.println("=== Resumo dos computadores ===");
        computador1.exibirResumo();
        computador2.exibirResumo();

        System.out.println("=== Removendo componente do PC Escritório ===");
        computador1.removerComponente("Memória RAM");
        System.out.println();

        System.out.println("=== Tentando remover componente inexistente ===");
        computador1.removerComponente("Placa de Vídeo");
        System.out.println();

        System.out.println("=== PC Escritório após remoção ===");
        computador1.listarComponentes();
        computador1.exibirResumo();

        System.out.println("=== Fabricante continua existindo após remoção (agregação) ===");
        fabricante2.exibirInformacoes();
        System.out.println();

        System.out.println("=== Valor total final ===");
        System.out.println("PC Escritório: R$ " + String.format("%.2f", computador1.calcularValorTotal()));
        System.out.println("PC Gamer: R$ " + String.format("%.2f", computador2.calcularValorTotal()));
    }
}