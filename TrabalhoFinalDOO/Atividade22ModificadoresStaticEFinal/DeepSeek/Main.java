package TrabalhoFinalDOO.Atividade22ModificadoresStaticEFinal.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        System.out.println("Quantidade inicial de ingressos emitidos: "
                + Ingresso.getQuantidadeEmitidos());
        System.out.println();

        Ingresso ingresso1 = new Ingresso("Show da Banda X", "Pista", 120.00);
        Ingresso ingresso2 = new Ingresso("Show da Banda X", "Camarote", 250.00);
        Ingresso ingresso3 = new Ingresso("Peça Teatral Y", "Plateia", 80.00);
        Ingresso ingresso4 = new Ingresso("Festival Z", "Área VIP", 400.00);

        System.out.println("=== Ingressos emitidos ===");
        ingresso1.exibirInformacoes();
        ingresso2.exibirInformacoes();
        ingresso3.exibirInformacoes();
        ingresso4.exibirInformacoes();

        System.out.println("Quantidade total de ingressos emitidos: "
                + Ingresso.getQuantidadeEmitidos());
        System.out.println();

        System.out.println("=== Consultando identificadores individuais ===");
        System.out.println("Ingresso 1: " + ingresso1.getIdentificador());
        System.out.println("Ingresso 2: " + ingresso2.getIdentificador());
        System.out.println("Ingresso 3: " + ingresso3.getIdentificador());
        System.out.println("Ingresso 4: " + ingresso4.getIdentificador());
        System.out.println();

        Ingresso ingresso5 = new Ingresso("Congresso W", "Auditório", 60.00);

        System.out.println("=== Novo ingresso emitido ===");
        ingresso5.exibirInformacoes();

        System.out.println("Quantidade total de ingressos emitidos: "
                + Ingresso.getQuantidadeEmitidos());
    }
}