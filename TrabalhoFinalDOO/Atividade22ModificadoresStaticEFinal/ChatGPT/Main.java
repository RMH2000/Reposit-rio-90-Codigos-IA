package TrabalhoFinalDOO.Atividade22ModificadoresStaticEFinal.ChatGPT;

public class Main {
    public static void main(String[] args) {
        Ingresso ingresso1 = new Ingresso("Show de Rock", "Pista", 80.00);
        Ingresso ingresso2 = new Ingresso("Show de Rock", "VIP", 150.00);
        Ingresso ingresso3 = new Ingresso("Festival de Música", "Pista", 100.00);
        Ingresso ingresso4 = new Ingresso("Festival de Música", "Camarote", 200.00);

        System.out.println("=== INGRESSOS EMITIDOS ===");

        ingresso1.apresentarInformacoes();
        ingresso2.apresentarInformacoes();
        ingresso3.apresentarInformacoes();
        ingresso4.apresentarInformacoes();

        System.out.println("Total de ingressos emitidos: "
                + Ingresso.consultarQuantidadeIngressos());
    }
}