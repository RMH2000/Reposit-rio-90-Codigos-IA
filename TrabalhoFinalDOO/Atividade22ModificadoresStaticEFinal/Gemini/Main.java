package TrabalhoFinalDOO.Atividade22ModificadoresStaticEFinal.Gemini;

public class Main {
    public static void main(String[] args) {
        System.out.println("Total de ingressos emitidos inicialmente: " + Ingresso.consultarQuantidadeEmitida());
        System.out.println("--------------------------------");

        Ingresso ingresso1 = new Ingresso("Festival de Rock", "Pista", 180.00);
        Ingresso ingresso2 = new Ingresso("Festival de Rock", "Camarote VIP", 420.00);
        Ingresso ingresso3 = new Ingresso("Semana de Sistemas de Informação", "Auditório Principal", 50.00);
        Ingresso ingresso4 = new Ingresso("Peça Teatral: O Auto da Compadecida", "Plateia A", 90.00);

        ingresso1.exibirInformacoes();
        ingresso2.exibirInformacoes();
        ingresso3.exibirInformacoes();
        ingresso4.exibirInformacoes();

        System.out.println("Total de ingressos emitidos até o momento: " + Ingresso.consultarQuantidadeEmitida());
    }
}